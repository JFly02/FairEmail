# FairEmail-Menüs im Ausgangsstand

Quellstand [`ed1b20f9bcdf`](https://github.com/M66B/FairEmail/commit/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f). Die Bestandsaufnahme ergänzt den [Navigationsplan](redesign-navigation.md). Sie basiert auf Ressourcen und Menüaufrufen im Quellcode. Die tatsächliche Sichtbarkeit hängt vom Konto, Ordner, Nachrichtenzustand, Android-API, App-Build und den gesetzten Optionen ab.

## Einstellungen

Die Seiten-ID bleibt für bestehende Ziele in Intents und Fragment-Ergebnissen erhalten. Die Tabellen enthalten Beschriftungen, Eingabefelder und Hinweise. Bei fehlender deutscher Übersetzung erscheint der Originaltext. `nosuggest` ist die Markierung der ursprünglichen Oberfläche für ihre Suche. Die Java-Schlüssel stammen aus direkten Zugriffen auf die Einstellungen der jeweiligen Seite.

### 0. Grundeinstellungen

Ziel **Konten & Einrichtung** · Intent-Tab `main` · [Layout](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/layout/fragment_setup.xml) · [Verhalten](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentSetup.java)

Direkte Einstellungsschlüssel · `debug`, `graph.contacts.`, `has_accounts`, `poll_interval`, `setup_extra`, `setup_welcome`, `suggest_sent`, `was_ignoring`

| Gruppe | XML-ID | Element | Beschriftung | Markierung |
| --- | --- | --- | --- | --- |
| cardWelcome | tvWelcome | TextView | Willkommen | nosuggest |
| cardWelcome | intro | TextView | Die Einrichtung eines Kontos ist mit nur drei Schritten erledigt und danach können Sie bereits E-Mails senden und empfangen | nosuggest |
| cardWelcome | simple | TextView | Es ist nicht notwendig, andere Optionen zu ändern | nosuggest |
| cardWelcome | issue | TextView | FairEmail wurde entwickelt, um Ihnen zu helfen, Ihre Privatsphäre zu schützen, und erforderte buchstäblich Tausende von Arbeitsstunden. Sollten Sie irgendwelche Probleme haben, wenden Sie sich bitte zuerst an mich, bevor Sie eine schlechte Bewertung abgeben. Ich bin gerne bereit zu helfen! | nosuggest |
| cardWelcome | analytics | TextView | FairEmail zeigt keine Werbung und verfolgt oder analysiert auch nicht Ihr Verhalten. | nosuggest |
| cardWelcome | tvFree | TextView | Kann diese App kostenlos verwendet werden? | nosuggest |
| cardWelcome | tvPrivacy | TextView | Datenschutzerklärung | nosuggest |
| cardWelcome | tvSupport | TextView | Support | nosuggest |
| cardWelcome | ibWelcome | ImageButton | – | nosuggest |
| cardWizard | title1 | TextView | Konten hinzufügen oder ändern | nosuggest |
| cardWizard | tvQuickIntro | TextView | In den meisten Fällen kann die Schaltfläche »Assistent« zum Hinzufügen eines Kontos verwendet werden. Ansonsten können die Serveradressen über die manuelle Einrichtung eingegeben oder geändert werden | nosuggest |
| cardWizard | tvNoInternet | TextView | Keine oder keine passende Internetverbindung | nosuggest |
| cardWizard | ibHelp | ImageButton | Hilfe | nosuggest |
| cardWizard | btnQuick | Button | Assistent | nosuggest |
| cardWizard | tvQuickRemarkMultiple | TextView | Der Assistent kann mehrfach verwendet werden, um mehrere Konten einzurichten | nosuggest |
| cardWizard | tvTutorials | TextView | Anleitungen | nosuggest |
| cardWizard | tvQuickNew | TextView | Ich benötige eine neue E-Mail-Adresse | nosuggest |
| cardWizard | ibManual | ImageButton | Ausklappen | nosuggest |
| cardWizard | tvManual | TextView | Manuelle Einrichtung und Kontooptionen | nosuggest |
| cardManual | classic | TextView | Klassische Konfiguration | nosuggest |
| cardManual | tvWizardHint | TextView | Der obige Assistent »Anderer Anbieter« funktioniert in der Regel auch für die Schnelleinrichtung und ist einfacher als die Eingabe aller Serverdaten. | nosuggest |
| cardManual | tvDocumentation | TextView | Bitte lesen Sie die Dokumentation Ihres E-Mail-Anbieters für die korrekte Konfiguration des E-Mail-Servers | nosuggest |
| cardManual | btnAccount | Button | Konten | nosuggest |
| cardManual | tvAccount | TextView | E-Mail empfangen | nosuggest |
| cardManual | tvImap | TextView | IMAP | nosuggest |
| cardManual | tvPop | TextView | POP3 | nosuggest |
| cardManual | btnIdentity | Button | Identitäten | nosuggest |
| cardManual | tvIdentity | TextView | E-Mail senden | nosuggest |
| cardManual | tvSmtp | TextView | SMTP | nosuggest |
| cardManual | tvAliases | TextView | Aliasse | nosuggest |
| cardManual | tvAccountIdentity | TextView | In den Kontoeinstellungen können Sie einen Namen, eine Farbe und Wischgesten festlegen, und in den Identitäts-Einstellungen können Sie eine Signatur sowie Standardadressen für „CC“ oder „BCC“ festlegen. | nosuggest |
| cardManual | tvExchangeSupport | TextView | Wird Microsoft Exchange unterstützt? | nosuggest |
| cardManual | tvIdentityWhat | TextView | Was ist eine Identität? | nosuggest |
| cardWizard | tvNoComposable | TextView | Das Versenden von E-Mails erfordert die Konfiguration einer Identität und in den Kontoeinstellungen die Auswahl eines Entwürfe-Ordners | nosuggest |
| cardWizard | btnInbox | Button | Zum Posteingang | nosuggest |
| cardPermissions | title2 | TextView | Berechtigungen erteilen | nosuggest |
| cardPermissions | tvContactPermissions | TextView | Um auf Kontaktinformationen zuzugreifen (optional) | nosuggest |
| cardPermissions | tvCalendarPermissions | TextView | Zum Speichern von Einladungen (optional) | nosuggest |
| cardPermissions | tvNotificationPermissions | TextView | So können Sie sich über neue Nachrichten benachrichtigen lassen (optional) | nosuggest |
| cardPermissions | tvPermissionsDone | TextView | Fertig | nosuggest |
| cardPermissions | btnPermissions | Button | Zulassen | nosuggest |
| cardPermissions | tvPermissionsWhy | TextView | Welche Berechtigungen werden benötigt und warum? | nosuggest |
| cardPermissions | tvImportContacts | TextView | Wie kann ich Kontakte importieren? | nosuggest |
| cardPermissions | ibGraphContacts | ImageButton | Info | nosuggest |
| cardPermissions | btnGraphContacts | Button | Outlook-Kontakte | nosuggest |
| cardDoze | title3 | TextView | Akkuoptimierung deaktivieren | nosuggest |
| cardDoze | tvDoze | TextView | Damit E-Mails zuverlässig im Hintergrund gesendet und empfangen werden | nosuggest |
| cardDoze | tvDozeDone | TextView | Fertig | nosuggest |
| cardDoze | btnDoze | Button | Verwalten | nosuggest |
| cardDoze | tvDoze15 | TextView | Die App kann nicht automatisch gestartet werden | nosuggest |
| cardDoze | tvDoze12 | TextView | Die App wird nicht ordnungsgemäß funktionieren | nosuggest |
| cardDoze | tvDozeHint | TextView | Obwohl dies widersprüchlich klingen mag, führt das Deaktivieren der Akkuoptimierung für diese App zu einem geringeren Akkuverbrauch | nosuggest |
| cardDoze | tvDozeWhy | TextView | Warum sollte die Akkuoptimierung deaktiviert werden? | nosuggest |
| cardDoze | tvKilling | TextView | Dieses Gerät könnte den Synchronisationsdienst anhalten | nosuggest |
| cardDoze | tvBackgroundRestricted | TextView | Hintergrundbeschränkungen sind aktiviert | nosuggest |
| cardDoze | btnBackgroundRestricted | Button | Verwalten | nosuggest |
| cardDoze | tvDataSaver | TextView | Datensparmodus aktiviert | nosuggest |
| cardDoze | btnDataSaver | Button | Verwalten | nosuggest |
| cardDoze | tvStamina | TextView | Stamina mode is enabled | nosuggest |
| cardDoze | cbAlways | CheckBox | Sofortige Benachrichtigungen über neue Nachrichten | nosuggest |
| cardDoze | tvAlwaysRemark | TextView | Wenn aktiviert, können instabile Verbindungen, alte Netzwerkhardware usw. zu einem höheren Akkuverbrauch führen | nosuggest |
| cardDoze | tvBatteryUsage | TextView | Hoher Akkuverbrauch? | nosuggest |
| cardDoze | tvSyncStopped | TextView | Synchronisation angehalten? | nosuggest |
| cardExtra | tvExtra | TextView | Extra | – |
| cardExtra | btnNotification | Button | Überwachungskanal | – |
| cardExtra | tvNotificationHint | TextView | Zum Deaktivieren der Benachrichtigung für die App-Überwachung | – |
| cardExtra | btnDefaultIdentity | Button | Standardadresse auswählen | – |
| cardExtra | btnSignature | Button | Signatur bearbeiten | – |
| cardExtra | btnReorderAccounts | Button | Konten sortieren | – |
| cardExtra | btnReorderFolders | Button | Ordner sortieren | – |
| cardExtra | btnPassword | Button | Passwort ändern | – |
| cardExtra | btnDelete | Button | Konto löschen | – |
| cardExtra | tvDeleteHint | TextView | Dadurch werden nur Konten aus der App entfernt | – |
| cardExtra | btnApp | Button | Android-App-Einstellungen | – |
| cardExtra | btnMore | Button | Weitere Optionen | – |
| cardExtra | tvSupportHint | TextView | Haben Sie eine Frage oder ein Problem? | – |
| cardExtra | btnSupport | Button | Support | – |
| cardExtra | ibExtra | ImageButton | – | – |

### 1. Empfangen

Ziel **Empfangen & Senden** · Intent-Tab `sync` · [Layout](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/layout/fragment_options_synchronize.xml) · [Verhalten](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentOptionsSynchronize.java)

Direkte Einstellungsschlüssel · `auto_optimize`, `check_authentication`, `check_blocklist`, `check_mx`, `check_reply_domain`, `check_tls`, `delete_unseen`, `enabled`, `gmail_thread_id`, `outlook_categories`, `outlook_thread_id`, `poll_interval`, `poll_metered`, `poll_unmetered`, `schedule`, `schedule_day`, `schedule_end`, `schedule_end_weekend`, `schedule_start`, `schedule_start_weekend`, `subject_threading`, `subscriptions`, `sync_added_folders`, `sync_flagged`, `sync_folders`, `sync_folders_poll`, `sync_kept`, `sync_nodate`, `sync_quick_imap`, `sync_quick_pop`, `sync_shared_folders`, `sync_unseen`, `tune_keep_alive`, `use_blocklist`, `use_blocklist_pop`

| Gruppe | XML-ID | Element | Beschriftung | Markierung |
| --- | --- | --- | --- | --- |
| – | tvDefault | TextView | Alle Optionen haben häufig verwendete Standardwerte, die für die Verwendung der App nicht geändert werden müssen | – |
| – | ibHelp | ImageButton | – | – |
| cardGeneral | tvCaptionGeneral | TextView | Allgemein | – |
| cardGeneral | swEnabled | SwitchCompat | Nachrichten für alle Konten empfangen | – |
| cardGeneral | tvManualHint | TextView | Wenn der Nachrichtenempfang deaktiviert ist, ist es immer noch möglich, Nachrichten manuell zu empfangen, indem Sie die Nachrichtenliste nach unten ziehen | – |
| cardGeneral | btnBlockedSenders | Button | Gesperrte Absender | – |
| cardGeneral | btnUnblockAll | Button | Alle entsperren | – |
| cardWhen | tvWhen | TextView | Wann | – |
| cardWhen | swOptimize | SwitchCompat | Automatisch optimieren | – |
| cardWhen | tvOptimizeHint | TextView | Das kann die Synchronisationshäufigkeit ändern, um den Akkuverbrauch zu verringern, abhängig von den Fähigkeiten und dem Verhalten des E-Mail-Servers | – |
| cardWhen | ibOptimizeInfo | ImageButton | Info | – |
| cardWhen | spPollInterval | SpinnerEx | – | – |
| cardWhen | tvPollBattery | TextView | Das kann zu einem hohen Akkuverbrauch führen! | – |
| cardWhen | tvPollHint | TextView | Bei der regelmäßigen Überprüfung auf neue Nachrichten werden jedes Mal lokale und entfernte Nachrichten verglichen, was ein aufwendiger Vorgang ist, der zu einem zusätzlichen Akkuverbrauch führen kann, insbesondere wenn viele Nachrichten vorhanden sind. Nachrichten immer empfangen verhindert das durch fortlaufendes Verfolgen von Änderungen. | – |
| cardWhen | tvExempted | TextView | Nachrichten für diese Konten immer empfangen | – |
| cardWhen | tvPollExempted | TextView | Mit den folgenden Ausnahmen: | – |
| cardWhen | swPollMetered | SwitchCompat | Regelmäßig auf neue Nachrichten prüfen, während ein getaktetes Netzwerk verwendet wird | – |
| cardWhen | swPollUnmetered | SwitchCompat | Regelmäßig auf neue Nachrichten prüfen, während ein nicht getaktetes Netzwerk verwendet wird | – |
| cardWhen | swSchedule | SwitchCompat | Zeitplan | – |
| cardWhen | tvSchedulePro | TextView | Das ist eine Pro-Funktion | – |
| cardWhen | tvScheduleWorkDays | TextView | Werktage | – |
| cardWhen | tvScheduleWeekend | TextView | Wochenende | – |
| cardWhen | ibWeekend | ImageButton | Einstellungen | – |
| cardWhen | tvScheduleHint | TextView | Auf eine Zeit tippen, um eine Zeit festzulegen | – |
| cardWhen | cbDay0 | CheckBox | – | – |
| cardWhen | cbDay1 | CheckBox | – | – |
| cardWhen | cbDay2 | CheckBox | – | – |
| cardWhen | cbDay3 | CheckBox | – | – |
| cardWhen | cbDay4 | CheckBox | – | – |
| cardWhen | cbDay5 | CheckBox | – | – |
| cardWhen | cbDay6 | CheckBox | – | – |
| cardWhen | ibSchedules | ImageButton | Info | – |
| cardWhen | tvScheduleIgnore | TextView | Zeitpläne können in den erweiterten Kontoeinstellungen deaktiviert werden | – |
| cardAdvanced | tvAdvanced | TextView | Erweitert | – |
| cardAdvanced | tvQuickSync | TextView | Schnellsynchronisation | – |
| cardAdvanced | swQuickSyncImap | SwitchCompat | IMAP | – |
| cardAdvanced | swQuickSyncPop | SwitchCompat | POP3 | – |
| cardAdvanced | tvQuickSyncHint | TextView | Dadurch wird der Datenverbrauch verringert, aber neue Nachrichten könnten verpasst werden, wenn der E-Mail-Server die Standards nicht befolgt | – |
| cardAdvanced | swNodate | SwitchCompat | Nachrichten ohne Datum empfangen | – |
| cardAdvanced | tvNodateHint | TextView | Einige Anbieter speichern Nachrichten mit einem unbekannten, ungültigen oder zukünftigen Datum als Nachrichten ohne Datum | – |
| cardAdvanced | swUnseen | SwitchCompat | Alle ungelesenen Nachrichten empfangen | – |
| cardAdvanced | tvUnseenHint | TextView | Einige Anbieter unterstützen das nicht ordnungsgemäß, was möglicherweise zur Synchronisation keiner oder aller Nachrichten führen kann | – |
| cardAdvanced | tvUnseenHintData | TextView | Dadurch kann ein hoher Datenverbrauch entstehen! | – |
| cardAdvanced | swFlagged | SwitchCompat | Alle markierten Nachrichten empfangen | – |
| cardAdvanced | tvFlaggedHint | TextView | Einige Anbieter unterstützen das nicht ordnungsgemäß, was möglicherweise zur Synchronisation keiner oder aller Nachrichten führen kann | – |
| cardAdvanced | tvFlaggedHintData | TextView | Dadurch kann ein hoher Datenverbrauch entstehen! | – |
| cardAdvanced | swDeleteUnseen | SwitchCompat | Alte ungelesene Nachrichten löschen | – |
| cardAdvanced | tvDeleteUnseen | TextView | Wenn deaktiviert, bleiben ungelesene Nachrichten dauerhaft auf dem Gerät erhalten | – |
| cardAdvanced | swSyncKept | SwitchCompat | Überprüfen, ob alte Nachrichten vom Server entfernt wurden | – |
| cardAdvanced | tvSyncKeptHint | TextView | Dadurch werden zusätzliche Daten übertragen und zusätzliche Akkuladung verbraucht, insbesondere wenn viele Nachrichten auf dem Gerät gespeichert sind | – |
| cardAdvanced | swGmailThread | SwitchCompat | Nachrichten in Gmail-Konten im Stil von Gmail gruppieren | – |
| cardAdvanced | tvGmailThreadHint | TextView | Das betrifft nur neu empfangene Nachrichten und kann bestehende Gruppen beschädigen | – |
| cardAdvanced | swOutlookThread | SwitchCompat | Use Outlook thread index | – |
| cardAdvanced | tvOutlookThreadHint | TextView | Das betrifft nur neu empfangene Nachrichten und kann bestehende Gruppen beschädigen | – |
| cardAdvanced | swSubjectThreading | SwitchCompat | Nachrichten nach Absender und Betreff gruppieren | – |
| cardAdvanced | tvSubjectThreading | TextView | Nur Nachrichten, die in den letzten %1$d Stunden empfangen wurden | – |
| cardAdvanced | swOutlookCategories | SwitchCompat | Outlook-Kategorien synchronisieren | – |
| cardAdvanced | tvOutlookCategories | TextView | Outlook-Kategorien können wegen Einschränkungen der Outlook-IMAP-Server nur abgerufen und nicht automatisch aktualisiert werden | – |
| cardAdvanced | swSyncFolders | SwitchCompat | Ordnerliste synchronisieren | – |
| cardAdvanced | tvSyncFolders | TextView | Das Deaktivieren dieser Option verringert den Daten- und Akkuverbrauch etwas, deaktiviert aber auch das Aktualisieren der Ordnerliste | – |
| cardAdvanced | swSyncFoldersPoll | SwitchCompat | Ordnerliste aktiv synchronisieren | – |
| cardAdvanced | tvSyncFoldersPoll | TextView | Synchronisiert die Ordnerliste regelmäßig und zusätzlich nach der Verbindung mit einem Konto | – |
| cardAdvanced | swSyncSharedFolders | SwitchCompat | Listen der freigegebenen Ordner synchronisieren | – |
| cardAdvanced | swSyncAdded | SwitchCompat | Synchronisation für neue Benutzerordner aktivieren | – |
| cardAdvanced | swSubscriptions | SwitchCompat | Abonnierte Ordner verwalten | – |
| cardAdvanced | swTuneKeepAlive | SwitchCompat | Aktivitätsintervall automatisch anpassen | – |
| cardChecks | tvCaptionChecks | TextView | Prüfen | – |
| cardChecks | swCheckAuthentication | SwitchCompat | Nachrichtenauthentifizierung prüfen | – |
| cardChecks | tvCheckAuthenticationHint | TextView | Damit werden die Ergebnisse der DKIM-, SPF- und DMARC-Authentifizierung geprüft, wie sie vom E-Mail-Server durchgeführt werden | – |
| cardChecks | ibCheckAuthenticationInfo | ImageButton | Info | – |
| cardChecks | swCheckTls | SwitchCompat | Transport Layer Security (TLS) überprüfen | – |
| cardChecks | tvCheckTlsHint | TextView | Dies zeigt ein grünes Schild, sofern eine Nachricht von allen Servern sicher übermittelt wurde | – |
| cardChecks | ibCheckTlsInfo | ImageButton | Info | – |
| cardChecks | swCheckReply | SwitchCompat | Antwort-An-E-Mail-Adressen bei der Synchronisation von Nachrichten prüfen | – |
| cardChecks | tvCheckReplyHint | TextView | Überprüft, ob die Domain des Absenders und die Antwort-An-Adresse identisch sind | – |
| cardChecks | swCheckMx | SwitchCompat | Absender-E-Mail-Adressen bei der Synchronisation von Nachrichten prüfen | – |
| cardChecks | tvCheckMxHint | TextView | Überprüft, ob DNS-MX-Einträge vorhanden sind | – |
| cardChecks | tvCheckMxWarning | TextView | Dadurch wird die Synchronisation von Nachrichten verlangsamt | – |
| cardChecks | swCheckBlocklist | SwitchCompat | Prüfen, ob die Domain des Absenders auf einer Spam-Sperrliste enthalten ist | – |
| cardChecks | tvCheckBlocklistWarning | TextView | Dadurch wird die Synchronisation von Nachrichten verlangsamt | – |
| cardChecks | swUseBlocklist | SwitchCompat | Nachrichten, deren Domains in einer Sperrliste enthalten sind, in den Spam-Ordner verschieben | – |
| cardChecks | swUseBlocklistPop | SwitchCompat | Nachrichten von Domains auf einer Sperrliste überspringen (nur POP3) | – |
| cardChecks | tvUseBlocklistPopHint | TextView | Nachrichten von gesperrten Absendern werden nicht heruntergeladen. Wenn »Nachrichten auf Server belassen« deaktiviert ist, gehen diese Nachrichten dauerhaft verloren! | – |
| cardChecks | tvBlocklistWarning | TextView | Sperrlisten sind nicht perfekt und können mehr als nur Spam sperren! | – |

### 2. Senden

Ziel **Empfangen & Senden** · Intent-Tab `send` · [Layout](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/layout/fragment_options_send.xml) · [Verhalten](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentOptionsSend.java)

Direkte Einstellungsschlüssel · `alt_fwd`, `alt_re`, `answer_action`, `answer_single`, `attach_new`, `auto_identity`, `auto_link`, `auto_save_dot`, `auto_save_paragraph`, `compose_color`, `compose_font`, `compose_monospaced`, `compose_text_size`, `discard_delete`, `extended_reply`, `format_flowed`, `forward_new`, `keyboard`, `keyboard_margin`, `keyboard_no_fullscreen`, `lookup_mx`, `plain_only`, `plain_only_reply`, `prefix_count`, `prefix_once`, `purge_contact_age`, `purge_contact_freq`, `quote_limit`, `quote_reply`, `receipt_default`, `receipt_legacy`, `receipt_type`, `remove_signatures`, `reply_all`, `reply_move`, `reply_move_inbox`, `resize_reply`, `save_revisions`, `send_at_top`, `send_chips`, `send_delayed`, `send_nav_color`, `send_partial`, `send_pending`, `send_reminders`, `send_retry_max`, `send_undo`, `separate_reply`, `signature_forward`, `signature_location`, `signature_new`, `signature_reply`, `signature_reply_once`, `sound_sent`, `suggest_account`, `suggest_frequently`, `suggest_names`, `suggest_received`, `suggest_sent`, `template_reply`, `usenet_signature`, `write_below`

| Gruppe | XML-ID | Element | Beschriftung | Markierung |
| --- | --- | --- | --- | --- |
| – | tvDefault | TextView | Alle Optionen haben häufig verwendete Standardwerte, die für die Verwendung der App nicht geändert werden müssen | – |
| – | ibHelp | ImageButton | – | – |
| cardGeneral | tvCaptionGeneral | TextView | Allgemein | – |
| cardGeneral | swKeyboard | SwitchCompat | Standardmäßig Tastatur anzeigen | – |
| cardGeneral | swKeyboardMargin | SwitchCompat | Einen Rand über der Tastatur hinzufügen | – |
| cardGeneral | swKeyboardNoFullscreen | SwitchCompat | Vollbild-Tastatur verhindern | – |
| cardGeneral | swSuggestNames | SwitchCompat | Namen und E-Mail-Adressen verwenden | – |
| cardGeneral | tvSuggestNames | TextView | Wenn deaktiviert, werden nur E-Mail-Adressen bei der Auswahl von Kontakten verwendet | – |
| cardGeneral | tvSuggestLocal | TextView | Lokal gespeicherte Kontakte vorschlagen | – |
| cardGeneral | tvSuggestLocalHint | TextView | Zusätzlich zu den von Android bereitgestellten Kontakten. Kontaktdaten werden nur für neu gesendete oder empfangene Nachrichten gespeichert, wenn es aktiviert ist. | – |
| cardGeneral | swSuggestSent | SwitchCompat | Adressen aus gesendeten Nachrichten vorschlagen | – |
| cardGeneral | swSuggestReceived | SwitchCompat | Adressen aus empfangenen Nachrichten vorschlagen | – |
| cardGeneral | swSuggestFrequently | SwitchCompat | Vorgeschlagene Adressen nach Verwendungshäufigkeit sortieren | – |
| cardGeneral | swSuggestAccount | SwitchCompat | Vorschläge auf aktuelles Konto begrenzen | – |
| cardGeneral | tvSuggestAccount | TextView | Das betrifft nur lokale Kontakte, weil Kontakte im Android-Adressbuch nicht mit bestimmten Konten verknüpft sind | – |
| cardGeneral | swAutoIdentity | SwitchCompat | Identitäten für neue Nachrichten automatisch auswählen | – |
| cardGeneral | tvAutoIdentity | TextView | Dadurch wird die letzte Identität ausgewählt, die bei der Auswahl eines Empfängers für neue Nachrichten verwendet wurde | – |
| cardGeneral | tvAutoDeleteLocal | TextView | Lokale Kontakte automatisch löschen, die älter sind und weniger verwendet wurden als: | – |
| cardGeneral | etAutoDeleteAge | EditTextPlain | – | – |
| cardGeneral | tvAutoDeleteAge | TextView | Monate | – |
| cardGeneral | etAutoDeleteFreq | EditTextPlain | – | – |
| cardGeneral | btnLocalContacts | Button | Verwalten | – |
| cardGeneral | swSendChips | SwitchCompat | Adressblasen anzeigen | – |
| cardGeneral | swNavColor | SwitchCompat | Identitätsfarbe für die untere Aktionsleiste verwenden | – |
| cardGeneral | swSendReminders | SwitchCompat | Erinnerungen anzeigen | – |
| cardGeneral | tvSendReminders | TextView | Eine Warnung anzeigen, wenn der Nachrichtentext oder der Betreff leer ist oder wenn ein Anhang zu fehlen scheint | – |
| cardGeneral | swSendPending | SwitchCompat | Nicht aufdringliches Symbol für verzögertes Senden anzeigen | – |
| cardGeneral | swSaveRevisions | SwitchCompat | Verlauf von Entwürfen speichern, um das Rückgängigmachen und Wiederherstellen zu ermöglichen | – |
| cardGeneral | swAutoSaveParagraph | SwitchCompat | Entwurf nach jedem Absatz automatisch speichern | – |
| cardGeneral | swAutoSaveDot | SwitchCompat | Entwurf nach jedem Satz automatisch speichern | – |
| cardGeneral | swDiscardDelete | SwitchCompat | Entwürfe beim Verwerfen dauerhaft löschen | – |
| cardGeneral | tvSendDelayed | TextView | Senden von Nachrichten verzögern | – |
| cardGeneral | spSendDelayed | SpinnerEx | – | – |
| cardGeneral | swSendUndo | SwitchCompat | Option zum Rückgängigmachen des Sendevorgangs anzeigen | – |
| cardGeneral | tvAnswerActionSingle | TextView | Kurzes Drücken auf die Schaltfläche »Antworten« wird: | – |
| cardGeneral | spAnswerActionSingle | SpinnerEx | – | – |
| cardGeneral | tvAnswerActionLong | TextView | Langes Drücken auf die Schaltfläche »Antworten« wird: | – |
| cardGeneral | spAnswerActionLong | SpinnerEx | – | – |
| cardGeneral | btnSound | Button | Benachrichtigungston festlegen | – |
| cardMessage | tvCaptionMessage | TextView | Nachricht | – |
| cardMessage | btnComposeColor | ViewButtonColor | Standard-Textfarbe | – |
| cardMessage | tvComposeColorHint | TextView | Sehr helle oder sehr dunkle Farben führen zu unleserlichen Nachrichten auf der Seite des Empfängers | – |
| cardMessage | tvComposeFont | TextView | Standardschriftart | – |
| cardMessage | spComposeFont | SpinnerEx | – | – |
| cardMessage | spComposeTextSize | SpinnerEx | – | – |
| cardMessage | tvComposeFontHint | TextView | Standard bedeutet, dass die auf der Empfängerseite gewählte Schriftart beibehalten wird | – |
| cardMessage | swComposeMonospaced | SwitchCompat | Festbreitenschriftart für Nachrichten im einfachen Text verwenden | – |
| cardMessage | swPrefixOnce | SwitchCompat | »Re:« und »Fwd:« nur einmal beim Antworten oder Weiterleiten voranstellen | – |
| cardMessage | swPrefixCount | SwitchCompat | Zähler zum Antwortpräfix hinzufügen | – |
| cardMessage | tvAltReFws | TextView | Alternative Präfixe für »Antworten« bzw. »Weiterleiten« | – |
| cardMessage | rgRe | RadioGroup | – | – |
| cardMessage | rbRe1 | RadioButton | Re: %1$s | – |
| cardMessage | rbRe2 | RadioButton | AW: %1$s | – |
| cardMessage | rgFwd | RadioGroup | – | – |
| cardMessage | rbFwd1 | RadioButton | Fwd: %1$s | – |
| cardMessage | rbFwd2 | RadioButton | Wg: %1$s | – |
| cardMessage | swSeparateReply | SwitchCompat | Eine horizontale Linie vor einer Antwort/Weiterleitung einfügen | – |
| cardMessage | swExtendedReply | SwitchCompat | Erweiterte Antwort-/Weiterleitungs-Kopfzeile verwenden | – |
| cardMessage | tvTemplateReply | TextView | Kopfzeilenvorlage für »Antworten« bzw. »Weiterleiten« | – |
| cardMessage | etTemplateReply | EditTextPlain | – | – |
| cardMessage | tvTemplateReplyHint | TextView | HTML wird zugelassen. Verfügbare Platzhalter: %1$s | – |
| cardMessage | swWriteBelow | SwitchCompat | Unter dem zitierten Text des Absenders schreiben | – |
| cardMessage | tvWriteBelowHint | TextView | Ein Empfänger könnte Ihre Antwort verpassen, wenn zum Beispiel eine längere Nachricht abgeschnitten wird | – |
| cardMessage | swQuoteReply | SwitchCompat | Beantworteten Text zitieren | – |
| cardMessage | swQuoteLimit | SwitchCompat | Anzahl der verschachtelten Zitate begrenzen | – |
| cardMessage | swResizeReply | SwitchCompat | Größe der Bilder im Antworttext ändern | – |
| cardMessage | tvSignatureLocation | TextView | Signaturposition | – |
| cardMessage | spSignatureLocation | SpinnerEx | – | – |
| cardMessage | swSignatureNew | SwitchCompat | Signatur für neue Nachrichten verwenden | – |
| cardMessage | swSignatureReply | SwitchCompat | Signatur beim Antworten verwenden | – |
| cardMessage | swSignatureReplyOnce | SwitchCompat | Nur bei der ersten Antwort | – |
| cardMessage | swSignatureForward | SwitchCompat | Signatur beim Weiterleiten verwenden | – |
| cardMessage | btnEditSignature | Button | Signatur bearbeiten | – |
| cardAdvanced | tvCaptionAdvanced | TextView | Erweitert | – |
| cardAdvanced | swSendAtTop | SwitchCompat | Schaltfläche »Senden« oben anzeigen | – |
| cardAdvanced | swAttachNew | SwitchCompat | Einen neuen Nachrichtenentwurf für freigegebene Adressen und Dateien erstellen | – |
| cardAdvanced | tvAttachNewHint | TextView | Anderenfalls dem aktuellen Nachrichtenentwurf freigegebene Adressen oder Dateien hinzufügen | – |
| cardAdvanced | swAutoLink | SwitchCompat | Links automatisch erstellen | – |
| cardAdvanced | swPlainOnly | SwitchCompat | Standardmäßig nur einfachen Text senden | – |
| cardAdvanced | swPlainOnlyReply | SwitchCompat | Beim Antworten auf eine Nachricht im einfachen Text automatisch einfachen Text verwenden | – |
| cardAdvanced | swFormatFlowed | SwitchCompat | »format flowed« für einfachen Text | – |
| cardAdvanced | swUsenetSignature | SwitchCompat | Usenet-Signaturkonvention befolgen | – |
| cardAdvanced | tvUsenetSignatureHint | TextView | Signaturtrenner »-- « zwischen Text und Signatur einfügen | – |
| cardAdvanced | swRemoveSignatures | SwitchCompat | Erkannte Signaturen entfernen | – |
| cardAdvanced | tvRemoveSignaturesHint | TextView | Das kann dazu führen, dass zu wenig oder zu viel Text entfernt wird | – |
| cardAdvanced | swReceipt | SwitchCompat | Empfangs-/Lesebestätigung standardmäßig anfordern | – |
| cardAdvanced | tvReceiptType | TextView | Wenn eine Bestätigung angefordert wird, dann | – |
| cardAdvanced | spReceiptType | SpinnerEx | – | – |
| cardAdvanced | swReceiptLegacy | SwitchCompat | Kopfzeilen der alten Empfangsanforderung verwenden | – |
| cardAdvanced | swForwardNew | SwitchCompat | Beim Weiterleiten eine neue Unterhaltung beginnen | – |
| cardAdvanced | swLookupMx | SwitchCompat | Überprüft die Empfänger-E-Mail-Adressen vor dem Senden per DNS MX | – |
| cardAdvanced | tvCheckMxHint | TextView | Überprüft, ob DNS-MX-Einträge vorhanden sind | – |
| cardAdvanced | swReplyMove | SwitchCompat | Beim Antworten auf eine Nachricht die Antwort im selben Ordner speichern | – |
| cardAdvanced | swReplyMoveInbox | SwitchCompat | Auch für Nachrichten im Posteingang | – |
| cardAdvanced | tvReplyMoveHint | TextView | Der E-Mail-Server könnte die Nachrichten trotzdem in den Ordner für gesendete Nachrichten hinzufügen | – |
| cardAdvanced | tvSendRetryMax | TextView | Maximale Sendeversuche | – |
| cardAdvanced | etSendRetryMax | EditTextPlain | – | – |
| cardAdvanced | tvSendRetryHint | TextView | Bei Verbindungsänderungen wird der Sendeversuch wiederholt | – |
| cardAdvanced | swSendPartial | SwitchCompat | Ungültige Adressen beim Senden ignorieren | – |
| cardAdvanced | tvSendPartialHint | TextView | Sollten einige Adressen ungültig sein, wird dennoch eine Nachricht an die anderen Adressen gesendet | – |

### 3. Verbindung

Ziel **Empfangen & Senden** · Intent-Tab `connection` · [Layout](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/layout/fragment_options_connection.xml) · [Verhalten](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentOptionsConnection.java)

Direkte Einstellungsschlüssel · `bc_fips`, `bc_pq_only`, `bind_socket`, `bouncy_castle`, `cert_strict`, `cert_transparency`, `check_names`, `debug`, `dns_clear`, `dns_custom`, `dns_extra`, `download`, `download_eml`, `download_headers`, `download_limited`, `download_plain`, `http_redirect`, `metered`, `open_safe`, `prefer_ip4`, `prefer_ip6`, `require_validated`, `require_validated_captive`, `rlah`, `roaming`, `ssl_harden`, `ssl_harden_strict`, `ssl_update`, `standalone_vpn`, `tcp_keep_alive`, `timeout`, `vpn_only`

| Gruppe | XML-ID | Element | Beschriftung | Markierung |
| --- | --- | --- | --- | --- |
| – | tvDefault | TextView | Alle Optionen haben häufig verwendete Standardwerte, die für die Verwendung der App nicht geändert werden müssen | – |
| – | ibHelp | ImageButton | – | – |
| cardGeneral | tvCaptionGeneral | TextView | Allgemein | – |
| cardGeneral | swMetered | SwitchCompat | Getaktete Verbindungen verwenden | – |
| cardGeneral | tvMeteredHint | TextView | Getaktete Verbindungen sind in der Regel mobile Verbindungen oder bezahlte WLAN-Zugangspunkte | – |
| cardGeneral | tvMeteredWarning | TextView | Das Deaktivieren dieser Option deaktiviert das Empfangen und Senden von Nachrichten über mobile Internetverbindungen | – |
| cardGeneral | tvDownload | TextView | Automatisches Herunterladen von E-Mails und Anhängen auf getakteten Verbindungen bis zu einer Größe von | – |
| cardGeneral | spDownload | SpinnerEx | – | – |
| cardGeneral | swDownloadLimited | SwitchCompat | Gilt auch auf nicht getakteten Verbindungen | – |
| cardGeneral | swRoaming | SwitchCompat | Nachrichten und Anhänge bei Roaming herunterladen | – |
| cardGeneral | tvRoamingHint | TextView | Die Kopfzeilen der Nachrichten werden beim Roaming immer abgerufen. Sie können die Roaming-Einstellung des Geräts verwenden, um das Internet während des Roamings zu deaktivieren. | – |
| cardGeneral | swRlah | SwitchCompat | Roaming wie zu Hause | – |
| cardGeneral | tvRlahHint | TextView | Unter der Annahme, dass kein Roaming innerhalb der EU stattfindet | – |
| cardAdvanced | tvAdvanced | TextView | Erweitert | – |
| cardAdvanced | swDownloadHeaders | SwitchCompat | Alle Kopfzeilen der Nachricht herunterladen | – |
| cardAdvanced | tvDownloadHeadersHint | TextView | Dadurch wird der Akku-, Daten- und Speicherplatzverbrauch erhöht | – |
| cardAdvanced | swDownloadEml | SwitchCompat | Rohnachrichtendateien herunterladen | – |
| cardAdvanced | tvDownloadEmlHint | TextView | Dadurch wird der Akku-, Daten- und Speicherplatzverbrauch erhöht | – |
| cardAdvanced | swDownloadPlain | SwitchCompat | Standardmäßig nur einfache Textteile herunterladen (falls verfügbar) | – |
| cardAdvanced | tvPlainHint | TextView | Das Aktivieren dieser Funktion begrenzt den Datenverbrauch, aber Nachrichten werden ohne Formatierung und ohne Bilder angezeigt | – |
| cardAdvanced | tvPlainRemark | TextView | Der einfache Textteil enthält nicht immer die vollständige Nachricht! | – |
| cardAdvanced | swValidated | SwitchCompat | Validierte (geprüfte) Verbindung voraussetzen | – |
| cardAdvanced | swValidatedCaptive | SwitchCompat | Validierte Captive-Portal-Verbindung voraussetzen | – |
| cardAdvanced | tvValidatedHint | TextView | Dadurch könnten Nachrichten nicht synchronisiert werden, zum Beispiel beim Verwenden eines VPNs, aber auch in anderen Situationen | – |
| cardAdvanced | swVpnOnly | SwitchCompat | Nur über ein VPN verbinden | – |
| cardAdvanced | tvTimeout | TextView | Zeitüberschreitung der Verbindung (Sekunden) | – |
| cardAdvanced | tvTimeoutHint | TextView | Die Zeitüberschreitung beim Lesen oder Schreiben wird auf das Doppelte der Verbindungszeitüberschreitung festgelegt. Höhere Werte führen zu einem höheren Akkuverbrauch. | – |
| cardAdvanced | etTimeout | EditTextPlain | – | – |
| cardAdvanced | swPreferIp4 | SwitchCompat | IPv4 gegenüber IPv6 bevorzugen | – |
| cardAdvanced | swPreferIp6 | SwitchCompat | IPv6 gegenüber IPv4 bevorzugen | – |
| cardAdvanced | swBindSocket | SwitchCompat | Bind sockets to the active network | nosuggest |
| cardAdvanced | swStandaloneVpn | SwitchCompat | Standalone VPN | nosuggest |
| cardAdvanced | swDnsCustom | SwitchCompat | Benutzerdefinierten DNS-Resolver verwenden | nosuggest |
| cardAdvanced | tvDnsExtra | TextView | Bevorzugte DNS-Server-Adressen (durch Kommas getrennt) | nosuggest |
| cardAdvanced | etDnsExtra | EditTextPlain | – | – |
| cardAdvanced | swDnsClear | SwitchCompat | DNS-Cache bei Verbindungsänderungen leeren | nosuggest |
| cardAdvanced | swTcpKeepAlive | SwitchCompat | TCP keep alive | nosuggest |
| cardAdvanced | tvTcpKeepAliveHint | TextView | Das Aktivieren dieser Funktion kann bei einigen Geräten zu Verbindungsproblemen führen und den Akkuverbrauch erhöhen | – |
| cardAdvanced | swSslUpdate | SwitchCompat | Aktualisierten SSL-Anbieter verwenden | – |
| cardAdvanced | tvSslUpdateHint | TextView | Dadurch wird die App neu gestartet | – |
| cardAdvanced | swSslHarden | SwitchCompat | SSL-Verbindungen stärken | – |
| cardAdvanced | tvSslHardenHint | TextView | Das Aktivieren dieser Funktion deaktiviert schwache SSL-Protokolle und Chiffren, was zu Verbindungsproblemen führen kann | – |
| cardAdvanced | swSslHardenStrict | SwitchCompat | TLS 1.3 voraussetzen | – |
| cardAdvanced | swCertStrict | SwitchCompat | Strenge Zertifikatsprüfung | – |
| cardAdvanced | tvCertStrictHint | TextView | Das Deaktivieren dieser Option sorgt für eine weniger strenge Überprüfung von Serverzertifikaten | – |
| cardAdvanced | swCertTransparency | SwitchCompat | Zertifikatstransparenz | nosuggest |
| cardAdvanced | ibCertTransparency | ImageButton | Info | nosuggest |
| cardAdvanced | swCheckNames | SwitchCompat | Hostnamen mit Serverzertifikaten abgleichen | – |
| cardAdvanced | swOpenSafe | SwitchCompat | Nur sichere Verbindungen öffnen | – |
| cardAdvanced | tvOpenSafeHint | TextView | Das Aktivieren dieser Funktion setzt eine sichere Verbindung voraus, um Bilder usw. herunterzuladen | – |
| cardAdvanced | swHttpRedirect | SwitchCompat | Verbindungsumleitung zulassen | – |
| cardAdvanced | swBouncyCastle | SwitchCompat | Sicheren Socket-Anbieter (JSSE) von »Bouncy Castle« verwenden | – |
| cardAdvanced | tvBouncyCastle | TextView | Enabling this can lead to connection problems | – |
| cardAdvanced | swFipsMode | SwitchCompat | Apply TLS restrictions | – |
| cardAdvanced | swPQOnly | SwitchCompat | Post-Quantum Encryption only | – |
| cardAdvanced | ibBouncyCastle | ImageButton | Info | – |
| cardAdvanced | btnLocalNetwork | Button | LAN-Berechtigungen | – |
| cardAdvanced | btnManage | Button | Konnektivität verwalten | – |
| cardAdvanced | tvNetworkMetered | TextView | Verbindung ist ungetaktet | – |
| cardAdvanced | tvNetworkRoaming | TextView | Roaming | – |
| cardDebug | tvCaptionDebug | TextView | Debug | nosuggest |
| cardDebug | btnCiphers | Button | Ciphers | nosuggest |
| cardDebug | tvHost | TextView | Hostname | nosuggest |
| cardDebug | etHost | EditTextPlain | – | nosuggest |
| cardDebug | tvEncryption | TextView | Verschlüsselung | nosuggest |
| cardDebug | rgEncryption | RadioGroup | – | nosuggest |
| cardDebug | radio_ssl | RadioButton | SSL/TLS | nosuggest |
| cardDebug | radio_starttls | RadioButton | STARTTLS | nosuggest |
| cardDebug | radio_none | RadioButton | Keine (unsicher) | nosuggest |
| cardDebug | tvPort | TextView | Portnummer | nosuggest |
| cardDebug | etPort | EditTextPlain | – | nosuggest |
| cardDebug | cbInsecure | CheckBox | Unsichere Verbindungen zulassen | nosuggest |
| cardDebug | cbDane | CheckBox | DANE erzwingen | nosuggest |
| cardDebug | btnCheck | Button | Prüfen | nosuggest |

### 4. Darstellung

Ziel **Posteingang & Bedienung** · Intent-Tab `display` · [Layout](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/layout/fragment_options_display.xml) · [Verhalten](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentOptionsDisplay.java)

Direkte Einstellungsschlüssel · `account_color`, `account_color_size`, `actionbar`, `actionbar_color`, `actionbar_swap`, `addresses`, `align_header`, `attachments_alt`, `audio_preview`, `authentication`, `authentication_indicator`, `avatars`, `background_color`, `barcode_preview`, `beige`, `bimi`, `bimi_vmc`, `brightness`, `bundled_fonts`, `button_extra`, `cards`, `circular`, `close_pane`, `collapse_quotes`, `column_width`, `compact`, `contrast`, `date`, `date_bold`, `date_fixed`, `date_time`, `date_week`, `ddg_icons`, `debug`, `display_font`, `distinguish_contacts`, `dividers`, `edge_to_edge`, `editor_zoom`, `email_format`, `favicons`, `favicons_dmarc`, `favicons_manifest`, `favicons_partial`, `flags`, `flags_background`, `font_size_sender`, `font_size_subject`, `generated_icons`, `gravatars`, `group_category`, `hide_attachments`, `hide_toolbar`, `highlight_color`, `highlight_subject`, `highlight_unread`, `hyphenation`, `identicons`, `image_placeholders`, `indentation`, `inline_images`, `keywords_header`, `labels_header`, `landscape`, `landscape_min_size`, `libravatars`, `line_spacing`, `list_count`, `message_zoom`, `monospaced_pre`, `narrow_fonts`, `nav_categories`, `nav_count`, `nav_count_pinned`, `nav_last_sync`, `nav_options`, `nav_unseen_drafts`, `only_contact`, `overview_mode`, `parse_classes`, `pdf_preview`, `portrait2`, `portrait2c`, `portrait_min_size`, `prefer_contact`, `preview`, `preview_italic`, `preview_lines`, `reverse_addresses`, `reverse_always`, `saturation`, `seekbar`, `sender_ellipsize`, `shadow_border`, `shadow_highlight`, `shadow_unread`, `show_recipients`, `show_unexposed`, `spacing`, `startup`, `subject_ellipsize`, `subject_italic`, `subject_top`, `tabular_card_bg`, `tabular_unread_bg`, `text_align`, `text_color`, `text_font`, `text_separators`, `text_size`, `text_titles`, `theme`, `threading`, `threading_unread`, `threshold`, `thumbnails`, `unzip`, `video_preview`

| Gruppe | XML-ID | Element | Beschriftung | Markierung |
| --- | --- | --- | --- | --- |
| – | tvDefault | TextView | Alle Optionen haben häufig verwendete Standardwerte, die für die Verwendung der App nicht geändert werden müssen | – |
| – | ibHelp | ImageButton | – | – |
| cardGeneral | tvCaptionGeneral | TextView | Allgemein | – |
| cardGeneral | tvLayoutHint | TextView | Das Wechseln zu einer kompakteren Darstellung und Ändern der Nachrichtentextgröße kann im oberen Aktionsleistenmenü in der Nachrichtenansicht vorgenommen werden. | – |
| cardGeneral | btnTheme | Button | Design auswählen | – |
| cardGeneral | tvStartup | TextView | Auf Startbildschirm anzeigen: | – |
| cardGeneral | spStartup | SpinnerEx | – | – |
| cardGeneral | tvStartupHint | TextView | Einen beliebigen Ordner in der Ordnerliste lange gedrückt halten, um ihn der Liste der Sammelordner hinzuzufügen oder ihn daraus zu entfernen | – |
| cardGeneral | swDate | SwitchCompat | Nach Datum gruppieren | – |
| cardGeneral | tvDateHint | TextView | Nachrichten werden nur nach Datum gruppiert, wenn sie nach Zeit sortiert sind | – |
| cardGeneral | swDateWeek | SwitchCompat | Nach Woche statt nach Tag gruppieren | – |
| cardGeneral | swDateFixed | SwitchCompat | Feste Datumskopfzeile oben anzeigen | – |
| cardGeneral | swDateBold | SwitchCompat | Datum fett anzeigen | – |
| cardGeneral | swDateTime | SwitchCompat | Immer ein Datum und eine Uhrzeit anzeigen | – |
| cardGeneral | swCategory | SwitchCompat | Nach Kontokategorie gruppieren | – |
| cardGeneral | tvCategoryHint | TextView | Die Kontokategorie kann in den erweiterten Kontooptionen über die Grundeinstellungen konfiguriert werden | – |
| cardGeneral | swCards | SwitchCompat | Kartenstil statt Tabellenstil verwenden | – |
| cardGeneral | swBeige | SwitchCompat | Beim Kartenstil einen beigefarbenen Hintergrund verwenden (nur bei hellen Farbschemen) | – |
| cardGeneral | swTabularCardBackground | SwitchCompat | Beim Tabellenstil die Kartenfarbe als Hintergrundfarbe verwenden | – |
| cardGeneral | swShadow | SwitchCompat | Beim Kartenstil einen Schatten für ungelesene Nachrichten verwenden | – |
| cardGeneral | swShadowBorder | SwitchCompat | Rahmen anzeigen | – |
| cardGeneral | swShadowHighlight | SwitchCompat | Hervorhebungsfarbe statt Akzentfarbe verwenden | – |
| cardGeneral | swTabularDividers | SwitchCompat | Beim Tabellenstil Trennlinien verwenden | – |
| cardGeneral | swTabularUnreadBg | SwitchCompat | Beim Tabellenstil eine graue Hintergrundfarbe für ungelesene Nachrichten verwenden | – |
| cardGeneral | tvPortrait | TextView | Hochformat | – |
| cardGeneral | swPortrait2 | SwitchCompat | Zwei Zeilen verwenden | – |
| cardGeneral | tvPortrait2Hint | TextView | Dadurch wird der Bildschirm aufgeteilt | – |
| cardGeneral | swPortrait2c | SwitchCompat | Zwei Spalten verwenden | – |
| cardGeneral | tvPortrait2cHint | TextView | Dadurch wird der Bildschirm aufgeteilt | – |
| cardGeneral | tvPortraitMinSize | TextView | Minimale Bildschirmgröße zum Aufteilen des Bildschirms | – |
| cardGeneral | spPortraitMinSize | SpinnerEx | – | – |
| cardGeneral | tvPortraitSplitMinHint | TextView | Dies ist eine Voraussetzung für faltbare Geräte | – |
| cardGeneral | tvLandscape | TextView | Querformat | – |
| cardGeneral | swLandscape | SwitchCompat | Zwei Spalten verwenden | – |
| cardGeneral | tvLandscapeHint | TextView | Dadurch wird der Bildschirm aufgeteilt | – |
| cardGeneral | tvLandscapeMinSize | TextView | Minimale Bildschirmgröße zum Aufteilen des Bildschirms | – |
| cardGeneral | spLandscapeMinSize | SpinnerEx | – | – |
| cardGeneral | tvLandscapeSplitMinHint | TextView | Dies ist eine Voraussetzung für faltbare Geräte | – |
| cardGeneral | swClosePane | SwitchCompat | Zeile oder Spalte beim Schließen einer Unterhaltung zusammenklappen | – |
| cardGeneral | tvColumnWidth | TextView | Spaltenbreite/Zeilenhöhe der Nachricht: %1$s %% | – |
| cardGeneral | sbColumnWidth | SeekBar | – | – |
| cardNavigation | tvCaptionNavigation | TextView | Navigation | – |
| cardNavigation | swHideToolbar | SwitchCompat | Obere Symbolleiste beim Scrollen von Nachrichten ausblenden | – |
| cardNavigation | swEdgeToEdge | SwitchCompat | App-Hintergrundfarbe für die Android-Navigationsleiste verwenden | – |
| cardNavigation | swNavOptions | SwitchCompat | Optionen im Navigationsmenü anzeigen | – |
| cardNavigation | swNavCategories | SwitchCompat | Kontokategorien im Navigationsmenü anzeigen | – |
| cardNavigation | swNavLastSync | SwitchCompat | Letzte Synchronisationszeit im Navigationsmenü anzeigen | – |
| cardNavigation | swNavMessageCount | SwitchCompat | Anzahl der lokal gespeicherten Nachrichten im Navigationsmenü anzeigen | – |
| cardNavigation | swNavUnseenDrafts | SwitchCompat | Anzahl ungelesener Entwürfe im Navigationsmenü anzeigen | – |
| cardNavigation | swNavPinnedCount | SwitchCompat | Anzahl ungelesener Nachrichten im angehefteten Navigationsmenü anzeigen | – |
| cardNavigation | swShowUnexposed | SwitchCompat | Stern für Konten/Ordner mit neu empfangenen ungelesenen Nachrichten anzeigen | – |
| cardConversation | tvCaptionConversation | TextView | Unterhaltung | – |
| cardConversation | swThreading | SwitchCompat | Themenbaum | – |
| cardConversation | tvThreadingHint | TextView | Zusammengehörige Nachrichten gruppieren | – |
| cardConversation | swThreadingUnread | SwitchCompat | Anzahl ungelesener Nachrichten in Unterhaltungen anzeigen | – |
| cardConversation | swIndentation | SwitchCompat | Empfangene/gesendete Nachrichten im Themenbaum links/rechts einrücken | – |
| cardConversation | tvIndentationHint | TextView | Nur im Kartenstil | – |
| cardConversation | tvSpacing | TextView | Abstand zwischen Nachrichten und Unterhaltungen | – |
| cardConversation | spSpacing | SpinnerEx | – | – |
| cardConversation | swSeekbar | SwitchCompat | Relative Unterhaltungsposition mit einem Punkt kennzeichnen | – |
| cardConversation | swActionbar | SwitchCompat | Aktionsleiste in Unterhaltung anzeigen | – |
| cardConversation | swActionbarSwap | SwitchCompat | Schaltflächen »Papierkorb« und »Archiv« tauschen | – |
| cardConversation | swActionbarColor | SwitchCompat | Farbe des Kontos als Hintergrundfarbe der Aktionsleiste verwenden | – |
| cardMessage | tvCaptionHeader | TextView | Nachrichtenkopfzeilen | – |
| cardMessage | swHighlightUnread | SwitchCompat | Ungelesene Nachrichten hervorheben | – |
| cardMessage | btnHighlightColor | ViewButtonColor | Hervorhebungsfarbe | – |
| cardMessage | tvAccountColor | TextView | Farbstreifen oder Farbpunkt anzeigen | – |
| cardMessage | spAccountColor | SpinnerEx | – | – |
| cardMessage | tvAccountColorSize | TextView | Breite der Farbstreifen | – |
| cardMessage | spAccountColorSize | SpinnerEx | – | – |
| cardMessage | swAvatars | SwitchCompat | Kontaktfotos anzeigen | – |
| cardMessage | swBimi | SwitchCompat | Brand Indicators for Message Identification (BIMI) anzeigen | nosuggest |
| cardMessage | swBimiVmc | SwitchCompat | Gültiges VMC-Zertifikat voraussetzen | nosuggest |
| cardMessage | tvBimiHint | TextView | Es könnte ein Datenschutzrisiko geben | nosuggest |
| cardMessage | tvBimiUnverified | TextView | Ungeprüfter Absender | nosuggest |
| cardMessage | tvBimiVerified | TextView | Überprüfter Absender | nosuggest |
| cardMessage | ibBimi | ImageButton | Info | nosuggest |
| cardMessage | swGravatars | SwitchCompat | Gravatare anzeigen | nosuggest |
| cardMessage | tvGravatarsHint | TextView | Es könnte ein Datenschutzrisiko geben | nosuggest |
| cardMessage | tvGravatarPrivacy | TextView | Datenschutzerklärung | nosuggest |
| cardMessage | swLibravatars | SwitchCompat | Libravatare anzeigen | nosuggest |
| cardMessage | tvLibravatarsHint | TextView | Es könnte ein Datenschutzrisiko geben | nosuggest |
| cardMessage | tvLibravatarPrivacy | TextView | Datenschutzerklärung | nosuggest |
| cardMessage | swDdg | SwitchCompat | DuckDuckGo-Symbole anzeigen | nosuggest |
| cardMessage | tvDdgHint | TextView | Es könnte ein Datenschutzrisiko geben | nosuggest |
| cardMessage | tvDdgPrivacy | TextView | Datenschutzerklärung | nosuggest |
| cardMessage | swFavicons | SwitchCompat | Favicons anzeigen | – |
| cardMessage | tvFaviconsHint | TextView | Es könnte ein Datenschutzrisiko geben | – |
| cardMessage | swFaviconsPartial | SwitchCompat | Nur die ersten %1$s der Webseite scannen | – |
| cardMessage | swFaviconsManifest | SwitchCompat | Web-App-Manifeste scannen | – |
| cardMessage | ibFavicons | ImageButton | Info | – |
| cardMessage | swFaviconsDmarc | SwitchCompat | DMARC-Überprüfung für externe Bilder voraussetzen | – |
| cardMessage | swGeneratedIcons | SwitchCompat | Generierte Symbole anzeigen (Anfangsbuchstaben) | – |
| cardMessage | swIdenticons | SwitchCompat | Identicons anzeigen | – |
| cardMessage | swCircular | SwitchCompat | Runde Symbole anzeigen | – |
| cardMessage | tvSaturation | TextView | Sättigung: %1$s %% | – |
| cardMessage | sbSaturation | SeekBar | – | – |
| cardMessage | tvBrightness | TextView | Helligkeit: %1$s %% | – |
| cardMessage | sbBrightness | SeekBar | – | – |
| cardMessage | tvThreshold | TextView | Schwellenwert Schriftfarbe: %1$s %% | – |
| cardMessage | sbThreshold | SeekBar | – | – |
| cardMessage | tvNameEmail | TextView | Namen und E-Mail-Adressen anzeigen | – |
| cardMessage | spNameEmail | SpinnerEx | – | – |
| cardMessage | tvNameEmailHint | TextView | Namen werden nur angezeigt, wenn sie verfügbar sind | – |
| cardMessage | swPreferContact | SwitchCompat | Einen Kontaktnamen gegenüber einem gesendeten Namen bevorzugen | – |
| cardMessage | swOnlyContact | SwitchCompat | Nur Kontaktnamen anzeigen | – |
| cardMessage | swDistinguishContacts | SwitchCompat | Den Sender unterstrichen darstellen, wenn er ein bekannter lokaler An-Kontakt ist | – |
| cardMessage | swShowRecipients | SwitchCompat | Empfänger im Nachrichtenkopf anzeigen | – |
| cardMessage | swReverseAddresses | SwitchCompat | Empfänger für gesendete Nachrichten anzeigen | – |
| cardMessage | swReverseAlways | SwitchCompat | In allen Ordnern | – |
| cardMessage | tvFontSizeSender | TextView | Schriftgröße für den Absender | – |
| cardMessage | spFontSizeSender | SpinnerEx | – | – |
| cardMessage | tvSenderEllipsize | TextView | Falls erforderlich, Absendernamen kürzen | – |
| cardMessage | spSenderEllipsize | SpinnerEx | – | – |
| cardMessage | swSubjectTop | SwitchCompat | Betreff oberhalb des Absenders anzeigen | – |
| cardMessage | swSubjectItalic | SwitchCompat | Betreff kursiv anzeigen | – |
| cardMessage | swHighlightSubject | SwitchCompat | Betreff hervorheben | – |
| cardMessage | tvHighlightSubjectHint | TextView | Die Akzentfarbe des Designs wird zur Hervorhebung verwendet | – |
| cardMessage | tvFontSizeSubject | TextView | Schriftgröße für den Betreff | – |
| cardMessage | spFontSizeSubject | SpinnerEx | – | – |
| cardMessage | tvSubjectEllipsize | TextView | Falls erforderlich, Betreff kürzen | – |
| cardMessage | spSubjectEllipsize | SpinnerEx | – | – |
| cardMessage | swKeywords | SwitchCompat | Schlagwörter im Nachrichtenkopf anzeigen | – |
| cardMessage | swLabels | SwitchCompat | Gmail-Labels im Nachrichtenkopf anzeigen | – |
| cardMessage | swFlags | SwitchCompat | Sterne anzeigen | – |
| cardMessage | swFlagsBackground | SwitchCompat | Farbigen Hintergrund statt farbiger Sterne anzeigen | – |
| cardMessage | swPreview | SwitchCompat | Nachrichtenvorschau anzeigen | – |
| cardMessage | tvPreviewHint | TextView | Nur verfügbar, wenn der Nachrichtentext heruntergeladen wurde | – |
| cardMessage | swPreviewItalic | SwitchCompat | Nachrichtenvorschau kursiv anzeigen | – |
| cardMessage | tvPreviewLines | TextView | Anzahl der Vorschauzeilen | – |
| cardMessage | spPreviewLines | SpinnerEx | – | – |
| cardMessage | tvPreviewLinesHint | TextView | Maximal %s Zeichen | – |
| cardMessage | tvPreviewIssue | TextView | Der Bildlauf kann aufgrund eines Fehlers in einigen Android-Versionen langsam sein, wenn die Anzahl der Zeilen mehr als eine ist | – |
| cardMessage | swAlignHeader | SwitchCompat | Schlagwörter, Vorschautext und Notizen vertikal ausrichten | – |
| cardBody | tvCaptionBody | TextView | Nachrichtentext | – |
| cardBody | swAddresses | SwitchCompat | Adressdetails standardmäßig ausklappen | – |
| cardBody | swHideAttachments | SwitchCompat | Anhänge standardmäßig einklappen | – |
| cardBody | tvMessageZoom | TextView | Standardgröße des Nachrichtentextes: %1$s %% | – |
| cardBody | sbMessageZoom | SeekBar | – | – |
| cardBody | swEditorZoom | SwitchCompat | Größe des Nachrichtentextes auch im Verfassenfenster anpassen | – |
| cardBody | swOverviewMode | SwitchCompat | Originalnachrichten an Bildschirmgröße anpassen | – |
| cardBody | tvOverViewModeHint | TextView | Das kann zu einer sehr kleinen Schrift führen | – |
| cardBody | tvLineSpacing | TextView | Zeilenabstand: %1$s %% | – |
| cardBody | sbLineSpacing | SeekBar | – | – |
| cardBody | swContrast | SwitchCompat | Hohen Kontrast für den Nachrichtentext verwenden | – |
| cardBody | tvContrastHint | TextView | Das gilt nur für umformatierte Nachrichten | – |
| cardBody | swHyphenation | SwitchCompat | Automatische Worttrennung verwenden | – |
| cardBody | tvHyphenationHint | TextView | Das gilt nur für umformatierte Nachrichten | – |
| cardBody | tvDisplayFont | TextView | Standardschriftart | – |
| cardBody | spDisplayFont | SpinnerEx | – | – |
| cardBody | swMonospacedPre | SwitchCompat | Festbreitenschriftart für vorformatierten Text verwenden | – |
| cardBody | tvMonospacedPreHint | TextView | Nachrichten im einfachen Text werden als vorformatiert betrachtet | – |
| cardBody | swTextSeparators | SwitchCompat | Trennlinien verwenden | – |
| cardBody | tvTextSeparatorsHint | TextView | Das gilt nur für umformatierte Nachrichten | – |
| cardBody | swCollapseQuotes | SwitchCompat | Zitierten Text ausblenden | – |
| cardBody | tvCollapseQuotesHint | TextView | Das gilt nur für umformatierte Nachrichten | – |
| cardBody | swImagesPlaceholders | SwitchCompat | Platzhalter für Bilder anzeigen | – |
| cardBody | tvImagesPlaceholdersHint | TextView | Das gilt nur für umformatierte Nachrichten | – |
| cardBody | swImagesInline | SwitchCompat | Eingebettete Bilder automatisch anzeigen | – |
| cardBody | tvImagesInlineHint | TextView | Eingebettete Bilder sind in der Nachricht enthaltene Bilder | – |
| cardBody | swButtonExtra | SwitchCompat | Zusätzliche Schaltflächen am unteren Rand einer Nachricht anzeigen | – |
| cardBody | swUnzip | SwitchCompat | Inhalt von komprimierten Anhängen anzeigen | – |
| cardBody | tvUnzipHint | TextView | Der Inhalt von komprimierten Dateien (%1$s) mit mehr als %2$s Dateien oder mit Dateien größer als %3$s wird nicht angezeigt | – |
| cardBody | swAttachmentsAlt | SwitchCompat | Anhänge nach (statt vor) dem Nachrichtentext anzeigen | – |
| cardBody | swThumbnails | SwitchCompat | Vorschaubilder nach dem Nachrichtentext anzeigen | – |
| cardBody | swPdfPreview | SwitchCompat | PDF-Vorschaubilder anzeigen | – |
| cardBody | swVideoPreview | SwitchCompat | Video-Vorschaubilder anzeigen | – |
| cardBody | swAudioPreview | SwitchCompat | Mini-Audio-Player anzeigen | – |
| cardBody | swBarcodePreview | SwitchCompat | Barcode-Inhalt anzeigen | – |
| cardAdvanced | tvAdvanced | TextView | Erweitert | – |
| cardAdvanced | swListCount | SwitchCompat | Anzahl der Nachrichten oder Unterhaltungen in der oberen Aktionsleiste anzeigen | – |
| cardAdvanced | swBundledFonts | SwitchCompat | Vorinstallierte Schriftarten verwenden | – |
| cardAdvanced | swNarrowFonts | SwitchCompat | Schmale Schriftarten verwenden | – |
| cardAdvanced | swParseClasses | SwitchCompat | Stylesheets analysieren | – |
| cardAdvanced | tvParseClassesHint | TextView | Dies wird die Nachrichten genauer anzeigen, aber möglicherweise mit einer Verzögerung | – |
| cardAdvanced | swBackgroundColor | SwitchCompat | Hintergrundfarben verwenden | – |
| cardAdvanced | swTextColor | SwitchCompat | Textfarben verwenden | – |
| cardAdvanced | swTextSize | SwitchCompat | Textgrößen verwenden | – |
| cardAdvanced | swTextFont | SwitchCompat | Schriftarten verwenden | – |
| cardAdvanced | swTextAlign | SwitchCompat | Textausrichtung verwenden | – |
| cardAdvanced | swTextTitles | SwitchCompat | {HTML titles} anzeigen | – |
| cardAdvanced | swAuthentication | SwitchCompat | Authentifizierungswarnungen anzeigen | – |
| cardAdvanced | tvAuthenticationHint | TextView | Die zugrunde liegenden Prüfungen können in den Empfangseinstellungen konfiguriert werden | – |
| cardAdvanced | swAuthenticationIndicator | SwitchCompat | Statusmeldung der Authentifizierung anzeigen | – |
| cardAdvanced | tvAuthNone | TextView | Keine Authentifizierung | – |
| cardAdvanced | tvAuthSome | TextView | Teilweise Authentifizierung | – |
| cardAdvanced | tvAuthAll | TextView | Vollständige Authentifizierung | – |
| cardAdvanced | tvAuthTls | TextView | +TLS | – |

### 5. Verhalten

Ziel **Posteingang & Bedienung** · Intent-Tab `behavior` · [Layout](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/layout/fragment_options_behavior.xml) · [Verhalten](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentOptionsBehavior.java)

Direkte Einstellungsschlüssel · `auto_block_sender`, `auto_hide_answer`, `auto_important`, `autoclose`, `autoclose_send`, `autoclose_unseen`, `autoexpand`, `autoread`, `autoscroll`, `autounflag`, `collapse_marked`, `collapse_multiple`, `conversation_actions`, `conversation_actions_replies`, `default_folder`, `default_snooze`, `double_back`, `doubletap`, `expand_all`, `expand_first`, `expand_one`, `flag_snoozed`, `flag_unsnoozed`, `foldernav`, `gmail_delete_all`, `important_unsnoozed`, `language_detection`, `move_thread_all`, `move_thread_sent`, `onclose`, `photo_picker`, `pull`, `pull_all`, `quick_actions`, `quick_filter`, `quick_scroll`, `reset_importance`, `reset_snooze`, `restore_on_launch`, `reversed`, `seen_delay`, `swipe_close`, `swipe_move`, `swipe_reply`, `swipe_sensitivity`, `swipe_trash_all`, `swipenav`, `sync_on_launch`, `undo_timeout`, `updown`, `volumenav`

| Gruppe | XML-ID | Element | Beschriftung | Markierung |
| --- | --- | --- | --- | --- |
| – | tvDefault | TextView | Alle Optionen haben häufig verwendete Standardwerte, die für die Verwendung der App nicht geändert werden müssen | – |
| – | ibHelp | ImageButton | – | – |
| cardGeneral | tvCaptionGeneral | TextView | Allgemein | – |
| cardGeneral | swRestoreOnLaunch | SwitchCompat | App-Status beim Start wiederherstellen | – |
| cardGeneral | tvRestoreOnLaunchHint | TextView | Wenn möglich, wird der letzte App-Status wiederhergestellt, wenn die App über das Startmenü-Symbol neu gestartet wird | – |
| cardGeneral | swSyncOnlaunch | SwitchCompat | Beim Start synchronisieren | – |
| cardGeneral | swDoubleBack | SwitchCompat | Zweifaches »Zurück« zum Beenden | – |
| cardGeneral | swConversationActions | SwitchCompat | Aktionen vorschlagen (Android 10+) | – |
| cardGeneral | swConversationActionsReplies | SwitchCompat | Antworttexte vorschlagen (Android 10+) | – |
| cardGeneral | swLanguageDetection | SwitchCompat | Sprache des Nachrichtentextes erkennen | – |
| cardGeneral | tvDelayHint | TextView | Dadurch wird die Synchronisation von Nachrichten verlangsamt | – |
| cardGeneral | tvDefaultSnooze | TextView | Standardzeit für Zurückstellen/Verzögern | – |
| cardGeneral | etDefaultSnooze | EditTextPlain | – | – |
| cardGeneral | – | TextView | Stunden | – |
| cardList | tvCaptionList | TextView | Liste | – |
| cardList | swPull | SwitchCompat | Zum Aktualisieren nach unten ziehen | – |
| cardList | swPullAll | SwitchCompat | Alle Ordner synchronisieren | – |
| cardList | tvPullAllHint | TextView | Beim Herunterziehen der Ordner- oder Kontenliste | – |
| cardList | swAutoScroll | SwitchCompat | Beim Empfang neuer Nachrichten nach oben scrollen | – |
| cardList | swQuickFilter | SwitchCompat | Unaufdringliche Schnellfiltersymbole anzeigen | – |
| cardList | swQuickScroll | SwitchCompat | Unaufdringliche Symbole für schnellen Bildlauf nach oben oder unten anzeigen | – |
| cardList | swQuickActions | SwitchCompat | Schnellaktionen anzeigen, sobald Nachrichten ausgewählt sind | – |
| cardList | btnSwipes | Button | Wischgesten festlegen | – |
| cardList | tvSwipeSensitivity | TextView | Empfindlichkeit für das Links-/Rechts-Wischen | – |
| cardList | sbSwipeSensitivity | SeekBar | – | – |
| cardList | swFolderNav | SwitchCompat | Von einer Nachrichtenliste immer zur Ordnerliste zurückkehren | – |
| cardList | tvFolderNav | TextView | Dadurch kehren Sie von einer Nachrichtenliste immer zur Ordnerliste des zugehörigen Kontos zurück | – |
| cardConversation | tvCaptionConversation | TextView | Unterhaltung | – |
| cardConversation | swDoubleTap | SwitchCompat | Nachricht durch Doppeltippen als gelesen/ungelesen markieren | – |
| cardConversation | swSwipeNav | SwitchCompat | Nach links/rechts wischen, um nächste/vorige Unterhaltung anzuzeigen | – |
| cardConversation | swVolumeNav | SwitchCompat | Lautstärke hoch/runter, um zur nächsten/vorherigen Unterhaltung zu wechseln | – |
| cardConversation | swUpDown | SwitchCompat | Pfeile nach oben/unten verwenden, um zur nächsten/vorherigen Unterhaltung zu wechseln | – |
| cardConversation | swReversed | SwitchCompat | Navigationsrichtung umkehren | – |
| cardConversation | swSwipeClose | SwitchCompat | Zum Schließen der Unterhaltung nach unten wischen | – |
| cardConversation | swSwipeMove | SwitchCompat | Zum Verschieben der Unterhaltung nach oben wischen | – |
| cardConversation | swAutoExpand | SwitchCompat | Nachrichten automatisch ausklappen | – |
| cardConversation | tvAutoExpandHint | TextView | Nachricht automatisch öffnen, wenn nur eine gelesene/ungelesene Nachricht in einer Unterhaltung enthalten ist | – |
| cardConversation | swExpandFirst | SwitchCompat | Automatisch die erste Nachricht ausklappen, wenn die Unterhaltung gelesen wird | – |
| cardConversation | swExpandAll | SwitchCompat | Alle gelesenen Nachrichten automatisch ausklappen | – |
| cardConversation | tvExpandAllHint | TextView | Die Schaltfläche »Antworten« wird nicht angezeigt, wenn mehrere Nachrichten ausgeklappt sind, da unklar ist, für welche Nachricht die Schaltfläche gelten soll. | – |
| cardConversation | swExpandOne | SwitchCompat | Jeweils nur eine Nachricht ausklappen | – |
| cardConversation | swCollapseMultiple | SwitchCompat | Nachrichten in einer Unterhaltung mit mehreren Nachrichten bei »Zurück« zusammenklappen | – |
| cardConversation | tvSeenDelay | TextView | Verzögerung der automatischen Markierung von Nachrichten als gelesen | – |
| cardConversation | spSeenDelay | SpinnerEx | – | – |
| cardConversation | tvAutoSeenHint | TextView | Das automatische »Als gelesen kennzeichnen« von Nachrichten beim Ausklappen kann in den erweiterten Kontoeinstellungen des jeweiligen Kontos deaktiviert werden | – |
| cardConversation | swAutoClose | SwitchCompat | Unterhaltungen automatisch schließen | – |
| cardConversation | tvAutoCloseHint | TextView | Unterhaltungen automatisch schließen, wenn alle E-Mails archiviert, gesendet oder gelöscht wurden | – |
| cardConversation | tvOnClose | TextView | Beim Schließen einer Unterhaltung | – |
| cardConversation | spOnClose | SpinnerEx | – | – |
| cardConversation | swAutoCloseUnseen | SwitchCompat | Unterhaltungen schließen, wenn Nachrichten als ungelesen gekennzeichnet werden | – |
| cardConversation | swAutoCloseSend | SwitchCompat | Unterhaltungen nach dem Senden von Nachrichten automatisch schließen | – |
| cardConversation | swCollapseMarked | SwitchCompat | Manuell als gelesen oder ungelesen gekennzeichnete Nachrichten zusammenklappen | – |
| cardConversation | tvUndoTimeout | TextView | Anzeigedauer von »Rückgängig« | – |
| cardConversation | spUndoTimeout | SpinnerEx | – | – |
| cardConversation | swAutoRead | SwitchCompat | Nachrichten beim Verschieben automatisch als gelesen kennzeichnen | – |
| cardConversation | swAutoUnflag | SwitchCompat | Markierungen automatisch von Nachrichten entfernen, wenn sie verschoben werden | – |
| cardConversation | swResetImportance | SwitchCompat | Wichtigkeit beim Verschieben von Nachrichten zurücksetzen | – |
| cardAdvanced | tvAdvanced | TextView | Erweitert | – |
| cardAdvanced | swPhotoPicker | SwitchCompat | Android-Fotoauswahl verwenden | nosuggest |
| cardAdvanced | swFlagSnoozed | SwitchCompat | Zurückgestellte Nachrichten automatisch markieren | – |
| cardAdvanced | swFlagUnsnoozed | SwitchCompat | Markierung automatisch entfernen, wenn die Nachricht nicht länger zurückgestellt wird | – |
| cardAdvanced | swImportantUnsnoozed | SwitchCompat | Nachrichten automatisch als wichtig kennzeichnen, wenn die Nachricht nicht länger zurückgestellt wird | – |
| cardAdvanced | swAutoImportant | SwitchCompat | Markierte Nachrichten automatisch wichtig machen | – |
| cardAdvanced | swResetSnooze | SwitchCompat | »Zurückstellen« für verschobene Nachrichten deaktivieren | – |
| cardAdvanced | swAutoBlockSender | SwitchCompat | Absender automatisch sperren, wenn Spam gemeldet wird | – |
| cardAdvanced | swAutoHideAnswer | SwitchCompat | Beim Bildlauf automatisch die Antworttaste ausblenden | – |
| cardAdvanced | swSwipeReply | SwitchCompat | Ausgeklappte Nachricht nach rechts wischen, um zu antworten | – |
| cardAdvanced | swMoveThreadAll | SwitchCompat | Beim Verschieben einer Unterhaltung alle zu dieser Unterhaltung gehörenden Nachrichten verschieben | – |
| cardAdvanced | swMoveThreadSent | SwitchCompat | Beim Verschieben einer Unterhaltung auch die zu dieser Unterhaltung gehörenden gesendeten Nachrichten verschieben | – |
| cardAdvanced | swSwipeTrashAll | SwitchCompat | Beim Wischen einer Unterhaltung in den Papierkorb alle zu dieser Unterhaltung gehörenden Nachrichten löschen | – |
| cardAdvanced | swGmailDeleteAll | SwitchCompat | Beim endgültigen Löschen einer Gmail-Nachricht auch alle dazugehörigen Gmail-Labels löschen | – |
| cardAdvanced | btnDefaultFolder | Button | Standardordner auswählen | – |
| cardAdvanced | tvDefaultFolderHint | TextView | Android kann um Erlaubnis zum Zugriff auf den ausgewählten Ordner bitten, auch wenn die App sie nicht braucht. Sie können den Auswahldialog abbrechen, um den Standardordner (normalerweise den Download-Ordner) wiederherzustellen. | – |

### 6. Datenschutz

Ziel **Datenschutz & Sicherheit** · Intent-Tab `privacy` · [Layout](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/layout/fragment_options_privacy.xml) · [Verhalten](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentOptionsPrivacy.java)

Direkte Einstellungsschlüssel · `adguard`, `adguard_auto_update`, `adguard_last`, `ask_html`, `ask_images`, `autolock`, `autolock_nav`, `biometrics`, `biometrics_timeout`, `check_links_dbl`, `client_id`, `confirm_files`, `confirm_html`, `confirm_images`, `confirm_links`, `disable_tracking`, `disconnect_auto_update`, `disconnect_images`, `disconnect_last`, `disconnect_links`, `display_hidden`, `generic_ua`, `hide_timezone`, `html_always_images`, `incognito_keyboard`, `load_emoji`, `pin`, `safe_browsing`, `sanitize_links`, `secure`, `wipe_mnemonic`

| Gruppe | XML-ID | Element | Beschriftung | Markierung |
| --- | --- | --- | --- | --- |
| – | tvDefault | TextView | Alle Optionen haben häufig verwendete Standardwerte, die für die Verwendung der App nicht geändert werden müssen | – |
| – | ibHelp | ImageButton | – | – |
| cardGeneral | tvCaptionGeneral | TextView | Allgemein | – |
| cardGeneral | swConfirmLinks | SwitchCompat | Links beim Öffnen bestätigen | – |
| cardGeneral | tvConfirmLinksHint | TextView | Das Deaktivieren dieser Option könnte Ihre Privatsphäre beeinträchtigen | – |
| cardGeneral | swSanitizeLinks | SwitchCompat | Verfolgungsparameter standardmäßig entfernen | – |
| cardGeneral | tvSanitizeLinksHint | TextView | Nur beim Bestätigen von Links | – |
| cardGeneral | swAdguard | SwitchCompat | AdGuard-Filterliste verwenden | – |
| cardGeneral | ibAdguard | ImageButton | Info | – |
| cardGeneral | btnAdguard | Button | Herunterladen | – |
| cardGeneral | swAdguardAutoUpdate | SwitchCompat | Automatisch wöchentlich herunterladen | – |
| cardGeneral | swCheckLinksDbl | SwitchCompat | Domain-Sperrlisten auf verdächtige Links prüfen | – |
| cardGeneral | swConfirmFiles | SwitchCompat | Anzeigen von Dateien bestätigen | – |
| cardGeneral | swConfirmImages | SwitchCompat | Standardmäßig keine Bilder anzeigen | – |
| cardGeneral | tvConfirmImagesHint | TextView | Das Deaktivieren dieser Option könnte Ihre Privatsphäre beeinträchtigen | – |
| cardGeneral | swAskImages | SwitchCompat | Anzeigen von Bildern bestätigen | – |
| cardGeneral | swHtmlImages | SwitchCompat | Bilder immer anzeigen, wenn Originalnachrichten angezeigt werden | – |
| cardGeneral | swConfirmHtml | SwitchCompat | Standardmäßig umformatierte Nachrichten anzeigen | – |
| cardGeneral | tvConfirmHtmlHint | TextView | Das Deaktivieren dieser Option könnte Ihre Privatsphäre beeinträchtigen | – |
| cardGeneral | swAskHtml | SwitchCompat | Anzeigen der Originalnachrichten bestätigen | – |
| cardGeneral | swDisableTracking | SwitchCompat | Versuchen, Verfolgungsbilder zu erkennen und zu deaktivieren | – |
| cardGeneral | tvBiometrics | TextView | Biometrische Authentifizierung | – |
| cardGeneral | btnBiometrics | Button | Aktivieren | – |
| cardGeneral | btnPin | Button | PIN | – |
| cardGeneral | tvPinHint | TextView | Eine PIN hat Vorrang vor der biometrischen Authentifizierung | – |
| cardGeneral | tvBiometricsTimeout | TextView | Gültigkeitsdauer der biometrischen Authentifizierung | – |
| cardGeneral | spBiometricsTimeout | SpinnerEx | – | – |
| cardGeneral | swAutoLock | SwitchCompat | Sperren bei ausgeschaltetem Bildschirm | – |
| cardGeneral | swAutoLockNav | SwitchCompat | Sperren beim Verlassen der App | – |
| cardAdvanced | tvAdvanced | TextView | Erweitert | – |
| cardAdvanced | swClientId | SwitchCompat | App-Name und -Version an E-Mail-Server senden | – |
| cardAdvanced | ibClientId | ImageButton | Info | – |
| cardAdvanced | swHideTimeZone | SwitchCompat | Nachrichten ohne Zeitzoneninformationen senden | – |
| cardAdvanced | swDisplayHidden | SwitchCompat | Verborgene Nachrichtentexte anzeigen | – |
| cardAdvanced | tvDisplayHiddenHint | TextView | Das kann zu merkwürdigem Aussehen und doppelten Texten führen | – |
| cardAdvanced | swIncognitoKeyboard | SwitchCompat | Inkognito-Tastatur verwenden (Android 8+) | – |
| cardAdvanced | ibIncognitoKeyboard | ImageButton | Info | – |
| cardAdvanced | swSecure | SwitchCompat | Im App-Verlauf verbergen und das Aufnehmen von Bildschirmfotos verhindern | – |
| cardAdvanced | tvSecureHint | TextView | Dadurch wird die App neu gestartet | – |
| cardAdvanced | swGenericUserAgent | SwitchCompat | Allgemeinen User Agent verwenden | – |
| cardAdvanced | tvUserAgentHint | TextView | Einige Server akzeptieren keine allgemeine User-Agent-Zeichenkette | – |
| cardAdvanced | swSafeBrowsing | SwitchCompat | Google Safe browsing (Android 8+) | – |
| cardAdvanced | tvSafeBrowsingHint | TextView | Der Google-Server erfährt, welche Adressen nachgeschlagen werden | – |
| cardAdvanced | ibSafeBrowsing | ImageButton | Info | – |
| cardAdvanced | swLoadEmoji | SwitchCompat | Aktualisierte Emoji von Google-Play-Diensten laden | – |
| cardAdvanced | tvLoadEmojiHint | TextView | Dadurch wird die App neu gestartet | – |
| cardAdvanced | tvDisconnectBlacklist | TextView | Disconnect\'s tracker protection lists | – |
| cardAdvanced | ibDisconnectBlacklist | ImageButton | Info | – |
| cardAdvanced | btnDisconnectBlacklist | Button | Herunterladen | – |
| cardAdvanced | swDisconnectAutoUpdate | SwitchCompat | Listen wöchentlich automatisch aktualisieren | – |
| cardAdvanced | swDisconnectLinks | SwitchCompat | Listen verwenden, um vor Verfolgungslinks zu warnen | – |
| cardAdvanced | swDisconnectImages | SwitchCompat | Listen verwenden, um Verfolgungsbilder zu erkennen | nosuggest |
| cardAdvanced | ibDisconnectCategories | ImageButton | Info | – |
| cardAdvanced | btnClearAll | Button | App-Daten löschen | – |
| cardAdvanced | tvClearAllHint | TextView | Dadurch werden alle App-Daten von Ihrem Gerät gelöscht, einschließlich konfigurierter E-Mail-Konten, Nachrichten, Einstellungen und aller gesammelten Daten. | – |
| cardAdvanced | swMnemonic | SwitchCompat | Daten aus der Ferne löschen | – |
| cardAdvanced | tvMnemonicHint | TextView | Jede E-Mail mit den folgenden Wörtern in der Betreffzeile wird automatisch und sofort die App-Daten auf diesem Gerät löschen | – |

### 7. Verschlüsselung

Ziel **Datenschutz & Sicherheit** · Intent-Tab `encryption` · [Layout](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/layout/fragment_options_encryption.xml) · [Verhalten](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentOptionsEncryption.java)

Direkte Einstellungsschlüssel · `auto_decrypt`, `auto_undecrypt`, `auto_verify`, `autocrypt`, `autocrypt_mutual`, `check_certificate`, `check_key_usage`, `debug`, `encrypt_algo_smime`, `encrypt_auto`, `encrypt_default`, `encrypt_reply`, `encrypt_subject`, `experiments`, `openpgp_provider`, `sign_algo_smime`, `sign_default`

| Gruppe | XML-ID | Element | Beschriftung | Markierung |
| --- | --- | --- | --- | --- |
| – | tvDefault | TextView | Alle Optionen haben häufig verwendete Standardwerte, die für die Verwendung der App nicht geändert werden müssen | – |
| – | ibHelp | ImageButton | – | – |
| cardGeneral | tvCaptionGeneral | TextView | Allgemein | – |
| cardGeneral | ibInfo | ImageButton | Info | – |
| cardGeneral | tvDefaultMethod | TextView | Die Standardmethode zum Verschlüsseln (PGP oder S/MIME) wird nach dem Senden einer signierten oder verschlüsselten Nachricht für jede Identität einzeln gespeichert. Die Verschlüsselungsmethode kann vor dem Senden in den Sendeoptionen ausgewählt werden (»Senden« gedrückt halten). | – |
| cardGeneral | swSign | SwitchCompat | Standardmäßig signieren | – |
| cardGeneral | swEncrypt | SwitchCompat | Standardmäßig signieren und verschlüsseln | – |
| cardGeneral | swEncryptAuto | SwitchCompat | Automatisch verschlüsseln, wenn alle Empfängerschlüssel verfügbar sind | – |
| cardGeneral | swEncryptReply | SwitchCompat | Beim Antworten auf eine verschlüsselte Nachricht automatisch verschlüsseln | – |
| cardGeneral | swAutoVerify | SwitchCompat | Signierte Nachrichten automatisch überprüfen | – |
| cardGeneral | swAutoDecrypt | SwitchCompat | Nachrichten automatisch entschlüsseln | – |
| cardGeneral | swAutoUndoDecrypt | SwitchCompat | Unterhaltung beim Schließen erneut verschlüsseln | – |
| cardGeneral | btnReset | Button | Ausgewählte Schlüssel zurücksetzen | – |
| cardGeneral | tvResetHint | TextView | Kann im Falle von neuen Zertifikaten usw. verwendet werden. | – |
| cardPgp | tvCaptionPgp | TextView | PGP | – |
| cardPgp | tvOpenPgp | TextView | OpenPGP-Anbieter | – |
| cardPgp | spOpenPgp | SpinnerEx | – | – |
| cardPgp | ibOpenKeychain | ImageButton | – | – |
| cardPgp | swAutocrypt | SwitchCompat | Autocrypt verwenden | – |
| cardPgp | swAutocryptMutual | SwitchCompat | Gegenseitiger Autocrypt-Modus | – |
| cardPgp | swEncryptSubject | SwitchCompat | Betreff verschlüsseln | – |
| cardPgp | btnImportPgp | Button | Schlüssel importieren | – |
| cardSmine | tvCaptionSmime | TextView | S/MIME | – |
| cardSmine | tvSignAlgoSmime | TextView | Signaturalgorithmus | – |
| cardSmine | spSignAlgoSmime | SpinnerEx | – | – |
| cardSmine | tvEncryptAlgoSmime | TextView | Verschlüsselungsalgorithmus | – |
| cardSmine | spEncryptAlgoSmime | SpinnerEx | – | – |
| cardSmine | tvAlgoHint | TextView | Bitte beachten Sie, dass nicht alle E-Mail-Programme alle Algorithmen unterstützen. Die Standardalgorithmen SHA256 und AES128 werden üblicherweise unterstützt. | – |
| cardSmine | swCheckCertificate | SwitchCompat | Öffentlichen Schlüssel beim Senden überprüfen | – |
| cardSmine | swCheckKeyUsage | SwitchCompat | Beim Senden die Anweisungen zum Gebrauch der Schlüssel prüfen | – |
| cardSmine | btnManageCertificates | Button | Öffentliche Schlüssel verwalten | – |
| cardSmine | btnImportKey | Button | Privaten Schlüssel importieren | – |
| cardSmine | btnManageKeys | Button | Private Schlüssel verwalten | – |
| cardSmine | tvManageKeysHint | TextView | Dies wird die Android-Sicherheitseinstellungen öffnen. Schlüssel und Zertifikate sind in der Regel unter »Sicherheit« → »Sicherheitszertifikate« zu finden. | – |
| cardSmine | btnCa | Button | Installierte CA-Zertifikate | – |
| cardDebug | tvCaptionDebug | TextView | Debug | nosuggest |
| cardDebug | tvKeySize | TextView | Max AES key size: %1$s | nosuggest |

### 8. Benachrichtigungen

Ziel **Benachrichtigungen** · Intent-Tab `notifications` · [Layout](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/layout/fragment_options_notifications.xml) · [Verhalten](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentOptionsNotifications.java)

Direkte Einstellungsschlüssel · `alert_once`, `background_service`, `badge`, `biometrics_notify`, `debug`, `light`, `notify_archive`, `notify_ascii`, `notify_background_only`, `notify_block_sender`, `notify_clear`, `notify_flag`, `notify_grouping`, `notify_hide`, `notify_junk`, `notify_known`, `notify_messaging`, `notify_move`, `notify_newest_first`, `notify_open_folder`, `notify_preview`, `notify_preview_all`, `notify_preview_only`, `notify_private`, `notify_rate_limit`, `notify_remove`, `notify_reply`, `notify_reply_direct`, `notify_screen_on`, `notify_seen`, `notify_snooze`, `notify_subject`, `notify_subtext`, `notify_summary`, `notify_suppress_in_call`, `notify_suppress_in_car`, `notify_transliterate`, `notify_trash`, `notify_tts`, `sound`, `unseen_ignored`, `wearable_preview`

| Gruppe | XML-ID | Element | Beschriftung | Markierung |
| --- | --- | --- | --- | --- |
| – | tvDefault | TextView | Alle Optionen haben häufig verwendete Standardwerte, die für die Verwendung der App nicht geändert werden müssen | – |
| – | ibHelp | ImageButton | – | – |
| cardGeneral | tvCaptionGeneral | TextView | Allgemein | – |
| cardGeneral | btnManage | Button | Benachrichtigungen verwalten | – |
| cardGeneral | ibClear | ImageButton | Löschen | – |
| cardGeneral | tvManageHint | TextView | Auf den Kanalnamen tippen, um die Kanaleigenschaften festzulegen | – |
| cardGeneral | tvSamsungHint | TextView | Um Benachrichtigungskanäle verwalten zu können, müssen Sie möglicherweise diese Android-Einstellung aktivieren: Benachrichtigung ➔ Erweiterte Einstellungen ➔ Benachrichtigungskategorien für jede App verwalten | – |
| cardGeneral | btnManageDefault | Button | Standardkanal | – |
| cardGeneral | tvManageDefaultHint | TextView | Um den Standardton festzulegen, »Bitte nicht stören« usw. konfigurieren. | – |
| cardGeneral | btnManageService | Button | Überwachungskanal | – |
| cardGeneral | tvManageServiceHint | TextView | Zum Deaktivieren der Benachrichtigung für die App-Überwachung | – |
| cardGeneral | ibWhy | ImageButton | Info | – |
| cardGeneral | tvNotifySeparate | TextView | Wie konfiguriere ich Benachrichtigungen für Konten, Ordner und Absender? | – |
| cardGeneral | swNewestFirst | SwitchCompat | Neueste Benachrichtigungen zuerst anzeigen | – |
| cardGeneral | swNotifySummary | SwitchCompat | Nur zusammenfassende Benachrichtigung anzeigen | – |
| cardGeneral | tvNotifyActions | TextView | Benachrichtigungsaktionen | – |
| cardGeneral | tvNotifyActionsHint | TextView | Es werden maximal drei Aktionen angezeigt | – |
| cardGeneral | tvNotifyActionsPro | TextView | Das ist eine Pro-Funktion | – |
| cardGeneral | cbNotifyActionTrash | CheckBox | Papierkorb | – |
| cardGeneral | cbNotifyActionJunk | CheckBox | Spam | – |
| cardGeneral | cbNotifyActionBlockSender | CheckBox | Absender sperren | – |
| cardGeneral | cbNotifyActionArchive | CheckBox | Archivieren | – |
| cardGeneral | cbNotifyActionMove | CheckBox | Verschieben | – |
| cardGeneral | tvNotifyActionMoveHint | TextView | Der Zielordner kann in den Kontoeinstellungen konfiguriert werden | – |
| cardGeneral | cbNotifyActionReply | CheckBox | Antworten | – |
| cardGeneral | cbNotifyActionReplyDirect | CheckBox | Direktantwort | – |
| cardGeneral | cbNotifyActionFlag | CheckBox | Markieren | – |
| cardGeneral | cbNotifyActionSeen | CheckBox | Gelesen | – |
| cardGeneral | cbNotifyActionHide | CheckBox | Ausblenden | – |
| cardGeneral | cbNotifyActionSnooze | CheckBox | Zurückstellen | – |
| cardGeneral | cbNotifyActionTts | CheckBox | Sprachausgabe | – |
| cardGeneral | swLight | SwitchCompat | Benachrichtigungslicht verwenden | – |
| cardGeneral | btnSound | Button | Benachrichtigungston festlegen | – |
| cardGeneral | swNotifyScreenOn | SwitchCompat | Kurzes Einschalten des Bildschirms für Benachrichtigungen über neue Nachrichten | – |
| cardGeneral | tvNotifyScreenOnHint | TextView | Ob das funktioniert, hängt von der Android-Version und -Variante ab | – |
| cardAdvanced | tvCaptionAdvanced | TextView | Erweitert | – |
| cardAdvanced | swBadge | SwitchCompat | Startsymbol mit der Anzahl der neuen Nachrichten anzeigen | – |
| cardAdvanced | tvBadgeHint | TextView | Nur verfügbar auf unterstützten Launchern | – |
| cardAdvanced | ibBadge | ImageButton | Info | – |
| cardAdvanced | swUnseenIgnored | SwitchCompat | Anzahl der neuen Nachrichten mit der Anzahl der Benachrichtigungen übereinstimmen lassen | – |
| cardAdvanced | swNotifyGrouping | SwitchCompat | Benachrichtigungen gruppieren | – |
| cardAdvanced | swNotifyPrivate | SwitchCompat | Benachrichtigungen privat halten, wenn das Gerät gesperrt ist | – |
| cardAdvanced | tvNotifySensitiveHint | TextView | Erfordert das Deaktivieren vertraulicher Benachrichtigungen in den Android-Einstellungen | – |
| cardAdvanced | swNotifyBackgroundOnly | SwitchCompat | Benachrichtigungen nur anzeigen, wenn FairEmail im Hintergrund ausgeführt wird | – |
| cardAdvanced | swNotifyKnownOnly | SwitchCompat | Benachrichtigungen nur für Kontakte anzeigen | – |
| cardAdvanced | tvNotifyKnownPro | TextView | Das ist eine Pro-Funktion | – |
| cardAdvanced | swNotifySuppressInCall | SwitchCompat | Benachrichtigungen bis zur Beendigung eines Telefonats zurückstellen | – |
| cardAdvanced | swNotifySuppressInCar | SwitchCompat | Benachrichtigungen zurückstellen, solange Android Auto verbunden ist | – |
| cardAdvanced | tvNotifySuppressInCarHint | TextView | Verbunden bedeutet, dass etwas projiziert wird, zum Beispiel eine Karte für die Navigation | – |
| cardAdvanced | swNotifyRemove | SwitchCompat | Benachrichtigung über neue Nachrichten durch Tippen auf die Benachrichtigung entfernen | – |
| cardAdvanced | tvNotifyRemoveHint | TextView | Eingangsbenachrichtigungen werden immer entfernt, wenn sie weggewischt oder als gelesen gekennzeichnet werden | – |
| cardAdvanced | swNotifyClear | SwitchCompat | Benachrichtigung über neue Nachrichten beim Anzeigen der Nachrichtenliste entfernen | – |
| cardAdvanced | swNotifySubtext | SwitchCompat | Konto- oder Ordnernamen als Untertitel anzeigen | – |
| cardAdvanced | swNotifySubject | SwitchCompat | Betreff in Benachrichtigungen anzeigen | – |
| cardAdvanced | swNotifyPreview | SwitchCompat | Nachrichtenvorschau in den Benachrichtigungen anzeigen | – |
| cardAdvanced | tvNotifyPreviewHint | TextView | Nur verfügbar, wenn der Nachrichtentext heruntergeladen wurde | – |
| cardAdvanced | swNotifyPreviewAll | SwitchCompat | Vorschau des gesamten Textes | – |
| cardAdvanced | tvNotifyPreviewAllHint | TextView | Für Wearables, die den kompletten Text anzeigen können (bis zu 5.000 Zeichen) | – |
| cardAdvanced | swNotifyPreviewOnly | SwitchCompat | Nur Benachrichtigungen mit Vorschautext anzeigen | – |
| cardAdvanced | tvNotifyPreviewOnlyHint | TextView | Dadurch wird das Anzeigen von Benachrichtigungen verzögert, bis der Nachrichtentext heruntergeladen wurde | – |
| cardAdvanced | swNotifyTransliterate | SwitchCompat | In das lateinische Alphabet umschreiben | – |
| cardAdvanced | swNotifyAscii | SwitchCompat | Nur ASCII-Text | – |
| cardAdvanced | ibLight | ImageButton | Info | – |
| cardAdvanced | swWearablePreview | SwitchCompat | Nur Benachrichtigungen mit einer Nachrichtenvorschau an Wearables senden | – |
| cardAdvanced | tvWearablePreviewHint | TextView | Benachrichtigungen werden erst dann an ein Wearable gesendet, wenn der Nachrichtentext heruntergeladen wurde | – |
| cardAdvanced | ibWearable | ImageButton | Info | – |
| cardAdvanced | swMessagingStyle | SwitchCompat | Androids Benachrichtigungsformat »messaging style« verwenden | – |
| cardAdvanced | tvMessagingStyle | TextView | Dies ist für die Unterstützung von Android Auto erforderlich | – |
| cardAdvanced | ibCar | ImageButton | Info | – |
| cardAdvanced | swBiometricsNotify | SwitchCompat | Benachrichtigungsinhalt beim Verwenden der biometrischen Authentifizierung anzeigen | – |
| cardAdvanced | swNotifyOpenFolder | SwitchCompat | Ordner öffnen, wenn eine neue Nachricht geöffnet wird | – |
| cardAdvanced | swBackground | SwitchCompat | Hintergrunddienst verwenden, um Nachrichten zu synchronisieren | – |
| cardAdvanced | tvBackgroundHint | TextView | Ein Hintergrunddienst kann jederzeit von Android angehalten werden, erfordert aber keine Benachrichtigung in der Statusleiste | – |
| cardAdvanced | tvRateLimit | TextView | Benachrichtigungstöne für neue Nachrichten beschränken auf: | – |
| cardAdvanced | spRateLimit | SpinnerEx | – | – |
| cardAdvanced | swAlertOnce | SwitchCompat | MIUI notification sound workaround | – |
| cardAdvanced | tvTiles | TextView | Add quick settings tiles | – |
| cardAdvanced | ibTileSync | ImageButton | Synchronisieren | – |
| cardAdvanced | ibTileUnseen | ImageButton | Neue Nachrichten | – |
| cardAdvanced | tvNoGrouping | TextView | Diese Android-Version unterstützt keine Benachrichtigungsgruppierung | – |
| cardAdvanced | tvNoChannels | TextView | Diese Android-Version unterstützt keine Benachrichtigungskanäle | – |

### 9. Integrationen

Ziel **App & Integrationen** · Intent-Tab `integrations` · [Layout](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/layout/fragment_options_integrations.xml) · [Verhalten](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentOptionsIntegrations.java)

Direkte Einstellungsschlüssel · `deepl_enabled`, `gemini_answer`, `gemini_apikey`, `gemini_enabled`, `gemini_model`, `gemini_summarize`, `gemini_temperature`, `gemini_uri`, `lt_auto`, `lt_description`, `lt_enabled`, `lt_highlight`, `lt_key`, `lt_picky`, `lt_sentence`, `lt_uri`, `lt_user`, `openai_answer`, `openai_apikey`, `openai_enabled`, `openai_max_tokens`, `openai_model`, `openai_multimodal`, `openai_summarize`, `openai_system`, `openai_temperature`, `openai_timeout`, `openai_uri`, `send_enabled`, `send_host`, `vt_apikey`, `vt_enabled`

| Gruppe | XML-ID | Element | Beschriftung | Markierung |
| --- | --- | --- | --- | --- |
| – | tvDefault | TextView | Alle Optionen haben häufig verwendete Standardwerte, die für die Verwendung der App nicht geändert werden müssen | – |
| – | ibHelp | ImageButton | – | – |
| cardIntegrations | tvIntegrationsHint | TextView | Die nachfolgenden Cloud-Dienste sind nicht Teil der App. Alle Zahlungen gehen direkt an den Cloud-Dienst und nicht an den App-Entwickler. | – |
| cardIntegrations | tvIntegrationsInert | TextView | Eine nicht konfigurierte Integration ist vollständig inaktiv. Um das Nachverfolgen und das Analysieren Ihres Verhaltens zu verhindern, werden keine Bibliotheken von Dritten verwendet. | – |
| cardLanguageTool | swLanguageTool | SwitchCompat | LanguageTool-Integration | – |
| cardLanguageTool | tvLanguageToolCosts | TextView | Dieser Cloud-Dienst kann mit Einschränkungen kostenlos verwendet werden | – |
| cardLanguageTool | tvLanguageToolHint | TextView | Es könnte ein Datenschutzrisiko geben | – |
| cardLanguageTool | tvLanguageToolPrivacy | TextView | Datenschutzerklärung | – |
| cardLanguageTool | swLanguageToolSentence | SwitchCompat | Jeden Satz prüfen | – |
| cardLanguageTool | swLanguageToolAuto | SwitchCompat | Absatz nach einer neuen Zeile prüfen | – |
| cardLanguageTool | swLanguageToolPicky | SwitchCompat | Förmliche Anrede verwenden | – |
| cardLanguageTool | swLanguageToolHighlight | SwitchCompat | Den zu prüfenden Text hervorheben | – |
| cardLanguageTool | swLanguageToolDescription | SwitchCompat | Pop-up mit Problembeschreibung anzeigen | – |
| cardLanguageTool | etLanguageTool | EditText | – | – |
| cardLanguageTool | etLanguageToolUser | EditText | Benutzername (optional) | – |
| cardLanguageTool | – | TextInputEditText | API-Schlüssel (optional) | – |
| cardLanguageTool | ibLanguageTool | ImageButton | Info | – |
| cardDeepL | swDeepL | SwitchCompat | DeepL-Integration | – |
| cardDeepL | tvDeepLCosts | TextView | Dieser Cloud-Dienst kann mit Einschränkungen kostenlos verwendet werden | – |
| cardDeepL | tvDeepLHint | TextView | Es könnte ein Datenschutzrisiko geben | – |
| cardDeepL | tvDeepLPrivacy | TextView | Datenschutzerklärung | – |
| cardDeepL | ibDeepL | ImageButton | Konfigurieren … | – |
| cardVirusTotal | swVirusTotal | SwitchCompat | VirusTotal-Integration | – |
| cardVirusTotal | tvVirusTotalCosts | TextView | Dieser Cloud-Dienst kann kostenlos verwendet werden | – |
| cardVirusTotal | tvVirusTotalHint | TextView | Es könnte ein Datenschutzrisiko geben | – |
| cardVirusTotal | tvVirusTotalPrivacy | TextView | Datenschutzerklärung | – |
| cardVirusTotal | ibVirusTotal | ImageButton | Info | – |
| cardSend | swSend | SwitchCompat | Send-Integration | – |
| cardSend | tvSendCosts | TextView | Dieser Cloud-Dienst kann kostenlos verwendet werden | – |
| cardSend | etSend | EditText | – | – |
| cardSend | ibSend | ImageButton | Info | – |
| cardOpenAi | swOpenAi | SwitchCompat | Integration von OpenAI (ChatGPT) | – |
| cardOpenAi | tvOpenAiCosts | TextView | Dieser Cloud-Dienst ist kostenpflichtig | – |
| cardOpenAi | tvOpenAiHint | TextView | Es könnte ein Datenschutzrisiko geben | – |
| cardOpenAi | tvOpenAiPrivacy | TextView | Datenschutzerklärung | – |
| cardOpenAi | etOpenAi | EditText | – | – |
| cardOpenAi | tvOpenAiTimeout | TextView | Zeitüberschreitung der Verbindung (Sekunden) | – |
| cardOpenAi | etOpenAiTimeout | EditTextPlain | – | – |
| cardOpenAi | tvOpenAiModel | TextView | Modell | – |
| cardOpenAi | etOpenAiModel | EditText | – | – |
| cardOpenAi | ibOpenAiModel | ImageButton | Suche | – |
| cardOpenAi | tvOpenAiMaxTokens | TextView | Maximale Anzahl an Token (für unbegrenzte Anzahl leer lassen) | – |
| cardOpenAi | etOpenAiMaxTokens | EditText | – | – |
| cardOpenAi | swOpenMultiModal | SwitchCompat | Multimodal | – |
| cardOpenAi | tvOpenAiTemperature | TextView | Temperatur: %1$s | – |
| cardOpenAi | sbOpenAiTemperature | SeekBar | – | – |
| cardOpenAi | tvOpenAiSummarize | TextView | Zusammenfassungs-Prompt | – |
| cardOpenAi | etOpenAiSummarize | EditText | – | – |
| cardOpenAi | tvOpenAiAnswer | TextView | Antwort-Prompt | – |
| cardOpenAi | etOpenAiAnswer | EditText | – | – |
| cardOpenAi | tvOpenAiSystem | TextView | Systemanweisungen | – |
| cardOpenAi | etOpenAiSystem | EditText | – | – |
| cardOpenAi | ibOpenAi | ImageButton | Info | – |
| cardGemini | swGemini | SwitchCompat | Gemini-Integration | – |
| cardGemini | tvGeminiCosts | TextView | Dieser Cloud-Dienst ist kostenpflichtig | – |
| cardGemini | tvGeminiHint | TextView | Es könnte ein Datenschutzrisiko geben | – |
| cardGemini | tvGeminiPrivacy | TextView | Datenschutzerklärung | – |
| cardGemini | etGemini | EditText | – | – |
| cardGemini | tvGeminiModel | TextView | Modell | – |
| cardGemini | etGeminiModel | EditText | – | – |
| cardGemini | tvGeminiTemperature | TextView | Temperatur: %1$s | – |
| cardGemini | sbGeminiTemperature | SeekBar | – | – |
| cardGemini | tvGeminiSummarize | TextView | Zusammenfassungs-Prompt | – |
| cardGemini | etGeminiSummarize | EditText | – | – |
| cardGemini | tvGeminiAnswer | TextView | Antwort-Prompt | – |
| cardGemini | etGeminiAnswer | EditText | – | – |
| cardGemini | ibGemini | ImageButton | Info | – |

### 10. Verschiedenes

Ziel **App & Integrationen** · Intent-Tab `misc` · [Layout](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/layout/fragment_options_misc.xml) · [Verhalten](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentOptionsMisc.java)

Direkte Einstellungsschlüssel · `adjacent_documents`, `adjacent_landscape`, `adjacent_links`, `adjacent_portrait`, `animate_images`, `announcements`, `app_chooser`, `app_chooser_share`, `auth_apop`, `auth_login`, `auth_ntlm`, `auth_plain`, `auth_sasl`, `auto_folder_nav`, `auto_link_rx`, `autoscroll_editor`, `beta`, `browser_zoom`, `cache_lists`, `chunk_size`, `class_min_difference`, `class_min_probability`, `classification`, `cleanup_attachments`, `crash_reports`, `debug`, `delete_confirmation`, `delete_notification`, `dup_msgids`, `easy_correct`, `email_junk`, `emergency_file`, `empty_pool`, `exact_alarms`, `experiments`, `external_storage`, `fast_fetch`, `favicon_uri`, `forget_top`, `fts`, `global_keywords`, `google_backup`, `haptic_feedback`, `haptic_feedback_swipe`, `ical_email`, `ical_tentative`, `idle_done`, `ignore_formatted_size`, `imap_compress`, `infra`, `json_ld`, `keep_alive_poll`, `language`, `last_cleanup`, `last_daily`, `leak_canary`, `log_level`, `logarithmic_backoff`, `main_log`, `main_log_memory`, `max_backoff_power`, `mdn`, `native_arc`, `native_arc_whitelist`, `native_dkim`, `oauth_tabs`, `paste_plain`, `paste_quote`, `perform_expunge`, `preamble`, `preview_hidden`, `preview_quotes`, `protocol`, `protocol_since`, `range_size`, `restart_interval`, `save_user_flags`, `server_alerts`, `share_task`, `shortcuts`, `show_changelog`, `show_filtered`, `show_recent`, `sort_answers`, `sqlite_analyze`, `sqlite_auto_vacuum`, `sqlite_cache`, `sqlite_checkpoints`, `sqlite_integrity_check`, `sqlite_sync_extra`, `start_delay`, `strict_alignment`, `svg`, `task_description`, `test1`, `test2`, `test3`, `test4`, `test5`, `test_iab`, `thread_byref`, `thread_range`, `tld_flags`, `uid_command`, `uid_expunge`, `undo_manager`, `updates`, `use_modseq`, `use_top`, `uuid`, `viewport_height`, `wal`, `watchdog`, `webp`, `weekly`, `work_manager`

| Gruppe | XML-ID | Element | Beschriftung | Markierung |
| --- | --- | --- | --- | --- |
| – | tvDefault | TextView | Alle Optionen haben häufig verwendete Standardwerte, die für die Verwendung der App nicht geändert werden müssen | – |
| – | ibHelp | ImageButton | – | – |
| cardGeneral | tvCaptionGeneral | TextView | Allgemein | – |
| cardGeneral | swPowerMenu | SwitchCompat | Aktionen zum Android-Ein/Aus-Menü hinzufügen | – |
| cardGeneral | swSendSelf | SwitchCompat | »An mich senden« zum Android-Teilen-Menü hinzufügen | – |
| cardGeneral | swExternalSearch | SwitchCompat | »FairEmail-Suche« zum Android-Textauswahlmenü hinzufügen | – |
| cardGeneral | swSortAnswers | SwitchCompat | Antwortvorlagen nach Verwendungshäufigkeit sortieren | nosuggest |
| cardGeneral | swExternalAnswer | SwitchCompat | Provide reply templates to other apps | nosuggest |
| cardGeneral | swShortcuts | SwitchCompat | Häufig verwendete Kontakte im Android-Teilen-Menü anzeigen | – |
| cardGeneral | tvShortcutsHint | TextView | Dadurch wird die App neu gestartet | – |
| cardGeneral | swICalTentative | SwitchCompat | Erhaltene Einladungen als »Unter Vorbehalt« speichern | – |
| cardGeneral | swICalEmail | SwitchCompat | E-Mail-Adressen der Teilnehmenden speichern | – |
| cardGeneral | ibICal | ImageButton | Info | – |
| cardGeneral | swFts | SwitchCompat | Suchindex erstellen | – |
| cardGeneral | tvFtsHint | TextView | Das Aktivieren dieser Funktion verbessert die Suchleistung, erhöht aber auch den Akku- und Speicherplatzverbrauch | – |
| cardGeneral | ibFts | ImageButton | Info | – |
| cardGeneral | tvFtsIndexed | TextView | %1$d / %2$d Nachrichten indiziert (%3$s) | – |
| cardGeneral | tvFtsPro | TextView | Das ist eine Pro-Funktion | – |
| cardGeneral | swClassification | SwitchCompat | Nachrichten klassifizieren | – |
| cardGeneral | tvClassificationHint | TextView | Dadurch wird die Synchronisation von Nachrichten verlangsamt | – |
| cardGeneral | ibClassification | ImageButton | Info | – |
| cardGeneral | tvClassMinProbability | TextView | Minimale Wahrscheinlichkeit für einen Klassentreffer: %1$s %% | – |
| cardGeneral | sbClassMinProbability | SeekBar | – | – |
| cardGeneral | tvClassMinDifference | TextView | Minimaler Unterschied zur nächsten Klasse: %1$s %% | – |
| cardGeneral | sbClassMinDifference | SeekBar | – | – |
| cardGeneral | swShowFiltered | SwitchCompat | Filtersymbol anzeigen, wenn Regeln angewendet wurden | – |
| cardGeneral | swHapticFeedback | SwitchCompat | Haptisches Feedback bei wichtigen Aktionen | – |
| cardGeneral | swHapticFeedbackSwipe | SwitchCompat | Haptisches Feedback beim Wischen nach links/rechts | – |
| cardGeneral | tvLanguage | TextView | Sprache | – |
| cardGeneral | spLanguage | SpinnerEx | – | – |
| cardGeneral | tvLanguageHint | TextView | Dadurch wird die App neu gestartet | – |
| cardGeneral | swUpdates | SwitchCompat | Auf GitHub nach Aktualisierungen suchen | – |
| cardGeneral | tvGithubPrivacy | TextView | Datenschutzerklärung | – |
| cardGeneral | ibChannelUpdated | ImageButton | – | – |
| cardGeneral | swWeekly | SwitchCompat | Wöchentlich statt täglich prüfen | – |
| cardGeneral | swBeta | SwitchCompat | Testversionen bei BitBucket suchen | – |
| cardGeneral | tvBitBucketPrivacy | TextView | Datenschutzerklärung | – |
| cardGeneral | swChangelog | SwitchCompat | Änderungsprotokoll nach Aktualisierungen anzeigen | – |
| cardGeneral | swAnnouncements | SwitchCompat | Auf Ankündigungen prüfen | – |
| cardGeneral | tvAnnouncementsPrivacy | TextView | Datenschutzerklärung | – |
| cardGeneral | swCrashReports | SwitchCompat | Fehlerberichte senden | nosuggest |
| cardGeneral | ibCrashReports | ImageButton | Info | nosuggest |
| cardGeneral | btnReset | Button | Fragen zurücksetzen | – |
| cardGeneral | swCleanupAttachments | SwitchCompat | Anhänge aus alten Nachrichten löschen | – |
| cardGeneral | tvCleanupAttachmentsHint | TextView | Beim manuellen Bereinigen werden Anhänge von Nachrichten entfernt, die nicht mehr synchronisiert werden | – |
| cardGeneral | btnCleanup | Button | Bereinigen | – |
| cardGeneral | tvCleanupHint | TextView | Dies löscht alle temporären Dateien | – |
| cardGeneral | tvLastCleanup | TextView | Letzte Bereinigung: %1$s | – |
| cardGeneral | tvSdcard | TextView | Ich möchte eine SD-Karte verwenden | – |
| cardGeneral | swGoogleBackup | SwitchCompat | Androids Datensicherung verwenden | – |
| cardGeneral | tvGoogleBackup | TextView | Backups are only performed if the device is protected with a lock screen | – |
| cardGeneral | tvGoogleBackupPrivacy | TextView | Datenschutzerklärung | – |
| cardAdvanced | tvCaptionAdvanced | TextView | Erweitert | – |
| cardAdvanced | swWatchdog | SwitchCompat | Regelmäßig prüfen, ob FairEmail noch aktiv ist | – |
| cardAdvanced | swExperiments | SwitchCompat | Experimentelle Funktionen ausprobieren | – |
| cardAdvanced | tvExperimentsHint | TextView | Liste der aktuellen experimentellen Funktionen | – |
| cardAdvanced | swMainLog | SwitchCompat | Hauptprotokollierung | – |
| cardAdvanced | swMainLogMem | SwitchCompat | Speichernutzung protokollieren | – |
| cardAdvanced | swProtocol | SwitchCompat | Protokollaufzeichnung | – |
| cardAdvanced | tvProtocolHint | TextView | Dadurch wird der Akku- und Speicherplatzverbrauch erheblich erhöht! | – |
| cardAdvanced | swLogInfo | SwitchCompat | Fehlerprotokollierung | – |
| cardAdvanced | swDebug | SwitchCompat | Fehlersuchmodus | – |
| cardAdvanced | tvDebugHint | TextView | Dadurch werden an verschiedenen Stellen unschöne Informationen zur Fehlerdiagnose angezeigt | – |
| cardAdvanced | swCanary | SwitchCompat | Leak canary | – |
| cardAdvanced | swTest1 | SwitchCompat | Test #1 | nosuggest |
| cardAdvanced | swTest2 | SwitchCompat | Test #2 | nosuggest |
| cardAdvanced | swTest3 | SwitchCompat | Test #3 | nosuggest |
| cardAdvanced | swTest4 | SwitchCompat | Test #4 | nosuggest |
| cardAdvanced | swTest5 | SwitchCompat | Test #5 | nosuggest |
| cardDebug | tvCaptionDebug | TextView | Debug | nosuggest |
| cardDebug | btnRepair | Button | Repair | nosuggest |
| cardDebug | btnDaily | Button | Daily | nosuggest |
| cardDebug | swAutostart | SwitchCompat | Autostart app | nosuggest |
| cardDebug | swEmergency | SwitchCompat | Write emergency file | nosuggest |
| cardDebug | swWorkManager | SwitchCompat | Initialize work manager | nosuggest |
| cardDebug | swTaskDescription | SwitchCompat | Set task description | nosuggest |
| cardDebug | swExternalStorage | SwitchCompat | Use external storage | nosuggest |
| cardDebug | swIntegrity | SwitchCompat | sqlite integrity check | nosuggest |
| cardDebug | swWal | SwitchCompat | sqlite WAL | nosuggest |
| cardDebug | swCheckpoints | SwitchCompat | sqlite checkpoints | nosuggest |
| cardDebug | swAnalyze | SwitchCompat | sqlite analyze | nosuggest |
| cardDebug | swAutoVacuum | SwitchCompat | sqlite auto vacuum | nosuggest |
| cardDebug | swSyncExtra | SwitchCompat | sqlite sync extra | nosuggest |
| cardDebug | tvSqliteCache | TextView | sqlite cache: %1$s %% - %2$s | nosuggest |
| cardDebug | sbSqliteCache | SeekBar | – | nosuggest |
| cardDebug | ibSqliteCache | ImageButton | – | nosuggest |
| cardDebug | tvSqliteCacheHint | TextView | Dadurch wird die App neu gestartet | nosuggest |
| cardDebug | swCacheLists | SwitchCompat | Cache lists | nosuggest |
| cardDebug | swOauthTabs | SwitchCompat | OAuth tabs | nosuggest |
| cardDebug | tvStartDelay | TextView | Start delay: %1$d s | nosuggest |
| cardDebug | sbStartDelay | SeekBar | – | nosuggest |
| cardDebug | tvRangeSize | TextView | Range size: %1$d | nosuggest |
| cardDebug | sbRangeSize | SeekBar | – | nosuggest |
| cardDebug | tvChunkSize | TextView | Chunk size: %1$d | nosuggest |
| cardDebug | sbChunkSize | SeekBar | – | nosuggest |
| cardDebug | tvThreadRange | TextView | Thread range: %1$d days | nosuggest |
| cardDebug | sbThreadRange | SeekBar | – | nosuggest |
| cardDebug | tvRestartInterval | TextView | Restart interval: %1$d s | nosuggest |
| cardDebug | sbRestartInterval | SeekBar | – | nosuggest |
| cardDebug | swAutoScroll | SwitchCompat | Auto scroll editor | nosuggest |
| cardDebug | swUndoManager | SwitchCompat | Use Android\'s undo manager | nosuggest |
| cardDebug | swBrowserZoom | SwitchCompat | Use browser zoom | nosuggest |
| cardDebug | tvViewportHeight | TextView | Viewport height | nosuggest |
| cardDebug | etViewportHeight | EditText | – | nosuggest |
| cardDebug | swIgnoreFormattedSize | SwitchCompat | Ignore formatted size | nosuggest |
| cardDebug | swShowRecent | SwitchCompat | Show recent flag | nosuggest |
| cardDebug | swModSeq | SwitchCompat | MODSEQ | nosuggest |
| cardDebug | swPreamble | SwitchCompat | Preamble | nosuggest |
| cardDebug | swUid | SwitchCompat | UID command | nosuggest |
| cardDebug | swExpunge | SwitchCompat | AUTO EXPUNGE | nosuggest |
| cardDebug | swUidExpunge | SwitchCompat | UID EXPUNGE | nosuggest |
| cardDebug | swImapCompress | SwitchCompat | COMPRESS | nosuggest |
| cardDebug | swAuthPlain | SwitchCompat | PLAIN | nosuggest |
| cardDebug | swAuthLogin | SwitchCompat | LOGIN | nosuggest |
| cardDebug | swAuthNtlm | SwitchCompat | NTLM | nosuggest |
| cardDebug | swAuthSasl | SwitchCompat | SASL | nosuggest |
| cardDebug | swAuthApop | SwitchCompat | APOP | nosuggest |
| cardDebug | swUseTop | SwitchCompat | Use TOP | nosuggest |
| cardDebug | swForgetTop | SwitchCompat | Forget TOP headers | nosuggest |
| cardDebug | swKeepAlivePoll | SwitchCompat | Poll on keep-alive | nosuggest |
| cardDebug | swEmptyPool | SwitchCompat | Empty connection pool | nosuggest |
| cardDebug | swIdleDone | SwitchCompat | IDLE/DONE | nosuggest |
| cardDebug | swFastFetch | SwitchCompat | Fast FETCH | nosuggest |
| cardDebug | tvMaxBackoff | TextView | Max. back-off: %1$d s | nosuggest |
| cardDebug | sbMaxBackOff | SeekBar | – | nosuggest |
| cardDebug | swLogarithmicBackoff | SwitchCompat | Logarithmic back-off | nosuggest |
| cardDebug | tvLogarithmicBackoffHint | TextView | Turning this off can result in a significant increase in battery usage! | nosuggest |
| cardDebug | swExactAlarms | SwitchCompat | Use exact timers | nosuggest |
| cardDebug | swServerAlerts | SwitchCompat | Server alerts | nosuggest |
| cardDebug | swAutoLink | SwitchCompat | Links automatisch erstellen | nosuggest |
| cardDebug | swNativeDkim | SwitchCompat | Native DKIM verification | nosuggest |
| cardDebug | tvNativeDkimHint | TextView | Dadurch wird die Synchronisation von Nachrichten verlangsamt | nosuggest |
| cardDebug | swNativeArc | SwitchCompat | Native ARC verification | nosuggest |
| cardDebug | etNativeArcWhitelist | EditText | – | nosuggest |
| cardDebug | swStrictAlignment | SwitchCompat | Strict alignment | nosuggest |
| cardDebug | swSvg | SwitchCompat | SVG | nosuggest |
| cardDebug | swWebp | SwitchCompat | WebP | nosuggest |
| cardDebug | swAnimate | SwitchCompat | Animate images (GIF, etc.) | nosuggest |
| cardDebug | swPreviewHidden | SwitchCompat | Preview hidden | nosuggest |
| cardDebug | swPreviewQuotes | SwitchCompat | Preview quotes | nosuggest |
| cardDebug | swEasyCorrect | SwitchCompat | Easy correct | nosuggest |
| cardDebug | swPastePlain | SwitchCompat | Add paste as plain text | nosuggest |
| cardDebug | swPasteQuote | SwitchCompat | Add paste as quote | nosuggest |
| cardDebug | tvFaviconUri | TextView | Favicon alternative URI | nosuggest |
| cardDebug | etFaviconUri | EditText | – | nosuggest |
| cardDebug | tvFaviconUriHint | TextView | {domain} will be replaced | nosuggest |
| cardDebug | swEmailJunk | SwitchCompat | Show full \'from\' address for spam messages | nosuggest |
| cardDebug | swInfra | SwitchCompat | Show infrastructure | nosuggest |
| cardDebug | infra_awsses | ImageView | Amazon SES | nosuggest |
| cardDebug | infra_elastic | ImageView | Elastic Email | nosuggest |
| cardDebug | infra_gmail | ImageView | Gmail/Gsuite | nosuggest |
| cardDebug | infra_icloud | ImageView | Apple/iCloud | nosuggest |
| cardDebug | infra_icontact | ImageView | iContact | nosuggest |
| cardDebug | infra_mailchimp | ImageView | Mailchimp | nosuggest |
| cardDebug | infra_mailgun | ImageView | Mailgun | nosuggest |
| cardDebug | infra_mailjet | ImageView | Mailjet | nosuggest |
| cardDebug | infra_mandrill | ImageView | Mandrill | nosuggest |
| cardDebug | infra_netcore | ImageView | Pepipost/netcore | nosuggest |
| cardDebug | infra_outlook | ImageView | Outlook/Office 365 | nosuggest |
| cardDebug | infra_paypal | ImageView | PayPal | nosuggest |
| cardDebug | infra_phpmailer | ImageView | PHPMailer | nosuggest |
| cardDebug | infra_postmark | ImageView | Postmark | nosuggest |
| cardDebug | infra_salesforce | ImageView | Salesforce | nosuggest |
| cardDebug | infra_sendgrid | ImageView | Salesforce | nosuggest |
| cardDebug | infra_sendinblue | ImageView | Sendinblue | nosuggest |
| cardDebug | infra_sparkpost | ImageView | Sparkpost | nosuggest |
| cardDebug | infra_yahoo | ImageView | Yahoo! | nosuggest |
| cardDebug | infra_zeptomail | ImageView | Zeptomail/Zoho | nosuggest |
| cardDebug | infra_zoho | ImageView | Zoho | nosuggest |
| cardDebug | swTldFlags | SwitchCompat | Show TLD flags | nosuggest |
| cardDebug | swJsonLd | SwitchCompat | Show Linked Data (JSON-LD) | nosuggest |
| cardDebug | swDupMsgId | SwitchCompat | Duplicates by message ID | nosuggest |
| cardDebug | swThreadByRef | SwitchCompat | Thread by common reference | nosuggest |
| cardDebug | swSaveUserFlags | SwitchCompat | Save user flags | nosuggest |
| cardDebug | swMdn | SwitchCompat | Process MDNs | nosuggest |
| cardDebug | swAppChooser | SwitchCompat | Use Android app chooser for links | nosuggest |
| cardDebug | swAppChooserShare | SwitchCompat | Use Android app chooser for files | nosuggest |
| cardDebug | swShareTask | SwitchCompat | View files in a separate task | nosuggest |
| cardDebug | tvSideBySide | TextView | Open side-by-side | nosuggest |
| cardDebug | swAdjacentLinks | SwitchCompat | Links | nosuggest |
| cardDebug | swAdjacentDocuments | SwitchCompat | Documents | nosuggest |
| cardDebug | swAdjacentPortrait | SwitchCompat | Portrait mode | nosuggest |
| cardDebug | swAdjacentLandscape | SwitchCompat | Landscape mode | nosuggest |
| cardDebug | swDeleteConfirmation | SwitchCompat | Permanent deletion confirmation | nosuggest |
| cardDebug | tvDeleteConfirmationHint | TextView | If you change this setting, please do not complain if you accidentally deleted messages irreversibly | nosuggest |
| cardDebug | swDeleteNotification | SwitchCompat | Delete permanently from notifications | nosuggest |
| cardDebug | tvDeleteNotificationHint | TextView | If you change this setting, please do not complain if you accidentally deleted messages irreversibly | nosuggest |
| cardDebug | swAutoFolderNav | SwitchCompat | Add new folders automatically to the navigation menu | nosuggest |
| cardDebug | swDmarcViewer | SwitchCompat | DMARC viewer | nosuggest |
| cardDebug | etKeywords | EditText | Global keywords | nosuggest |
| cardDebug | tvKeywordsHint | TextView | Space separated | nosuggest |
| cardDebug | swTestIab | SwitchCompat | Test IAB | nosuggest |
| cardDebug | btnImportProviders | Button | Import providers | nosuggest |
| cardDebug | btnExportClassifier | Button | Export classifier | nosuggest |
| cardDebug | tvProcessors | TextView | Processors: %1$d | nosuggest |
| cardDebug | tvMemoryClass | TextView | Memory class: %1$s/%2$s Total: %3$s | nosuggest |
| cardDebug | tvMemoryUsage | TextView | Memory class: %1$s/%2$s Total: %3$s | nosuggest |
| cardDebug | tvStorageUsage | TextView | Storage space: %1$s/%2$s App: %3$s | nosuggest |
| cardDebug | tvCacheUsage | TextView | Storage space: %1$s/%2$s App: %3$s | nosuggest |
| cardDebug | tvCursorWindow | TextView | Cursor window size: %1$s | nosuggest |
| cardDebug | tvContactInfo | TextView | Contact lookup: %1$d cached: %2$d | nosuggest |
| cardDebug | tvSuffixes | TextView | Public suffix list: %1$d | nosuggest |
| cardDebug | tvAndroidId | TextView | Android ID: %1$s | nosuggest |
| cardDebug | btnGC | Button | GC | nosuggest |
| cardDebug | btnCharsets | Button | Charsets | nosuggest |
| cardDebug | btnFontMap | Button | Font map | nosuggest |
| cardDebug | btnFiles | Button | Files >%1$s | nosuggest |
| cardDebug | btnUris | Button | URIs | nosuggest |
| cardDebug | btnAllPermissions | Button | All permissions | nosuggest |

### 11. Sicherung

Ziel **Sicherung & Wiederherstellung** · Intent-Tab `backup` · [Layout](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/layout/fragment_options_backup.xml) · [Verhalten](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentOptionsBackup.java)

Direkte Einstellungsschlüssel · `cloud_activated`, `cloud_busy`, `cloud_last_sync`, `cloud_password`, `cloud_receive`, `cloud_send`, `cloud_user`

| Gruppe | XML-ID | Element | Beschriftung | Markierung |
| --- | --- | --- | --- | --- |
| – | tvDefault | TextView | Alle Optionen haben häufig verwendete Standardwerte, die für die Verwendung der App nicht geändert werden müssen | – |
| – | ibHelp | ImageButton | – | – |
| cardFile | tvFile | TextView | Datei | – |
| cardFile | tvExportHint | TextView | Die Exportdatei enthält alle Einstellungen und Daten, aber keine Nachrichten und keine in Signaturen eingebetteten Bilder | – |
| cardFile | tvEncrypted | TextView | Da die Einstellungsdatei alle Einstellungen und Kontoinformationen enthält, wird sie mit einem Passwort verschlüsselt. Das Passwort wird benötigt, um die Einstellungen erneut zu importieren. Bitte vergessen Sie es daher nicht! | – |
| cardFile | btnExport | Button | Einstellungen exportieren | – |
| cardFile | tvExportPro | TextView | Das ist eine Pro-Funktion | – |
| cardFile | btnImport | Button | Einstellungen importieren | – |
| cardFile | tvScroll | TextView | Die Eingabedialoge können scrollbar sein! | – |
| cardFile | tvBackupMessages | TextView | Wie können Nachrichten gesichert werden? | – |
| cardCloud | tvCloud | TextView | Cloud | – |
| cardCloud | ibCloudInfo | ImageButton | Info | – |
| cardCloud | tvCloudInfo | TextView | This feature is for synchronizing configuration data between devices. | – |
| cardCloud | tvCloudSecurity | TextView | All data will be end-to-end encrypted and the cloud server cannot see the username, password and content of the data. Data on the cloud server will be automatically deleted after one month of inactivity. | – |
| cardCloud | tvCloudPro | TextView | Das ist eine Pro-Funktion | – |
| cardCloud | tvCloudExperimental | TextView | This is an experimental feature! | – |
| cardCloud | tvUser | TextView | Benutzername | – |
| cardCloud | etUser | EditTextPlain | – | – |
| cardCloud | tvPassword | TextView | Passwort | – |
| cardCloud | tvPasswordRemark | TextView | You can change the password by wiping the data and logging in again | – |
| cardCloud | btnLogin | Button | Login | – |
| cardCloud | tvRegister | TextView | Logging in for the first time will automatically create a cloud account | – |
| cardCloud | tvActivateRemark | TextView | Cloud sync accounts need to be activated by sending an email within 24 hours. Please use the same email address you used to activate the pro features. A cloud sync account and the email address will not be linked. | – |
| cardCloud | btnActivate | Button | Activate | – |
| cardCloud | tvAccountRemark | TextView | Only enabled accounts and identities will be synchronized. Gmail accounts authenticated via Android cannot be synchronized. Folder properties will not be synchronized. Existing accounts on the device will never be deleted. | – |
| cardCloud | cbSend | CheckBox | Send data | – |
| cardCloud | cbReceive | CheckBox | Receive data | – |
| cardCloud | ibSync | ImageButton | – | – |
| cardCloud | tvLastSync | TextView | Last sync: %1$s | – |
| cardCloud | btnLogout | Button | Logout | – |
| cardCloud | cbDelete | CheckBox | Wipe cloud data on logout | – |

## Menüressourcen

### action_messages (menu-ldrtl)

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu-ldrtl/action_messages.xml) · Verweise aus `fragment_messages.xml`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | action_next | Nächste | – |
| – | – | action_delete | Löschen | – |
| – | – | action_snooze | Zurückstellen bis … | – |
| – | – | action_archive | Archivieren | – |
| – | – | action_prev | Vorherige | – |

### action_answer

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/action_answer.xml) · Verweise aus `fragment_answer.xml`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | action_insert_image | Bild einfügen | – |
| – | – | action_attach_file | Anhang hinzufügen | – |
| – | – | action_insert_link | Link einfügen | – |
| – | – | action_delete | Löschen | – |
| – | – | action_save | Speichern | – |

### action_compose

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/action_compose.xml) · Verweise aus `fragment_compose.xml`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | action_delete | Verwerfen | – |
| – | – | action_undo | Rückgängig | – |
| – | – | action_redo | Wiederherstellen | – |
| – | – | action_save | Speichern | – |
| – | – | action_send | Senden | – |

### action_compose_media

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/action_compose_media.xml) · Verweise aus `fragment_compose.xml`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_record_audio | Audio aufnehmen | – |
| – | – | menu_take_photo | Foto aufnehmen | – |
| – | – | menu_image | Bild hinzufügen | – |
| – | – | menu_attachment | Anhang hinzufügen | – |
| – | – | menu_link | Link einfügen | – |

### action_messages

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/action_messages.xml) · Verweise aus `fragment_messages.xml`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | action_prev | Vorherige | – |
| – | – | action_delete | Löschen | – |
| – | – | action_snooze | Zurückstellen bis … | – |
| – | – | action_archive | Archivieren | – |
| – | – | action_next | Nächste | – |

### action_rule

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/action_rule.xml) · Verweise aus `fragment_rule.xml`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | action_delete | Löschen | – |
| – | – | action_check | Prüfen | – |
| – | – | action_save | Speichern | – |

### action_signature

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/action_signature.xml) · Verweise aus `activity_signature.xml`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | action_insert_image | Bild einfügen | – |
| – | – | action_insert_link | Link einfügen | – |
| – | – | action_delete | Löschen | – |
| – | – | action_save | Speichern | – |

### menu_about

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_about.xml) · Verweise aus `FragmentAbout.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_changelog | Änderungsprotokoll | Toolbar never |
| – | – | menu_attribution | Danksagungen | Toolbar never |

### menu_account

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_account.xml) · Verweise aus `FragmentAccount.java`, `FragmentPop.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_delete | Löschen | Toolbar always |

### menu_accounts

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_accounts.xml) · Verweise aus `FragmentAccounts.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_delete | Konto löschen | Toolbar always |
| – | – | menu_search | Suche | Toolbar always |
| – | – | menu_unified | Sammeleingangsordner | Toolbar always |
| – | – | menu_outbox | Postausgang | Toolbar ifRoom |
| – | group_appearance | menu_compact | Kompaktansicht | Toolbar never, Umschaltbar true |
| – | group_appearance | menu_show_users | Benutzername | Toolbar never, Umschaltbar true |
| – | group_appearance | menu_show_folders | Ordner | Toolbar never, Umschaltbar true |
| – | group_appearance | menu_theme | Design auswählen | Toolbar never |
| – | group_operations | menu_force_sync | Synchronisation erzwingen | Toolbar never |
| – | group_operations | menu_pwned | Have I been pwned? | Toolbar never |

### menu_amp

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_amp.xml) · Verweise aus `ActivityAMP.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_force_light | Helles Farbschema erzwingen | Toolbar always |

### menu_answer

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_answer.xml) · Verweise aus `FragmentAnswer.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_help | – | Toolbar always |
| – | – | menu_placeholders | Platzhalter | – |
| menu_placeholders | – | menu_placeholder_name | Vollständiger Name des Absenders | – |
| menu_placeholders | – | menu_placeholder_email | E-Mail-Adresse des Absenders | – |
| menu_placeholders | – | menu_placeholder_firstname | Vorname des Absenders | – |
| menu_placeholders | – | menu_placeholder_lastname | Nachname des Absenders | – |
| menu_placeholders | – | menu_placeholder_date | Aktuelles Datum | – |
| menu_placeholders | – | menu_placeholder_weekday | Wochentag | – |

### menu_answers

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_answers.xml) · Verweise aus `FragmentAnswers.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_search | Suche | Toolbar collapseActionView\|always |
| – | – | menu_sort_on | Sortieren nach | Toolbar ifRoom |
| menu_sort_on | – | menu_sort_on_name | Name | – |
| menu_sort_on | – | menu_sort_on_applied | Trefferanzahl | – |
| menu_sort_on | – | menu_sort_on_last_applied | Zuletzt angewendet | – |
| – | – | menu_placeholders | Platzhalter | – |
| menu_placeholders | – | menu_define | Hinzufügen | – |

### menu_code

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_code.xml) · Verweise aus `ActivityCode.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_search | Suche | Toolbar collapseActionView\|always |
| – | – | menu_force_light | Helles Farbschema erzwingen | Toolbar always |
| – | – | menu_sanitize | Umformatierte Nachricht anzeigen | Toolbar always |
| – | – | menu_lines | Zeilennummern anzeigen | Toolbar never, Umschaltbar true |
| – | – | menu_links | Links aktivieren | Toolbar never, Umschaltbar true |
| – | – | menu_pretty | Schön formatieren | Toolbar never, Umschaltbar true |
| – | – | menu_check_html | HTML überprüfen | Toolbar never |
| – | – | menu_save | Speichern | Toolbar never |

### menu_compose

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_compose.xml) · Verweise aus `FragmentCompose.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_ai | OpenAI (ChatGPT) | Toolbar always |
| – | – | menu_encrypt | Verschlüsseln | Toolbar always |
| – | – | menu_translate | Übersetzen | Toolbar always |
| – | – | menu_send | Senden | Toolbar always |
| – | group_appearance | menu_zoom | Schriftgröße | Toolbar ifRoom |
| – | group_options | menu_save_drafts | Entwürfe auf dem Server speichern | Toolbar never, Umschaltbar true |
| – | group_options | menu_send_chips | Adressblasen anzeigen | Toolbar never, Umschaltbar true |
| – | group_options | menu_send_dialog | Sendeoptionen anzeigen | Toolbar never, Umschaltbar true |
| – | group_options | menu_image_dialog | Bildoptionen anzeigen | Toolbar never, Umschaltbar true |
| – | group_options | menu_style | Symbolleistenstil | Toolbar never, Umschaltbar true |
| – | group_options | menu_media | Mediensymbolleiste | Toolbar never, Umschaltbar true |
| – | group_options | menu_compact | Kompaktansicht | Toolbar never, Umschaltbar true |
| – | group_options | menu_markdown | Markdown | Toolbar never, Umschaltbar true |
| – | group_operations | menu_contact_group | Kontaktgruppe einfügen | Toolbar never |
| – | group_operations | menu_manage_android_contacts | Android-Kontakte verwalten | Toolbar never |
| – | group_operations | menu_manage_local_contacts | Lokale Kontakte verwalten | Toolbar never |
| – | group_operations | menu_answer_insert | Vorlage einfügen | Toolbar never |
| – | group_operations | menu_answer_create | Vorlage erstellen | Toolbar never |
| – | group_operations | menu_select_identity | Standardadresse auswählen | Toolbar never |
| – | group_operations | title_search_in_text | Im Text suchen … | Toolbar never |
| – | group_operations | menu_clear | Formatierung entfernen | Toolbar never |
| – | group_operations | menu_print | Drucken | Toolbar never |
| – | – | menu_legend | Legende | Toolbar never |

### menu_contacts

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_contacts.xml) · Verweise aus `FragmentContacts.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_search | Suche | Toolbar collapseActionView\|always |
| – | – | menu_help | Hilfe | Toolbar always |
| – | – | menu_junk | Spam | Umschaltbar true |
| – | – | menu_account | Konto auswählen | – |
| – | – | menu_import | vCards importieren | – |
| – | – | menu_export | vCards exportieren | – |
| – | – | menu_delete_all | Alle löschen | Toolbar ifRoom |

### menu_duration

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_duration.xml) · Verweise aus `FragmentDialogDuration.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_this_afternoon | Heute um %1$s | – |
| – | – | menu_this_evening | Heute um %1$s | – |
| – | – | menu_tomorrow_morning | Morgen um %1$s | – |
| – | – | menu_tomorrow_afternoon | Morgen um %1$s | – |
| – | – | menu_after_tomorrow_morning | %1$s um %2$s | – |
| – | – | menu_after_tomorrow_afternoon | %1$s um %2$s | – |
| – | – | menu_saturday_norming | %1$s um %2$s | – |
| – | – | menu_monday_norming | %1$s um %2$s | – |
| – | – | menu_next_week | Nächste Woche um diese Uhrzeit | – |

### menu_folder

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_folder.xml) · Verweise aus `FragmentFolder.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_delete | Löschen | Toolbar always |

### menu_folders

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_folders.xml) · Verweise aus `FragmentFolders.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_search | Suche | Toolbar always |
| – | – | menu_unified | Sammeleingang | Toolbar always |
| – | – | menu_outbox | Postausgang | Toolbar ifRoom |
| – | group_appearance | menu_compact | Kompaktansicht | Toolbar never, Umschaltbar true |
| – | group_appearance | menu_theme | Design auswählen | Toolbar never |
| – | group_options | menu_show_hidden | Ausgeblendete Ordner anzeigen | Toolbar never, Umschaltbar true |
| – | group_options | menu_show_flagged | Anzahl markierter Nachrichten anzeigen | Toolbar never, Umschaltbar true |
| – | group_options | menu_subscribed_only | Nur abonnierte | Toolbar never, Umschaltbar true |
| – | group_options | menu_sort_unread_atop | Ungelesene oben einreihen | Toolbar never, Umschaltbar true |
| – | group_options | menu_sort_sync | Nach Synchronisation sortiert | Toolbar never, Umschaltbar true |
| – | group_operations | menu_search_folder | Nach Ordnern suchen | Toolbar collapseActionView\|never |
| – | group_operations | menu_apply_all | Für alle übernehmen | Toolbar never |
| – | group_operations | menu_edit_account_name | Kontonamen ändern | – |
| – | group_operations | menu_edit_account_color | Kontofarbe bearbeiten | – |
| – | group_operations | menu_force_sync | Synchronisation erzwingen | Toolbar never |

### menu_identity

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_identity.xml) · Verweise aus `FragmentIdentity.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_delete | Löschen | Toolbar always |

### menu_logs

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_logs.xml) · Verweise aus `FragmentLogs.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_enabled | Aktiviert | Toolbar never, Umschaltbar true |
| – | – | menu_show | Anzeigen | Toolbar never |
| – | – | menu_clear | Protokoll leeren | Toolbar never |

### menu_messages

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_messages.xml) · Verweise aus `FragmentMessages.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_search | Suche | Toolbar always |
| – | – | menu_save_search | Speichern | Toolbar always |
| – | – | menu_edit_search | Löschen | Toolbar always |
| – | – | menu_folders | Ordner des Hauptkontos | Toolbar always |
| – | group_purge | menu_empty_trash | Papierkorb leeren | Toolbar always |
| – | group_purge | menu_empty_spam | Spam-Ordner leeren | Toolbar always |
| – | group_selection | menu_sort_on | Sortieren nach | Toolbar ifRoom |
| menu_sort_on | group_selection | menu_sort_on_time | Datum/Uhrzeit | – |
| menu_sort_on | group_selection | menu_sort_on_unread | Ungelesen | – |
| menu_sort_on | group_selection | menu_sort_on_starred | Markiert | – |
| menu_sort_on | group_selection | menu_sort_on_unread_starred | Ungelesen, markiert | – |
| menu_sort_on | group_selection | menu_sort_on_starred_unread | Markiert, ungelesen | – |
| menu_sort_on | group_selection | menu_sort_on_priority | Priorität | – |
| menu_sort_on | group_selection | menu_sort_on_sender | Absender | – |
| menu_sort_on | group_selection | menu_sort_on_sender_name | Absendername | – |
| menu_sort_on | group_selection | menu_sort_on_subject | Betreff | – |
| menu_sort_on | group_selection | menu_sort_on_size | Größe | – |
| menu_sort_on | group_selection | menu_sort_on_attachments | Anhänge | – |
| menu_sort_on | group_selection | menu_sort_on_snoozed | Verborgen | – |
| menu_sort_on | group_selection | menu_ascending | Älteste zuerst | Umschaltbar true |
| – | group_selection | menu_filter | Ausfiltern | Toolbar ifRoom |
| menu_filter | group_selection | menu_filter_seen | Gelesen | Umschaltbar true |
| menu_filter | group_selection | menu_filter_unseen | Ungelesen | Umschaltbar true |
| menu_filter | group_selection | menu_filter_flagged | Markiert | Umschaltbar true |
| menu_filter | group_selection | menu_filter_unflagged | Nicht markiert | Umschaltbar true |
| menu_filter | group_selection | menu_filter_unknown | Unbekannte Absender | Umschaltbar true |
| menu_filter | group_selection | menu_filter_snoozed | Verborgen | Umschaltbar true |
| menu_filter | group_selection | menu_filter_deleted | gelöschte | Umschaltbar true |
| menu_filter | group_selection | menu_filter_language | Sprache wählen | – |
| menu_filter | group_selection | menu_filter_duplicates | Doppelte | Umschaltbar true |
| menu_filter | group_selection | menu_filter_sent | Gesendet | Umschaltbar true |
| menu_filter | group_selection | menu_filter_trash | Gelöscht | Umschaltbar true |
| – | group_appearance | menu_zoom | Schriftgröße | Toolbar ifRoom |
| – | group_appearance | menu_padding | Abstand zwischen den Texten | Toolbar never |
| – | group_appearance | menu_large_buttons | Größere Schaltflächen | Toolbar never, Umschaltbar true |
| – | group_appearance | menu_compact | Kompaktansicht | Toolbar never, Umschaltbar true |
| – | group_appearance | menu_theme | Design auswählen | Toolbar never |
| – | group_appearance | menu_confirm_links | Links bestätigen | Toolbar never, Umschaltbar true |
| – | group_operations | menu_select_all | Alle auswählen | Toolbar never |
| – | group_operations | menu_select_found | Alle gefundenen Nachrichten auswählen | Toolbar never |
| – | group_operations | menu_mark_all_read | Alle als gelesen kennzeichnen | Toolbar never |
| – | group_operations | menu_view_thread | Unterhaltung ansehen | Toolbar never |
| – | group_special | menu_sync | Jetzt synchronisieren | Toolbar never |
| – | group_special | menu_sync_more | Weitere Nachrichten abrufen | Toolbar never |
| – | group_special | menu_force_sync | Synchronisation erzwingen | Toolbar never |
| – | group_special | menu_force_send | Senden erzwingen | Toolbar never |
| – | group_special | menu_expunge | Endgültiges Löschen | Toolbar never |
| – | group_special | menu_edit_properties | Eigenschaften bearbeiten | Toolbar never |

### menu_operations

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_operations.xml) · Verweise aus `FragmentOperations.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_help | Info | Toolbar always |
| – | – | menu_delete | Löschen | Toolbar never |

### menu_options

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_options.xml) · Verweise aus `FragmentOptionsBehavior.java`, `FragmentOptionsConnection.java`, `FragmentOptionsDisplay.java`, `FragmentOptionsEncryption.java`, `FragmentOptionsIntegrations.java`, `FragmentOptionsMisc.java`, `FragmentOptionsNotifications.java`, `FragmentOptionsPrivacy.java`, `FragmentOptionsSend.java`, `FragmentOptionsSynchronize.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_default | Standardeinstellungen wiederherstellen | Toolbar never |

### menu_pro

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_pro.xml) · Verweise aus `FragmentPro.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_response | Response | Toolbar never |

### menu_rule

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_rule.xml) · Verweise aus `FragmentRule.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_help | – | Toolbar always |

### menu_rules

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_rules.xml) · Verweise aus `FragmentRules.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_search | Suche | Toolbar collapseActionView\|always |
| – | – | menu_sort_on | Sortieren nach | Toolbar ifRoom |
| menu_sort_on | – | menu_sort_on_order | Reihenfolge | – |
| menu_sort_on | – | menu_sort_on_applied | Trefferanzahl | – |
| menu_sort_on | – | menu_sort_on_last_applied | Zuletzt angewendet | – |
| – | group_backup | menu_export | Regeln exportieren | Toolbar never |
| – | group_backup | menu_import | Regeln importieren | Toolbar never |
| – | group_operations | menu_delete_all | Alle Regeln löschen | Toolbar never |

### menu_setup

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_setup.xml) · Verweise aus `FragmentOptions.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_search | Suche | Toolbar collapseActionView\|always |
| – | – | menu_close | Einstellungen schließen | Toolbar ifRoom |

### menu_signature

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_signature.xml) · Verweise aus `ActivitySignature.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_help | Info | Toolbar always |
| – | – | menu_edit_html | Als HTML bearbeiten | Toolbar never, Umschaltbar true |
| – | – | menu_check_html | HTML überprüfen | Toolbar never |
| – | – | menu_import_file | Datei importieren | Toolbar never |

### menu_sort

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/menu_sort.xml) · Verweise aus `FragmentOrder.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_reset_order | Standard-Reihenfolge | Toolbar never |

### popup_message_more

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/popup_message_more.xml) · Verweise aus `AdapterMessage.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_button | Schaltflächen konfigurieren … | – |
| – | group_operations | menu_unseen | Als ungelesen kennzeichnen | – |
| – | group_operations | menu_snooze | Zurückstellen bis … | – |
| – | group_operations | menu_hide | Ausblenden | – |
| – | group_operations | menu_flag_color | Farbiger Stern … | – |
| – | group_operations | menu_set_importance | Wichtigkeit festlegen | – |
| menu_set_importance | group_operations | menu_set_importance_high | Hoch | – |
| menu_set_importance | group_operations | menu_set_importance_normal | Normal | – |
| menu_set_importance | group_operations | menu_set_importance_low | Niedrig | – |
| – | group_operations | menu_edit_subject | Betreff bearbeiten … | – |
| – | group_operations | menu_move_to | Verschieben nach … | – |
| – | group_operations | menu_copy_to | Kopieren nach … | – |
| – | group_operations | menu_delete_attachments | Anhänge löschen | – |
| – | group_operations | menu_delete | Dauerhaft löschen | – |
| – | group_properties | menu_manage_keywords | Schlagwörter verwalten | – |
| – | group_properties | menu_edit_notes | Lokale Notizen bearbeiten | – |
| – | group_properties | menu_translate | Übersetzen | – |
| – | group_properties | menu_summarize | Zusammenfassen | – |
| – | group_properties | menu_force_light | Helles Farbschema erzwingen | Umschaltbar true |
| – | group_properties | menu_search_in_text | Im Text suchen … | – |
| – | group_properties | menu_create_rule | Regel erstellen … | – |
| – | group_sharing | menu_event | Zum Kalender hinzufügen | – |
| – | group_sharing | menu_share | Teilen | – |
| – | group_sharing | menu_share_link | Share link | – |
| – | group_sharing | menu_pin | Verknüpfung hinzufügen | – |
| – | group_sharing | menu_print | Drucken | – |
| – | group_advanced | menu_show_headers | Kopfzeilen anzeigen | Umschaltbar true |
| – | group_advanced | menu_show_html | Quelltext anzeigen | – |
| – | group_advanced | menu_raw_save | Rohnachricht speichern (.eml) | Aktiv false |
| – | group_advanced | menu_raw_send | Als Anhang senden | – |
| menu_raw_send | group_advanced | menu_raw_send_message | Nachricht | Aktiv false |
| menu_raw_send | group_advanced | menu_raw_send_thread | Unterhaltung | Aktiv false |
| – | group_advanced | menu_thread_info | Thread info | – |
| – | group_advanced | menu_jsoup | Jsoup | – |
| – | group_advanced | menu_reset_questions | Link-Bestätigungen zurücksetzen | – |
| – | group_advanced | menu_resync | Neu synchronisieren | – |
| – | group_advanced | menu_charset | Zeichenkodierung | – |
| – | group_advanced | menu_alternative | Einfachen Text laden | – |
| – | group_advanced | menu_log | Protokoll | – |

### popup_reply

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/popup_reply.xml) · Verweise aus `FragmentMessages.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_reply_to_sender | Dem Absender antworten | – |
| – | – | menu_reply_to_all | Allen antworten | – |
| – | – | menu_reply_list | An Liste antworten | – |
| – | – | menu_reply_receipt | Lesebestätigung senden | – |
| – | – | menu_reply_hard_bounce | Unzustellbarkeitsnachricht senden | – |
| – | – | menu_forward | Weiterleiten | – |
| – | – | menu_forward_to | Weiterleiten an | – |
| – | – | menu_forward_raw | Als Anhang senden | – |
| – | – | menu_resend | Umleiten | – |
| – | – | menu_editasnew | Als neu bearbeiten | – |
| – | – | menu_new_message | Neue Nachricht | – |
| – | – | menu_reply_answer | Mit Vorlage antworten | – |
| – | – | menu_move_to | Verschieben nach … | – |
| – | – | menu_settings | Einstellungen | – |

### popup_style_alignment

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/popup_style_alignment.xml) · Verweise aus `StyleHelper.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_style_align_start | Anfang | – |
| – | – | menu_style_align_center | Zentriert | – |
| – | – | menu_style_align_end | Ende | – |

### popup_style_indentation

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/popup_style_indentation.xml) · Verweise aus `StyleHelper.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_style_indentation_increase | Einzug vergrößern | – |
| – | – | menu_style_indentation_decrease | Einzug verkleinern | – |

### popup_style_list

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/popup_style_list.xml) · Verweise aus `StyleHelper.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_style_list_bullets | Aufzählungspunkte | – |
| – | – | menu_style_list_numbered | Nummeriert | – |
| – | – | menu_style_list_increase | Einzug vergrößern | – |
| – | – | menu_style_list_decrease | Einzug verkleinern | – |

### popup_style_settings

[Menü-XML](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/res/menu/popup_style_settings.xml) · Verweise aus `StyleHelper.java`

| Untermenü | Gruppe | XML-ID | Beschriftung | Statische Angaben |
| --- | --- | --- | --- | --- |
| – | – | menu_style_setting_keep_selection | Auswahl behalten | Umschaltbar true |

## Im Code erzeugte Menüs

Hier stehen Einträge aus `NavMenuItem`, `Menu.add` und `addSubMenu`. Einträge ohne feste String-Ressource zeigen den Ausdruck für den Laufzeitwert.

| Quellort | Beschriftung | Ressource oder Ausdruck |
| --- | --- | --- |
| [ActivityEML.java:221](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityEML.java#L221) | Posteingang | `R.string.title_folder_inbox` |
| [ActivityEML.java:224](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityEML.java#L224) | Spam-Ordner | `R.string.title_folder_junk` |
| [ActivityEML.java:227](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityEML.java#L227) | Entwürfe | `R.string.title_folder_drafts` |
| [ActivitySetup.java:167](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivitySetup.java#L167) | Einstellungen schließen | `R.string.title_setup_close` |
| [ActivitySetup.java:179](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivitySetup.java#L179) | Konten sortieren | `R.string.title_setup_reorder_accounts` |
| [ActivitySetup.java:187](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivitySetup.java#L187) | Ordner sortieren | `R.string.title_setup_reorder_folders` |
| [ActivitySetup.java:195](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivitySetup.java#L195) | Protokoll | `R.string.title_log` |
| [ActivitySetup.java:203](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivitySetup.java#L203) | Legende | `R.string.menu_legend` |
| [ActivitySetup.java:211](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivitySetup.java#L211) | Support | `R.string.menu_faq` |
| [ActivitySetup.java:229](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivitySetup.java#L229) | Problem melden | `R.string.menu_issue` |
| [ActivitySetup.java:237](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivitySetup.java#L237) | Datenschutz | `R.string.menu_privacy` |
| [ActivitySetup.java:245](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivitySetup.java#L245) | Über | `R.string.menu_about` |
| [ActivityView.java:454](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L454) | – | `FragmentOptions.PAGE_TITLES[i]` |
| [ActivityView.java:913](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L913) | Vorgänge | `R.string.menu_operations` |
| [ActivityView.java:924](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L924) | Protokoll | `R.string.title_log` |
| [ActivityView.java:933](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L933) | Vorlagen | `R.string.menu_answers` |
| [ActivityView.java:942](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L942) | Regeln | `R.string.menu_rules` |
| [ActivityView.java:951](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L951) | Einstellungen | `R.string.menu_setup` |
| [ActivityView.java:979](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L979) | Legende | `R.string.menu_legend` |
| [ActivityView.java:988](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L988) | Support | `R.string.menu_faq` |
| [ActivityView.java:1008](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L1008) | Problem melden | `R.string.menu_issue` |
| [ActivityView.java:1023](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L1023) | Übersetzen helfen | `R.string.menu_translate` |
| [ActivityView.java:1033](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L1033) | Testprogramm | `R.string.menu_test` |
| [ActivityView.java:1042](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L1042) | Datenschutz | `R.string.menu_privacy` |
| [ActivityView.java:1051](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L1051) | Über | `R.string.menu_about` |
| [ActivityView.java:1070](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L1070) | Pro-Funktionen | `R.string.menu_pro` |
| [ActivityView.java:1080](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/ActivityView.java#L1080) | App bewerten | `R.string.menu_rate` |
| [AdapterAccount.java:541](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L541) | – | `ss` |
| [AdapterAccount.java:544](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L544) | Aktiviert | `R.string.title_enabled` |
| [AdapterAccount.java:546](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L546) | Manuell synchronisieren | `R.string.title_account_ondemand` |
| [AdapterAccount.java:550](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L550) | Primär | `R.string.title_primary` |
| [AdapterAccount.java:553](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L553) | Farbe bearbeiten | `R.string.title_edit_color` |
| [AdapterAccount.java:560](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L560) | Benachrichtigungskanal erstellen | `R.string.title_create_channel` |
| [AdapterAccount.java:562](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L562) | Benachrichtigungskanal bearbeiten | `R.string.title_edit_channel` |
| [AdapterAccount.java:563](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L563) | Benachrichtigungskanal löschen | `R.string.title_delete_channel` |
| [AdapterAccount.java:568](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L568) | Eigenschaften bearbeiten | `R.string.title_edit_properties` |
| [AdapterAccount.java:569](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L569) | Kopieren … | `R.string.title_copy` |
| [AdapterAccount.java:570](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L570) | Löschen | `R.string.title_delete` |
| [AdapterAccount.java:571](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L571) | Protokoll | `R.string.title_log` |
| [AdapterAccount.java:575](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L575) | Einstellungen | `R.string.menu_setup` |
| [AdapterAccount.java:578](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L578) | Zurücksetzen | `R.string.title_reset` |
| [AdapterAccount.java:579](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAccount.java#L579) | Autorisieren | `R.string.title_setup_oauth_authorize` |
| [AdapterAnswer.java:163](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAnswer.java#L163) | – | `ss` |
| [AdapterAnswer.java:166](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAnswer.java#L166) | Verfassen | `R.string.title_compose` |
| [AdapterAnswer.java:167](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAnswer.java#L167) | Favorit | `R.string.title_answer_favorite` |
| [AdapterAnswer.java:169](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAnswer.java#L169) | Aus Menüs ausblenden | `R.string.title_answer_hide` |
| [AdapterAnswer.java:171](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAnswer.java#L171) | Zurücksetzen | `R.string.title_reset` |
| [AdapterAnswer.java:172](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAnswer.java#L172) | Kopieren … | `R.string.title_copy` |
| [AdapterAttachment.java:286](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAttachment.java#L286) | Umbenennen | `R.string.title_rename` |
| [AdapterAttachment.java:288](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAttachment.java#L288) | Bearbeiten | `R.string.title_legend_edit` |
| [AdapterAttachment.java:291](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAttachment.java#L291) | Teilen | `R.string.title_share` |
| [AdapterAttachment.java:293](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAttachment.java#L293) | Speichern | `R.string.title_save` |
| [AdapterAttachment.java:295](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterAttachment.java#L295) | ZIP | `R.string.title_zip` |
| [AdapterCertificate.java:106](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterCertificate.java#L106) | – | `ss` |
| [AdapterCertificate.java:108](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterCertificate.java#L108) | Teilen | `R.string.title_share` |
| [AdapterCertificate.java:110](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterCertificate.java#L110) | Analysieren | `R.string.title_analyze` |
| [AdapterCertificate.java:111](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterCertificate.java#L111) | Löschen | `R.string.title_delete` |
| [AdapterContact.java:252](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterContact.java#L252) | – | `ss` |
| [AdapterContact.java:256](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterContact.java#L256) | – | `via` |
| [AdapterContact.java:262](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterContact.java#L262) | Niemals favorisiert | `R.string.title_advanced_never_favorite` |
| [AdapterContact.java:263](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterContact.java#L263) | Teilen | `R.string.title_share` |
| [AdapterContact.java:264](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterContact.java#L264) | In die Zwischenablage kopieren | `R.string.title_clipboard_copy` |
| [AdapterContact.java:266](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterContact.java#L266) | Verknüpfung hinzufügen | `R.string.title_pin` |
| [AdapterContact.java:267](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterContact.java#L267) | Kontakt bearbeiten | `R.string.title_edit_contact` |
| [AdapterContact.java:268](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterContact.java#L268) | Suche | `R.string.title_search` |
| [AdapterContact.java:269](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterContact.java#L269) | Löschen | `R.string.title_delete` |
| [AdapterFolder.java:616](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L616) | – | `ss` |
| [AdapterFolder.java:619](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L619) | Jetzt synchronisieren | `R.string.title_synchronize_now` |
| [AdapterFolder.java:623](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L623) | Weitere Nachrichten abrufen | `R.string.title_synchronize_more` |
| [AdapterFolder.java:625](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L625) | Lokale Nachrichten löschen | `R.string.title_delete_local` |
| [AdapterFolder.java:626](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L626) | Durchsuchte Nachrichten löschen | `R.string.title_delete_browsed` |
| [AdapterFolder.java:628](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L628) | Endgültiges Löschen | `R.string.title_expunge` |
| [AdapterFolder.java:631](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L631) | Alle als gelesen kennzeichnen | `R.string.title_mark_all_read` |
| [AdapterFolder.java:634](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L634) | Papierkorb leeren | `R.string.title_empty_trash` |
| [AdapterFolder.java:636](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L636) | Spam-Ordner leeren | `R.string.title_empty_spam` |
| [AdapterFolder.java:639](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L639) | Synchronisieren | `R.string.title_synchronize_enabled` |
| [AdapterFolder.java:643](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L643) | Eingangsbenachrichtigung | `R.string.title_notify_folder` |
| [AdapterFolder.java:646](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L646) | Im Sammeleingang anzeigen | `R.string.title_unified_folder` |
| [AdapterFolder.java:649](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L649) | Im Navigationsmenü anzeigen | `R.string.title_navigation_folder` |
| [AdapterFolder.java:656](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L656) | Abonnieren | `R.string.title_subscribe` |
| [AdapterFolder.java:660](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L660) | Regeln bearbeiten | `R.string.title_edit_rules` |
| [AdapterFolder.java:661](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L661) | Regeln ausführen | `R.string.title_execute_rules` |
| [AdapterFolder.java:666](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L666) | Farbe bearbeiten | `R.string.title_edit_color` |
| [AdapterFolder.java:668](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L668) | Eigenschaften bearbeiten | `R.string.title_edit_properties` |
| [AdapterFolder.java:676](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L676) | Benachrichtigungskanal erstellen | `R.string.title_create_channel` |
| [AdapterFolder.java:678](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L678) | Benachrichtigungskanal bearbeiten | `R.string.title_edit_channel` |
| [AdapterFolder.java:679](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L679) | Benachrichtigungskanal löschen | `R.string.title_delete_channel` |
| [AdapterFolder.java:686](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L686) | Regeln bearbeiten | `R.string.title_edit_rules` |
| [AdapterFolder.java:687](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L687) | Regeln ausführen | `R.string.title_execute_rules` |
| [AdapterFolder.java:692](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L692) | Nachrichten exportieren | `R.string.title_export_messages` |
| [AdapterFolder.java:693](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L693) | Nachrichten importieren | `R.string.title_import_messages` |
| [AdapterFolder.java:697](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L697) | Ordner ausblenden | `R.string.title_hide_folder` |
| [AdapterFolder.java:708](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L708) | Unterordner | `R.string.title_synchronize_subfolders` |
| [AdapterFolder.java:711](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L711) | Jetzt synchronisieren | `R.string.title_synchronize_now` |
| [AdapterFolder.java:712](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L712) | Weitere Nachrichten abrufen | `R.string.title_synchronize_more` |
| [AdapterFolder.java:713](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L713) | Synchronisation aktivieren | `R.string.title_synchronize_batch_enable` |
| [AdapterFolder.java:714](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L714) | Synchronisation deaktivieren | `R.string.title_synchronize_batch_disable` |
| [AdapterFolder.java:715](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L715) | Benachrichtigung über neue Nachrichten aktivieren | `R.string.title_notify_batch_enable` |
| [AdapterFolder.java:716](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L716) | Benachrichtigung über neue Nachrichten deaktivieren | `R.string.title_notify_batch_disable` |
| [AdapterFolder.java:717](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L717) | Zum Sammeleingang hinzufügen | `R.string.title_unified_inbox_add` |
| [AdapterFolder.java:718](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L718) | Aus Sammeleingang löschen | `R.string.title_unified_inbox_delete` |
| [AdapterFolder.java:719](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L719) | Im Navigationsmenü anzeigen | `R.string.title_navigation_folder` |
| [AdapterFolder.java:720](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L720) | Im Navigationsmenü ausblenden | `R.string.title_navigation_folder_hide` |
| [AdapterFolder.java:721](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L721) | Texte und Anhänge herunterladen | `R.string.title_download_batch_enable` |
| [AdapterFolder.java:722](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L722) | Nur Kopfzeilen herunterladen | `R.string.title_download_batch_disable` |
| [AdapterFolder.java:724](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L724) | Farbe bearbeiten | `R.string.title_edit_color` |
| [AdapterFolder.java:728](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L728) | Unterordner erstellen | `R.string.title_create_sub_folder` |
| [AdapterFolder.java:732](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L732) | Verknüpfung hinzufügen | `R.string.title_pin` |
| [AdapterFolder.java:736](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterFolder.java#L736) | Löschen | `R.string.title_delete` |
| [AdapterIdentity.java:241](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterIdentity.java#L241) | – | `ss` |
| [AdapterIdentity.java:243](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterIdentity.java#L243) | Aktiviert | `R.string.title_enabled` |
| [AdapterIdentity.java:245](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterIdentity.java#L245) | Primär | `R.string.title_primary` |
| [AdapterIdentity.java:249](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterIdentity.java#L249) | Farbe bearbeiten | `R.string.title_edit_color` |
| [AdapterIdentity.java:252](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterIdentity.java#L252) | Signaturschlüssel zurücksetzen | `R.string.title_reset_sign_key` |
| [AdapterIdentity.java:254](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterIdentity.java#L254) | Alias-Adresse erstellen | `R.string.title_advanced_create_alias` |
| [AdapterIdentity.java:256](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterIdentity.java#L256) | Import aliases | `R.string.title_advanced_import_aliases` |
| [AdapterIdentity.java:257](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterIdentity.java#L257) | Eigenschaften bearbeiten | `R.string.title_edit_properties` |
| [AdapterIdentity.java:259](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterIdentity.java#L259) | Kopieren … | `R.string.title_copy` |
| [AdapterIdentity.java:260](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterIdentity.java#L260) | Löschen | `R.string.title_delete` |
| [AdapterMessage.java:4904](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L4904) | Vollbild anzeigen | `R.string.title_fullscreen` |
| [AdapterMessage.java:4905](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L4905) | An Bildschirmbreite anpassen | `R.string.title_fit_width` |
| [AdapterMessage.java:4908](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L4908) | Festbreitenschriftart &lt;pre> | `R.string.title_monospaced_pre` |
| [AdapterMessage.java:5355](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L5355) | Hilfe | `R.string.title_setup_help` |
| [AdapterMessage.java:5358](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L5358) | Support | `R.string.menu_faq` |
| [AdapterMessage.java:5360](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L5360) | Einstellungen | `R.string.menu_setup` |
| [AdapterMessage.java:5362](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L5362) | In die Zwischenablage kopieren | `R.string.title_clipboard_copy` |
| [AdapterMessage.java:5446](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L5446) | Benachrichtigungskanal erstellen | `R.string.title_create_channel` |
| [AdapterMessage.java:5448](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L5448) | Benachrichtigungskanal bearbeiten | `R.string.title_edit_channel` |
| [AdapterMessage.java:5449](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L5449) | Benachrichtigungskanal löschen | `R.string.title_delete_channel` |
| [AdapterMessage.java:5548](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L5548) | Kontakt hinzufügen | `R.string.title_insert_contact` |
| [AdapterMessage.java:5549](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L5549) | Kontakt bearbeiten | `R.string.title_edit_contact` |
| [AdapterMessage.java:6339](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L6339) | – | `ss` |
| [AdapterMessage.java:7413](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L7413) | Automatisch | `R.string.title_charset_auto` |
| [AdapterMessage.java:7419](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterMessage.java#L7419) | – | `name` |
| [AdapterOperation.java:206](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterOperation.java#L206) | – | `ss` |
| [AdapterOperation.java:209](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterOperation.java#L209) | Löschen | `R.string.title_delete` |
| [AdapterRule.java:361](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterRule.java#L361) | – | `ss` |
| [AdapterRule.java:363](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterRule.java#L363) | Aktiviert | `R.string.title_rule_enabled` |
| [AdapterRule.java:365](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterRule.java#L365) | Jetzt ausführen | `R.string.title_rule_execute` |
| [AdapterRule.java:367](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterRule.java#L367) | Zurücksetzen | `R.string.title_reset` |
| [AdapterRule.java:368](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterRule.java#L368) | Gruppe bearbeiten … | `R.string.title_rule_edit_group` |
| [AdapterRule.java:370](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterRule.java#L370) | Verschieben nach … | `R.string.title_move_to_folder` |
| [AdapterRule.java:371](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterRule.java#L371) | Kopieren … | `R.string.title_copy` |
| [AdapterRule.java:373](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/AdapterRule.java#L373) | Löschen | `R.string.title_delete` |
| [EditTextCompose.java:177](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/EditTextCompose.java#L177) | Einklammern | `"(" + context.getString(R.string.title_insert_brackets) + ")"` |
| [EditTextCompose.java:179](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/EditTextCompose.java#L179) | Zitieren | `"\"" + context.getString(R.string.title_insert_quotes) + "\""` |
| [EditTextCompose.java:181](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/EditTextCompose.java#L181) | Wort hinzufügen | `context.getString(R.string.title_lt_add)` |
| [EditTextCompose.java:183](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/EditTextCompose.java#L183) | Wort entfernen | `context.getString(R.string.title_lt_delete)` |
| [EditTextCompose.java:305](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/EditTextCompose.java#L305) | Als einfachen Text einfügen | `getTitle(R.string.title_paste_plain)` |
| [EditTextCompose.java:307](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/EditTextCompose.java#L307) | Als Zitat einfügen | `getTitle(R.string.title_paste_as_quote)` |
| [EditTextCompose.java:309](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/EditTextCompose.java#L309) | Rückgängig | `getTitle(R.string.title_undo)` |
| [EditTextCompose.java:311](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/EditTextCompose.java#L311) | Wiederherstellen | `getTitle(R.string.title_redo)` |
| [EditTextCompose.java:312](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/EditTextCompose.java#L312) | Linie einfügen | `context.getString(R.string.title_insert_line)` |
| [EditTextCompose.java:315](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/EditTextCompose.java#L315) | – | `snippet.name` |
| [EntityAnswer.java:363](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/EntityAnswer.java#L363) | – | `ssb` |
| [EntityAnswer.java:401](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/EntityAnswer.java#L401) | – | `"Profiles"` |
| [FragmentAccount.java:1900](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentAccount.java#L1900) | OAuth-Autorisierung aktualisieren | `R.string.title_account_auth_update` |
| [FragmentAccount.java:1901](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentAccount.java#L1901) | Stattdessen Passwort-Authentifizierung verwenden | `R.string.title_account_auth_password` |
| [FragmentAccounts.java:243](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentAccounts.java#L243) | IMAP | `R.string.title_imap` |
| [FragmentAccounts.java:244](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentAccounts.java#L244) | POP3 | `R.string.title_pop3` |
| [FragmentCompose.java:1750](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentCompose.java#L1750) | Als einfachen Text bearbeiten | `R.string.title_edit_plain_text` |
| [FragmentCompose.java:1752](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentCompose.java#L1752) | Als umformatierten Text bearbeiten | `R.string.title_edit_formatted_text` |
| [FragmentCompose.java:1754](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentCompose.java#L1754) | In die Zwischenablage kopieren | `R.string.title_clipboard_copy` |
| [FragmentCompose.java:1756](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentCompose.java#L1756) | Löschen | `R.string.title_delete` |
| [FragmentCompose.java:2921](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentCompose.java#L2921) | Konfigurieren … | `R.string.title_translate_configure` |
| [FragmentCompose.java:2935](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentCompose.java#L2935) | – | `ssb` |
| [FragmentCompose.java:4901](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentCompose.java#L4901) | Sendeoptionen anzeigen | `R.string.title_send_dialog` |
| [FragmentCompose.java:4903](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentCompose.java#L4903) | Signaturschlüssel zurücksetzen | `R.string.title_reset_sign_key` |
| [FragmentCompose.java:4904](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentCompose.java#L4904) | Öffentliche Schlüssel verwalten | `R.string.title_advanced_manage_certificates` |
| [FragmentDialogEditImage.java:117](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentDialogEditImage.java#L117) | – | `ssb` |
| [FragmentDialogEditImage.java:126](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentDialogEditImage.java#L126) | – | `ssb` |
| [FragmentDialogSummarize.java:218](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentDialogSummarize.java#L218) | – | `ssb` |
| [FragmentDialogSummarize.java:224](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentDialogSummarize.java#L224) | – | `prompt.name` |
| [FragmentIdentity.java:686](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentIdentity.java#L686) | Stattdessen Passwort-Authentifizierung verwenden | `R.string.title_account_auth_password` |
| [FragmentMessages.java:1809](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L1809) | – | `account.name` |
| [FragmentMessages.java:1986](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L1986) | – | `ss` |
| [FragmentMessages.java:1990](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L1990) | – | `account.name` |
| [FragmentMessages.java:3616](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3616) | Als ungelesen kennzeichnen | `R.string.title_unseen` |
| [FragmentMessages.java:3619](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3619) | Als gelesen kennzeichnen | `R.string.title_seen` |
| [FragmentMessages.java:3622](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3622) | Zurückstellen bis … | `R.string.title_snooze` |
| [FragmentMessages.java:3626](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3626) | Ausblenden | `R.string.title_hide` |
| [FragmentMessages.java:3629](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3629) | Anzeigen | `R.string.title_unhide` |
| [FragmentMessages.java:3633](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3633) | Stern entfernen | `R.string.title_unflag` |
| [FragmentMessages.java:3636](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3636) | Stern hinzufügen | `R.string.title_flag` |
| [FragmentMessages.java:3639](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3639) | Farbiger Stern … | `R.string.title_flag_color` |
| [FragmentMessages.java:3642](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3642) | Wichtigkeit festlegen | `R.string.title_set_importance` |
| [FragmentMessages.java:3656](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3656) | Zusammenfassen | `R.string.title_summarize` |
| [FragmentMessages.java:3660](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3660) | Archivieren | `R.string.title_archive` |
| [FragmentMessages.java:3664](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3664) | Löschen | `R.string.title_trash` |
| [FragmentMessages.java:3669](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3669) | Verschieben | `R.string.title_move` |
| [FragmentMessages.java:3671](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3671) | Als Spam behandeln | `R.string.title_report_spam` |
| [FragmentMessages.java:3674](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L3674) | Dauerhaft löschen | `R.string.title_delete_permanently` |
| [FragmentMessages.java:4349](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4349) | – | `ssb` |
| [FragmentMessages.java:4744](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4744) | Als gelesen kennzeichnen | `R.string.title_seen` |
| [FragmentMessages.java:4747](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4747) | Als ungelesen kennzeichnen | `R.string.title_unseen` |
| [FragmentMessages.java:4750](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4750) | Zurückstellen bis … | `R.string.title_snooze` |
| [FragmentMessages.java:4754](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4754) | Ausblenden | `R.string.title_hide` |
| [FragmentMessages.java:4757](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4757) | Anzeigen | `R.string.title_unhide` |
| [FragmentMessages.java:4761](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4761) | Stern hinzufügen | `R.string.title_flag` |
| [FragmentMessages.java:4764](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4764) | Stern entfernen | `R.string.title_unflag` |
| [FragmentMessages.java:4767](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4767) | Farbiger Stern … | `R.string.title_flag_color` |
| [FragmentMessages.java:4770](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4770) | Wichtigkeit festlegen | `R.string.title_set_importance` |
| [FragmentMessages.java:4784](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4784) | Als Anhang senden | `R.string.title_raw_send` |
| [FragmentMessages.java:4788](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4788) | Posteingang | `R.string.title_folder_inbox` |
| [FragmentMessages.java:4792](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4792) | Archivieren | `R.string.title_archive` |
| [FragmentMessages.java:4796](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4796) | Spam | `R.string.title_spam` |
| [FragmentMessages.java:4800](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4800) | Löschen | `R.string.title_trash` |
| [FragmentMessages.java:4804](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4804) | Dauerhaft löschen | `R.string.title_delete_permanently` |
| [FragmentMessages.java:4821](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4821) | – | `ssb` |
| [FragmentMessages.java:4828](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4828) | Kopieren nach … | `R.string.title_copy_to` |
| [FragmentMessages.java:4831](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4831) | Schlagwörter verwalten | `R.string.title_manage_keywords` |
| [FragmentMessages.java:4835](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L4835) | Nach Absender suchen | `R.string.title_search_sender` |
| [FragmentMessages.java:7237](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L7237) | – | `all` |
| [FragmentMessages.java:7247](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentMessages.java#L7247) | – | `title` |
| [FragmentOptionsSend.java:522](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentOptionsSend.java#L522) | Klingelton | `R.string.title_rule_select_sound_ringtone` |
| [FragmentOptionsSend.java:523](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentOptionsSend.java#L523) | Audiodatei | `R.string.title_rule_select_sound_audio` |
| [FragmentRule.java:494](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentRule.java#L494) | – | `HEADER_CONDITIONS.get(i)` |
| [FragmentRule.java:614](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentRule.java#L614) | – | `account.name` |
| [FragmentRule.java:885](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentRule.java#L885) | Klingelton | `R.string.title_rule_select_sound_ringtone` |
| [FragmentRule.java:886](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentRule.java#L886) | Audiodatei | `R.string.title_rule_select_sound_audio` |
| [FragmentSetup.java:342](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentSetup.java#L342) | Anderer Anbieter | `R.string.title_setup_other` |
| [FragmentSetup.java:353](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentSetup.java#L353) | – | `ss` |
| [FragmentSetup.java:363](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentSetup.java#L363) | – | `imap` |
| [FragmentSetup.java:367](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentSetup.java#L367) | – | `pop3` |
| [FragmentSetup.java:463](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/FragmentSetup.java#L463) | – | `ss` |
| [Helper.java:2721](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/Helper.java#L2721) | Kontakt hinzufügen | `view.getContext().getString(R.string.title_insert_contact)` |
| [Helper.java:2723](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/Helper.java#L2723) | Block auswählen | `view.getContext().getString(R.string.title_select_block)` |
| [StyleHelper.java:625](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/StyleHelper.java#L625) | – | `ssb` |
| [StyleHelper.java:795](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/StyleHelper.java#L795) | – | `ssb` |
| [StyleHelper.java:798](https://github.com/M66B/FairEmail/blob/ed1b20f9bcdfb9aa8aa3bf0f6792c8372314539f/app/src/main/java/eu/faircode/email/StyleHelper.java#L798) | Standard | `R.string.title_style_font_default` |

Umfang · 1079 Einstellungszeilen, 259 Einträge aus 36 Menüressourcen und 230 im Java-Code erzeugte Menüeinträge.
