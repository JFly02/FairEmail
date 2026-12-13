#!/usr/bin/env python3
"""Export the upstream FairEmail menus and settings from the fork's base commit."""

import argparse
import re
import subprocess
import sys
import xml.etree.ElementTree as ET

sys.dont_write_bytecode = True
from update_settings_catalog import ANDROID, PAGES, ROOT, layout_nodes, resource, view_title

UPSTREAM = "ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f"
MAIN = "app/src/main"
JAVA = f"{MAIN}/java/eu/faircode/email"
RES = f"{MAIN}/res"
BROWSER = f"https://github.com/M66B/FairEmail/blob/{UPSTREAM}"
MENU_REFS = re.compile(r"R\.menu\.(\w+)")
XML_MENU_REFS = re.compile(r"@menu/(\w+)")
APP = "{http://schemas.android.com/apk/res-auto}"
MENU_CALLS = re.compile(
    r"(?P<nav>\bnew\s+NavMenuItem)|"
    r"\b(?:getMenu\(\)|menu|submenu)\s*\.\s*add(?:SubMenu)?|"
    r"\.\s*addSubMenu"
)
STRING_KEY = re.compile(r"(?<!android\.)R\.string\.(\w+)")
PREF_KEY = re.compile(
    r'\b(?:prefs|editor)(?:\s*\.\s*edit\(\))?\s*\.\s*'
    r'(?:get|put)(?:Boolean|Float|Int|Long|String|StringSet)\s*\(\s*"([^"]+)"'
)
TAB_KEYS = (
    "main", "sync", "send", "connection", "display", "behavior", "privacy",
    "encryption", "notifications", "integrations", "misc", "backup",
)
TAB_TITLES = (
    "main", "synchronize", "send", "connection", "display", "behavior",
    "privacy", "encryption", "notifications", "integrations", "misc", "backup",
)
DESTINATIONS = (
    "Konten & Einrichtung", "Empfangen & Senden", "Empfangen & Senden",
    "Empfangen & Senden", "Posteingang & Bedienung", "Posteingang & Bedienung",
    "Datenschutz & Sicherheit", "Datenschutz & Sicherheit", "Benachrichtigungen",
    "App & Integrationen", "App & Integrationen", "Sicherung & Wiederherstellung",
)
OPTION_WIDGETS = (
    "Button", "CheckBox", "EditText", "EditTextPlain", "RadioGroup", "SeekBar",
    "Spinner", "SpinnerEx", "Switch", "SwitchCompat",
)


def git(*args):
    return subprocess.check_output(["git", *args], cwd=ROOT, text=True, encoding="utf-8")


def read(path):
    return git("show", f"{UPSTREAM}:{path}")


def labels(path):
    return {
        item.attrib["name"]: "".join(item.itertext())
        for item in ET.fromstring(read(path)).findall("string")
    }


def cell(value):
    return re.sub(r"\s+", " ", (value or "–")).strip().replace("|", r"\|").replace("<", "&lt;")


def row(*values):
    return "| " + " | ".join(cell(value) for value in values) + " |"


def translation(key, base, german):
    if not key:
        return "–"
    return german.get(key) or base.get(key) or f"`{key}`"


def menu_items(node, parents=(), group=None):
    if node.tag == "group":
        group = resource(node.get(ANDROID + "id"), "id") or group
    if node.tag == "item":
        item = resource(node.get(ANDROID + "id"), "id") or "–"
        title = node.get(ANDROID + "title")
        attributes = [
            (label, node.get(attribute))
            for label, attribute in (
                ("Toolbar", APP + "showAsAction"),
                ("Sichtbar", ANDROID + "visibility"),
                ("Sichtbar", ANDROID + "visible"),
                ("Aktiv", ANDROID + "enabled"),
                ("Umschaltbar", ANDROID + "checkable"),
            )
            if node.get(attribute) is not None
        ]
        yield parents, group, item, title, attributes
        parents = (*parents, item)
    for child in node:
        yield from menu_items(child, parents, group)


def argument_at(text, start, index):
    quote = None
    depth = 0
    escaped = False
    field_start = start
    for pos in range(start, len(text)):
        char = text[pos]
        if quote is not None:
            if char == quote and not escaped:
                quote = None
            escaped = char == "\\" and not escaped
            continue
        if char in "\"'":
            quote = char
        elif char in "([{":
            depth += 1
        elif char == ")" and depth == 0:
            return text[field_start:pos].strip() if index == 0 else None
        elif char in ")]}":
            depth -= 1
        elif char == "," and depth == 0:
            if index == 0:
                return text[field_start:pos].strip()
            index -= 1
            field_start = pos + 1
    return None


def dynamic_menu_items(source):
    for match in MENU_CALLS.finditer(source):
        start = re.match(r"\s*\(", source[match.end():])
        if not start:
            continue
        argument = argument_at(source, match.end() + start.end(), 1 if match["nav"] else 3)
        if argument is None:
            continue
        keys = tuple(dict.fromkeys(STRING_KEY.findall(argument)))
        line = source.count("\n", 0, match.start()) + 1
        yield line, keys, argument


def write_inventory():
    base = labels(f"{RES}/values/strings.xml")
    german = labels(f"{RES}/values-de-rDE/strings.xml")
    paths = git("ls-tree", "-r", "--name-only", UPSTREAM, "app/src").splitlines()
    menus = sorted(path for path in paths if re.search(r"/res/menu(?:-[^/]+)?/[^/]+\.xml$", path))
    java = {}
    for hit in git(
        "grep", "-l", "-E", r"R\.menu\.|\.add\(|addSubMenu\(|new NavMenuItem\(",
        UPSTREAM, "--", JAVA,
    ).splitlines():
        path = hit.split(":", 1)[1]
        java[path] = read(path)

    xml_references = {}
    for hit in git("grep", "-l", "@menu/", UPSTREAM, "--", RES).splitlines():
        path = hit.split(":", 1)[1]
        for name in set(XML_MENU_REFS.findall(read(path))):
            xml_references.setdefault(name, []).append(path.rsplit("/", 1)[-1])

    lines = [
        "# FairEmail-Menüs im Ausgangsstand",
        "",
        f"Quellstand [`{UPSTREAM[:12]}`](https://github.com/M66B/FairEmail/commit/{UPSTREAM}). "
        "Die Bestandsaufnahme ergänzt den [Navigationsplan](redesign-navigation.md). "
        "Sie basiert auf Ressourcen und Menüaufrufen im Quellcode. "
        "Die tatsächliche Sichtbarkeit hängt vom Konto, Ordner, Nachrichtenzustand, "
        "Android-API, App-Build und den gesetzten Optionen ab.",
        "",
        "## Einstellungen",
        "",
        "Die Seiten-ID bleibt für bestehende Ziele in Intents und Fragment-Ergebnissen erhalten. "
        "Die Tabellen enthalten Beschriftungen, Eingabefelder und Hinweise. Bei fehlender deutscher Übersetzung erscheint der Originaltext. "
        "`nosuggest` ist die Markierung der ursprünglichen Oberfläche für ihre Suche. "
        "Die Java-Schlüssel stammen aus direkten Zugriffen auf die Einstellungen der jeweiligen Seite.",
        "",
    ]
    n_options = 0
    for page, layout in enumerate(PAGES):
        title_key = ("title_advanced_caption_integrations" if page == 9
                     else f"title_advanced_section_{TAB_TITLES[page]}")
        file = f"{RES}/layout/{layout}.xml"
        fragment = "FragmentSetup" if page == 0 else "FragmentOptions" + layout.split("_")[-1].title()
        source = read(f"{JAVA}/{fragment}.java")
        keys = sorted(set(PREF_KEY.findall(source)))
        lines.extend((
            f"### {page}. {translation(title_key, base, german)}",
            "",
            f"Ziel **{DESTINATIONS[page]}** · Intent-Tab `{TAB_KEYS[page]}` · "
            f"[Layout]({BROWSER}/{file}) · [Verhalten]({BROWSER}/{JAVA}/{fragment}.java)",
            "",
        ))
        if keys:
            lines.extend(("Direkte Einstellungsschlüssel · " + ", ".join(f"`{key}`" for key in keys), ""))
        lines.extend((
            row("Gruppe", "XML-ID", "Element", "Beschriftung", "Markierung"),
            row("---", "---", "---", "---", "---"),
        ))

        def parse(name):
            return ET.fromstring(read(f"{RES}/layout/{name}.xml"))

        for node, view, parents, hidden in layout_nodes(layout, parse):
            title = view_title(node)
            if not title and not (view and node.tag.endswith(OPTION_WIDGETS)):
                continue
            group = next((name for name in reversed(parents) if name.startswith("card")), "–")
            lines.append(row(group, view, node.tag.split(".")[-1], translation(title, base, german),
                             "nosuggest" if hidden else "–"))
            n_options += 1
        lines.append("")

    lines.extend(("## Menüressourcen", ""))
    n_xml = 0
    for path in menus:
        qualifier, filename = path.rsplit("/", 2)[-2:]
        menu_name = filename.removesuffix(".xml")
        heading = menu_name if qualifier == "menu" else f"{menu_name} ({qualifier})"
        callers = [source.rsplit("/", 1)[-1] for source, code in java.items() if menu_name in MENU_REFS.findall(code)]
        callers.extend(xml_references.get(menu_name, ()))
        lines.extend((
            f"### {heading}",
            "",
            f"[Menü-XML]({BROWSER}/{path}) · Verweise aus "
            + (", ".join(f"`{name}`" for name in callers) or "–"),
            "",
            row("Untermenü", "Gruppe", "XML-ID", "Beschriftung", "Statische Angaben"),
            row("---", "---", "---", "---", "---"),
        ))
        for parents, group, item, raw, attributes in menu_items(ET.fromstring(read(path))):
            key = resource(raw, "string")
            label = translation(key, base, german) if key else raw
            flags = ", ".join(f"{name} {value}" for name, value in attributes)
            lines.append(row(" › ".join(parents), group, item, label, flags))
            n_xml += 1
        lines.append("")

    lines.extend((
        "## Im Code erzeugte Menüs",
        "",
        "Hier stehen Einträge aus `NavMenuItem`, `Menu.add` und `addSubMenu`. "
        "Einträge ohne feste String-Ressource zeigen den Ausdruck für den Laufzeitwert.",
        "",
        row("Quellort", "Beschriftung", "Ressource oder Ausdruck"),
        row("---", "---", "---"),
    ))
    n_java = 0
    for path, source in java.items():
        name = path.rsplit("/", 1)[-1]
        for line, keys, argument in dynamic_menu_items(source):
            expression = re.sub(r"\s+", " ", argument)
            label = " / ".join(translation(key, base, german) for key in keys)
            lines.append(row(f"[{name}:{line}]({BROWSER}/{path}#L{line})", label, f"`{expression}`"))
            n_java += 1

    lines.extend((
        "",
        f"Umfang · {n_options} Einstellungszeilen, {n_xml} Einträge aus {len(menus)} Menüressourcen "
        f"und {n_java} im Java-Code erzeugte Menüeinträge.",
        "",
    ))
    return "\n".join(lines)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--check", action="store_true", help="fail if the inventory is stale")
    args = parser.parse_args()
    inventory = write_inventory()
    target = ROOT / "docs" / "upstream-menu-inventory.md"
    if args.check:
        if not target.exists() or target.read_text(encoding="utf-8") != inventory:
            print("Regenerate the menu inventory with scripts/update_menu_inventory.py", file=sys.stderr)
            return 1
    else:
        target.write_text(inventory, encoding="utf-8")
    print(inventory.splitlines()[-1])
    return 0


if __name__ == "__main__":
    sys.exit(main())
