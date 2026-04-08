<div align=center>

# Flashcards with Java

</div>

<p align=center>
<img src="./flashcards.png" style="align: center; width: 300px">
</p>

#

<details>
<summary>Deutsch</summary>

###

Dies ist ein interaktives Konsolenprogramm zum Lernen mit Karteikarten. Es ermöglicht das Erstellen, Abfragen und Verwalten von Begriffen und Definitionen. Das Programm unterstützt Statistiken über Fehlversuche, ein detailliertes Logging-System sowie den automatischen Import und Export von Kartensätzen über Befehlszeilenargumente.

<div align=center>

## Zu der App
</div>

* **Konsolen-Anwendung**
* **Argumente:** 
   * `-import <dateiname>` - Lädt beim Start automatisch einen Kartensatz.
   * `-export <dateiname>` - Speichert alle Karten beim Beenden automatisch.
* Das Programm trackt, welche Karten am schwierigsten sind (die meisten Fehler).
* Ein integriertes Logging-System erlaubt es, die gesamte Sitzung in einer Datei zu speichern.

**Verfügbare Aktionen:**
| Befehl | Beschreibung |
|--------|------|
| `add`  | Fügt eine neue Karte hinzu (Term & Definition). |
| `remove`   | Entfernt eine Karte anhand des Begriffs. |
| `import` | Lädt Karten aus einer Textdatei. |
| `export`   | Speichert den aktuellen Stand in eine Textdatei. |
| `ask`  | Startet eine Abfragerunde (zufällige Reihenfolge). |
| `log`  | Speichert alle Konsoleneingaben und -ausgaben in eine Log-Datei. |
| `hardest card`  | Zeigt die Karte(n) mit den meisten Fehlern an. |
| `reset stats`  | Setzt die Fehlerstatistik für alle Karten zurück. |
| `exit`  | Beendet das Programm (und exportiert ggf. Daten). |

<div align=center>

## Wie kann ich diese testen?
</div>

1. Repository klonen:
   `git clone git@github.com:Dima0687/flashcards-with-java.git`
2. In einer IDE öffnen (z.B. IntelliJ IDEA).
3. Um die **Kommandozeilenargumente** in IntelliJ zu nutzen:
   Oben rechts auf den Pfeil neben dem Play-Button klicken -> `Edit Configurations`.
   Unter `Program arguments` kannst du Parameter hinzufügen, z.B.:
   `-import cards.txt -export cards.txt`
4. Die Klasse `Main` im Paket `de.eisner` ausführen.

**Alternativ über das Terminal (je nach aktuellem ordner):**
```
javac de.eisner/*.java
java de.eisner.Main -import mycards.txt -export mycards.txt
```

<div align=center>

## Fazit
</div>

In diesem Projekt lag der Fokus auf der effizienten Datenverwaltung mit `LinkedHashMap` (für die Reihenfolge) und `HashSet`. Besonders lehrreich war die Implementierung der Fehlerstatistik sowie das Parsen von Start-Argumenten, um den Workflow durch automatisierten Datei-Import und -Export zu verbessern.

</br>
</br>
</details>

<details open>
<summary>English</summary>

This is an interactive console-based flashcard application designed for efficient learning. It allows users to create, practice, and manage decks of terms and definitions. The program tracks mistake statistics, features a comprehensive logging system, and supports automatic importing and exporting via command-line arguments.

<div align=center>

## About the App
</div>

* **Console application**
* **Arguments:**
   * `-import <filename>` - Automatically loads a card set on startup.
   * `-export <filename>` - Automatically saves all cards upon exiting.
* Tracks "hardest cards" based on user performance.
* Integrated logging system to save the entire console session to a file.

**Available Actions:**

| Action | Description |
|-----------|------|
| `add`     | Add a new card (term & definition). |
| `remove`      | Remove a specific card by its term. |
| `import`    | Load cards from a specified text file. |
| `export`      | Save current cards to a text file |
| `ask`     | Start a practice session with a random selection. |
| `log`     | Save all console inputs and outputs to a log file. |
| `hardest card`     | Display the card(s) with the highest error count. |
| `reset stats`     | Reset the mistake counter for all cards. |
| `exit`     | Exit the program (triggers auto-export if set). |

<div align=center>

## How can I test this?
</div>

1. Clone the repository:
   `git clone git@github.com:Dima0687/flashcards-with-java.git`
2. Open it in an IDE (e.g., IntelliJ IDEA).
3. To use command-line arguments in IntelliJ:
   Click the arrow next to the Play button -> `Edit Configurations.`
   Under `Program arguments`, add your parameters, for example:
   `-import cards.txt -export cards.txt`
4. Run the `Main` class in the `de.eisner` package.

Alternatively, via the terminal (depends on the current folder):
```
javac de.eisner/*.java
java de.eisner.Main -import mycards.txt -export mycards.txt
```

<div align=center>

## Conclusion
</div>

This project focused on efficient data management using `LinkedHashMap` (to maintain order) and `HashSet`. A key learning experience was implementing the error tracking logic and parsing command-line arguments to streamline the user workflow through automated file I/O.

</br>
</br>
</details>