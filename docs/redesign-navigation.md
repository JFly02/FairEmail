# Navigation und Einstellungen

Die App startet im gewählten Postfach oder im Einrichtungsdialog. Im Mail-Menü stehen **Verfassen**, **Posteingang**, **Suche** und **Einstellungen** oben. Konten, Ordner, gespeicherte Suchen, Mail-Werkzeuge und Hilfe bleiben dort erreichbar. Auf großen Displays kann die bestehende Seitenleiste geöffnet bleiben, während Nachrichtenliste und Unterhaltung nebeneinander erscheinen.

Zur Bestandsaufnahme gehören alle Einstellungsseiten, die statischen Menüressourcen und die im Java-Code erzeugten Einträge. Dort stehen die deutschen Beschriftungen, Ressourcen-IDs, direkten Einstellungsschlüssel und Quellorte. [Menübestand von FairEmail](upstream-menu-inventory.md)

## Hauptwege

| Aufgabe | Bisheriger Einstieg | Einstieg im Fork |
| --- | --- | --- |
| Mail lesen | Startansicht je Konfiguration, Konten und Ordner im Drawer | Die gewählte Startansicht bleibt wirksam. Der gemeinsame Posteingang hat einen festen Menüeintrag. |
| Mail verfassen | Schwebende Schaltfläche in der Liste, Kontenauswahl je Einrichtung | Im Mail-Menü steht Verfassen ganz oben. Die passende Absenderauswahl bleibt Teil des Einstiegs. |
| Nachrichten suchen | Suche in der Toolbar, Suchordner im Drawer | Die globale Suche hat einen eigenen Menüeintrag. Gespeicherte Suchen stehen in einem eigenen Abschnitt. |
| Konto oder Ordner wechseln | Dynamische Konten und Ordner, teilweise eingeklappt | Die Seitenleiste trennt Konten von kontenübergreifenden Ordnern. Ordner behalten ihre Aktionen und Zähler. |
| Einstellungen finden | Drawer öffnet eine Reihe horizontaler Tabs | Eine Übersichtsseite zeigt sieben Aufgabenbereiche. Die Suche springt zur konkreten Einstellung. |
| Regeln oder Vorlagen verwalten | Feste Einträge im Drawer neben Diagnose und Einstellungen | Regeln und Vorlagen stehen zusammen mit Vorgängen und Protokoll unter den Mail-Werkzeugen. |
| Hilfe finden | Ausklappbarer Drawer oder Setup-Menü | Hilfe und App-Info stehen in einem beschrifteten Abschnitt. Links und Aktionsverfügbarkeit folgen dem vorhandenen Build. |

## Einstellungen nach Aufgaben

| Einstieg | Seiten aus FairEmail | Beispiele |
| --- | --- | --- |
| Konten & Einrichtung | Grundeinstellungen | Konto hinzufügen, Absender bearbeiten, Berechtigungen prüfen |
| Posteingang & Bedienung | Darstellung, Verhalten | Farben, Lesedarstellung, Wischgesten, Nachrichtenaktionen |
| Empfangen & Senden | Empfangen, Senden, Verbindung | Synchronisierung, Zeitpläne, Versandverzögerung, WLAN und mobile Daten |
| Benachrichtigungen | Benachrichtigungen | Auslöser, Vorschauen, Anzeige und Schnellaktionen |
| Datenschutz & Sicherheit | Datenschutz, Verschlüsselung | Externe Bilder, Links, App-Sperre, OpenPGP, S/MIME und Zertifikate |
| Sicherung & Wiederherstellung | Sicherung | Einrichtung exportieren, importieren oder wiederherstellen |
| App & Integrationen | Integrationen, Verschiedenes | Optionale Dienste, Sprache, App-Wartung und Fehlerdiagnose |

Jede bisherige Seite hat einen Zielbereich. Stabile Seiten-IDs, Intent-Tabs, View-IDs, Einstellungsschlüssel und die bestehenden Listener bleiben die Verbindung zu FairEmails Funktionslogik. Dadurch greifen Verweise aus Benachrichtigungen und anderen Bildschirmen auf dieselben Einstellungen zu. Die Suche verwendet lokalisierte Ressourcentexte und berücksichtigt manuelle Einrichtung unter Host, Port, CC und BCC. Der Index lässt sich mit `python3 scripts/update_settings_catalog.py` aktualisieren.

## Ordner, Regeln, Vorlagen und Kontakte

| Aufgabe | Einstieg im Fork |
| --- | --- |
| Ordner finden oder verwalten | In der Ordnerliste gibt es ein eigenes Suchfeld. Jede Zeile hat ein Aktionsmenü für Eigenschaften, Regeln und Synchronisation. Der Editor hält Speichern im Sichtbereich. |
| Regeln bearbeiten | Details, Bedingungen und Aktion sind direkt anwählbar. Testen und Speichern bleiben unten erreichbar. |
| Vorlagen schreiben | Name und Inhalt stehen oben. Anhänge, Bilder, Links und Platzhalter sind unter Einfügen erreichbar. |
| Kontakte verwalten | Kontakte und blockierte Absender haben eigene Ansichten. Suche und Kontofilter arbeiten zusammen. |
| Zertifikate verwalten | Die Liste lässt sich nach Adresse, Name oder Fingerabdruck filtern. Gültigkeit und Aktionen stehen beim betreffenden Zertifikat. |
| Konto einrichten | Die Einrichtung bietet Servererkennung, IMAP, POP3 und Anbieteranmeldung als getrennte Wege. [Anbieterprofile und OAuth](provider-sign-in.md) |

## Kontextmenüs und Formulare

| Oberfläche | Vorhandene Funktionen | Ziel für die Bedienung |
| --- | --- | --- |
| Nachrichtenliste, Filter und Mehrfachauswahl | Suche, Filter, Sortierung, Aktualisieren, Gelesen-Status, Markierung, Snooze, Verschieben, Löschen, Spam und Schlagwörter | Auswahlstatus und Anzahl sichtbar halten. Häufige Aktionen direkt anbieten und ergänzende Aktionen mit Namen im Überlauf zeigen. |
| Unterhaltung und Nachricht | Antworten, Weiterleiten, Archivieren, Nachrichtenstatus, Absender und Empfänger, Anhänge, Original/Quelltext, Übersetzen, Druck, Datenschutz und Sicherheitsinformationen | Antworten und Weiterleiten am Nachrichteninhalt anbieten. Aktionen für die Unterhaltung und einzelne Nachrichten eindeutig beschriften. |
| Verfassen | Absender und Empfänger, CC/BCC, Formatierung, Vorlagen, Signatur, Anhänge, Vorschau, Verschlüsselung, später senden und Entwurf | Absenden, Entwurf und Anhänge jederzeit erkennbar halten. Versandoptionen am Senden bündeln und Adressfelder bei Bedarf öffnen. |
| Ordner und Konten | Eigenschaften, Synchronisation, Benachrichtigungskanäle, Abonnement, Reihenfolge, Farben, Ordnerregeln, Import und Export | Veränderungen am aktuellen Konto oder Ordner direkt dort anbieten. Datenverluste mit Ziel und Umfang der Aktion erläutern. |
| Regeln, Vorlagen, Identitäten und Kontakte | Anlegen, bearbeiten, kopieren, importieren, exportieren, ausführen, entfernen | Bearbeitung und Verwaltung in klar benannten Detailansichten bündeln. Kontext beim Wechsel zwischen Liste und Formular erhalten. |
| Anhänge, Links und externe Öffnung | Anzeigen, speichern, teilen, in App oder Browser öffnen, EML/DSN/AMP, Import, Widgets und Systemfreigabe | Androids Freigabe und Dateiauswahl als Systemübergänge behandeln. Vor externem Öffnen die Ziel-App oder Zieladresse zeigen, soweit der jeweilige Ablauf dies erlaubt. |

Diese Ziele beschreiben den Umbau der jeweiligen Detailoberfläche. Die Umsetzung im Quellcode und die Bestandsaufnahme lassen sich daran getrennt prüfen.

## Regeln für die Gestaltung

- **Auffindbarkeit.** Ein Ziel hat eine konsistente Bezeichnung. Suche, Zurück und ein sichtbarer Zugang zu häufigen Aktionen unterstützen dieselben Wege auf allen Bildschirmgrößen. [Apple Human Interface Guidelines zu Einstellungen](https://developer.apple.com/design/human-interface-guidelines/settings)
- **Rückmeldung und Kontrolle.** Laden, Speichern, Fehler und Versandstatus werden erklärt. Eine Bestätigung nennt bei einem irreversiblen Schritt das betroffene Konto, den Ordner oder die Anzahl der Nachrichten. Rückgängig bleibt verfügbar, wo FairEmail den Vorgang rückgängig machen kann. [Apple Design Principles](https://developer.apple.com/design/human-interface-guidelines/design-principles)
- **Barrierefreiheit.** Berührungsziele sind mindestens 48 dp groß, verständlich beschriftet und fokussierbar. Der Text kann wachsen. Auswahl, ungelesen und Fehler sind auch ohne Farbe erkennbar. Gesten haben eine beschriftete Alternative. [Android-Richtlinien für Barrierefreiheit](https://developer.android.com/guide/topics/ui/accessibility/apps), [Apple Human Interface Guidelines zu Barrierefreiheit](https://developer.apple.com/design/human-interface-guidelines/accessibility)
- **Android-Erscheinungsbild.** Material 3 liefert Oberflächenrollen, Typografie und Formen. Dynamische Systemfarben sind auf unterstützten Systemen verfügbar, wenn die Ansicht diese Option nutzt. Helles und dunkles Design behalten dieselbe Informationsstruktur. [Material 3](https://developer.android.com/develop/ui/compose/designsystems/material3), [Dynamische Farben in Android Views](https://developer.android.com/develop/ui/views/theming/dynamic-colors)

## Aufgaben für Gebrauchstests

| Aufgabe | Erfolgsbedingung |
| --- | --- |
| Wischgeste oder Versandverzögerung ändern | Über Kategorie und Suche erreichbar. Beim Zurückgehen bleibt der Orientierungspunkt erhalten. |
| Externe Bilder deaktivieren | Einstellung und Zustand sind in deutscher und englischer Sprache eindeutig benannt. |
| App aus den Android-Benachrichtigungseinstellungen öffnen | Der direkte Einstieg öffnet die Benachrichtigungsseite. |
| Mit TalkBack eine Mail finden und antworten | Reihenfolge, Betreff, ungelesener Zustand und Antwortaktion werden verständlich angesagt. |
| Auf dem großen Display zwischen Ordner, Nachricht und Einstellungen wechseln | Die gewählte Liste und Unterhaltung bleiben nachvollziehbar. |
| Konfiguration exportieren und in einer getrennten Installation importieren | Bestätigung nennt Umfang und Ergebnis. Die importierten Einstellungen sind auf den zugeordneten Seiten wiederauffindbar. |

Der [Menübestand](upstream-menu-inventory.md) lässt sich mit `python3 scripts/update_menu_inventory.py` aus dem festgeschriebenen FairEmail-Quellstand erzeugen.
