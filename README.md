# Xmas Party

App Android nativa per una serata di giochi con versioni digitali di Pictionary, Taboo e Chi sono?.

## Funzioni

- Schermata iniziale per scegliere Pictionary, Taboo o Chi sono?.
- Livello di difficoltà Pictionary: 50 parole per ciascun livello.
- Ordine casuale del mazzo a ogni nuova partita.
- Una parola alla volta, con turno di 60 secondi.
- Nel Taboo sono mostrate anche le cinque parole vietate.
- Nel Chi sono? un giocatore legge il personaggio e gli altri gli fanno domande a risposta sì/no.
- Al termine del tempo: suono di notifica e messaggio "Tempo scaduto!".
- Pulsante "Prossima parola" per passare subito alla carta successiva.
- 150 parole per Pictionary, 150 carte per Taboo e 150 personaggi per Chi sono?.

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

- `app/src/main/assets/pictionary_words.txt`: una parola o frase per riga con il formato `PAROLA|difficoltà`, dove la difficoltà è 1, 2 o 3.
- `app/src/main/assets/taboo_words.txt`: una carta per riga con il formato `PAROLA|parola vietata 1|parola vietata 2|parola vietata 3|parola vietata 4|parola vietata 5`.
- `app/src/main/assets/chi_sono_words.txt`: un personaggio per riga.

Le righe vuote vengono ignorate. Nel file Pictionary ogni riga deve contenere due elementi separati da `|`; nel file Taboo ne deve contenere sei.
