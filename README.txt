MBOT CONTROL V4 – PROJEKT TESTOWY, NIE GOTOWE APK

Dwa moduły Android: bridge (Samsung Android 9), control (nowy telefon).
Nie wymaga PC ani USB po instalacji, ale wymaga aktywnej zgody na przechwytywanie
obrazu na starym telefonie. Nie jest to implementacja protokołu producenta.
Wideo: JPEG z MediaProjection, do ok. 12 klatek/s (niezmierzone). Nie H.264.
Dotyk: tylko gdy aktywne okno należy do oryginalnego MBOT900.
Po 20 sekundach bez żądań kończy sesję i zwalnia blokadę uśpienia.
Wyświetlacz podczas sesji pozostaje przyciemniony, nie całkowicie wygaszony.
Po zablokowaniu telefonu Android może zakończyć zgodę na obraz; trzeba ją ponowić.
Nie zmieniaj blokady ekranu ani Play Protect. Nie usuwaj działającego MBOT900.

KOMPILACJA (jednorazowo):
1. Zainstaluj oficjalne Android Studio, SDK Platform 35, JDK 17 i Gradle 8.9.
2. Otwórz ten folder jako projekt Gradle. Jeśli Studio poprosi o SDK, wskaż
   zainstalowany SDK. W terminalu z Gradle 8.9 wykonaj:
   gradle :bridge:assembleDebug :control:assembleDebug
3. APK będą w bridge/build/outputs/apk/debug/bridge-debug.apk i
   control/build/outputs/apk/debug/control-debug.apk.
4. Zainstaluj bridge na starym telefonie, control na nowym, używając standardowej
   instalacji Android Studio lub ADB. Jeżeli system zablokuje instalację, nie
   wyłączaj zabezpieczeń.

URUCHOMIENIE:
1. Oba telefony podłącz do tej samej zaufanej sieci Wi-Fi. Na Samsungu otwórz
   MBOT Bridge, włącz jego usługę dostępności (tylko dotyk w MBOT), wróć,
   wybierz Zezwól na obraz i uruchom. Zapisz IP i klucz widoczny w Bridge.
2. Na nowym telefonie otwórz MBOT Control, wpisz IP (bez portu), Otwórz panel,
   wpisz klucz, Połącz. Można też użyć przeglądarki: http://IP:8765/.
3. Jeżeli stary telefon pokazuje ekran blokady, odblokuj go ręcznie. Nie
   obchodzimy blokady. Po zakończeniu kliknij Zakończ. Aby zakończyć usługę
   i odebrać zgodę na udostępnianie, kliknij Zatrzymaj w MBOT Bridge.

Bezpieczeństwo: lokalny HTTP nie szyfruje klucza ani obrazu. Używaj wyłącznie
we własnej, zaufanej sieci, nie na publicznym Wi-Fi, nie przekierowuj portu.
Klucz losowy zmienia się przy uruchomieniu usługi. Nie udostępniaj go.
Projekt nie został skompilowany ani sprawdzony na fizycznych urządzeniach.
