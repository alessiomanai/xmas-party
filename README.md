# Xmas Party

App Android nativa per una serata di giochi natalizi con versioni digitali di Pictionary e Taboo.

## Funzioni

- Schermata iniziale per scegliere Pictionary o Taboo.
- Ordine casuale del mazzo a ogni nuova partita.
- Una parola alla volta, con turno di 60 secondi.
- Nel Taboo sono mostrate anche le cinque parole vietate.
- Al termine del tempo: suono di notifica e messaggio "Tempo scaduto!".
- Pulsante "Prossima parola" per passare subito alla carta successiva.
- 74 parole per Pictionary e 74 carte per Taboo: 37 natalizie e 37 classiche ciascuno.

## Aprire il progetto

Servono Android Studio, JDK 17 e Android SDK 34.

1. Apri la cartella del progetto in Android Studio.
2. Attendi la sincronizzazione di Gradle.
3. Esegui l'app su un dispositivo o emulatore con Android 8.0 (API 26) o successive.

Da terminale:

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

L'APK di debug viene generato in `app/build/outputs/apk/debug/app-debug.apk`.

## Modificare le parole

- `app/src/main/assets/pictionary_words.txt`: una parola o frase per riga.
- `app/src/main/assets/taboo_words.txt`: una carta per riga con il formato `PAROLA|parola vietata 1|parola vietata 2|parola vietata 3|parola vietata 4|parola vietata 5`.

Le righe vuote vengono ignorate. Nel file Taboo ogni carta deve contenere esattamente sei elementi separati da `|`.
