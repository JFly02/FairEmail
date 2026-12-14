# Kontoeinrichtung und OAuth

Unter **Einstellungen → E-Mail-Konto hinzufügen** stehen automatische Servererkennung, manuelles IMAP, POP3 und die Anmeldung beim Anbieter zur Auswahl. Die Servererkennung und die manuellen Varianten nutzen FairEmails vorhandene IMAP-, POP3- und SMTP-Verbindungen. Je nach Anbieter oder Kontorichtlinie ist dafür ein App-Passwort erforderlich.

## Ein übernommenes Gmail-Konto erneut verbinden

Bei `UnregisteredOnApiConsole` hat Google die Android-Autorisierung für diesen Build abgelehnt. Öffne unter **Einstellungen → Konten** das betroffene Konto und wähle **Google-App-Passwort verwenden** im Fehlerbereich oder über den Stift am Passwortfeld.

Erstelle für dieses Google-Konto ein App-Passwort und füge es in der App ein. Google verlangt dafür die Bestätigung in zwei Schritten und kann die Option je nach Kontorichtlinie einschränken. Die App prüft die Anmeldung über Gmail-IMAP und -SMTP, bevor sie die Zugangsdaten des Kontos und seiner zugehörigen Gmail-Absender aktualisiert. Ordner, lokale Daten und Kontoeinstellungen bleiben erhalten. [Google-App-Passwörter](https://support.google.com/accounts/answer/185833)

Wenn der Import die Synchronisierung pausiert hat, kannst du sie im Dialog nach erfolgreicher Anmeldung starten lassen.

## Eigenes Anbieterprofil

**Beim E-Mail-Anbieter anmelden → Anbieterprofil importieren** öffnet die Android-Dateiauswahl. Ein Profil folgt dem Format der von FairEmail verwendeten `providers.xml`. Gib dem Profil eine eindeutige ID aus Buchstaben, Ziffern, Punkten, Unterstrichen oder Bindestrichen. Verwende die Zugangsdaten einer für diese App registrierten OAuth-Anwendung. Das Profil legt fest, welche OAuth- und Mailserver die App bei dieser Anmeldung anspricht. Das Profil braucht HTTPS-Adressen für Autorisierung und Token-Austausch. [XML-Format und Hintergrund](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq111)

Akzeptiert dein Anbieter ein eigenes URI-Schema, verwende die Android-Paket-ID des installierten Builds vor `:/oauth`. In der Standardkonfiguration sind das die folgenden Adressen.

- **Test-APK** `app.fairemail.material.debug:/oauth`
- **Release-Build** `app.fairemail.material:/oauth`

Verwendet dein Build eine eigene `fairemailApplicationId`, nimm diese Paket-ID und beim Debug-Build zusätzlich das Suffix `.debug`.

Trage im XML unter `redirectUri` dieselbe Adresse ein wie beim Anbieter. Die Liste zeigt OAuth-Profile an, deren Rücksprungadresse zur installierten App passt. Der Import ersetzt die zuvor importierte Profildatei erst nach erfolgreicher Prüfung des XML. Die automatische Servererkennung verwendet die eingebauten Anbieterprofile und die vorhandene Netzwerkerkennung. Erstellte Mail-Konten referenzieren ihre Profil-ID. Beim Ersetzen der Datei müssen Profile für bestehende OAuth-Konten mit derselben ID enthalten sein.

Für die offiziellen FairEmail-Registrierungen gelten die Paket-ID, Signatur und Freigaben der ursprünglichen App. Bei Google und Microsoft gelten weitere Vorgaben für die eigene Registrierung, die erlaubten Rücksprungadressen und die notwendigen Mail-Berechtigungen. Dieser Fork bringt keine Anbieterfreigaben mit. [FairEmail-FAQ](https://github.com/M66B/FairEmail/blob/master/FAQ.md#faq147), [Google OAuth-Konfiguration](https://support.google.com/googleapi/answer/6158849), [Microsoft Entra-Rücksprungadressen](https://learn.microsoft.com/entra/identity-platform/how-to-add-redirect-uri)
