# Java Taschenrechner

Ein einfacher grafischer Taschenrechner, entwickelt mit **Java Swing**.

Das Projekt wurde erstellt, um grundlegende Java-Konzepte, Ereignisverarbeitung und die Entwicklung grafischer Benutzeroberflächen praktisch anzuwenden.

## Funktionen

* Addition
* Subtraktion
* Multiplikation
* Division
* Verarbeitung von Dezimalzahlen
* Validierung ungültiger Benutzereingaben
* Fehlerbehandlung bei Division durch Null
* Grafische Benutzeroberfläche mit Java Swing

## Technologien

* Java
* Java Swing
* Event Handling

## Funktionsweise

Der Benutzer gibt zwei Zahlen ein und wählt anschließend eine der vier Rechenoperationen aus.

Das Ergebnis wird direkt im Ergebnisfeld angezeigt.

Bei einer ungültigen Eingabe erscheint eine Fehlermeldung. Eine Division durch Null wird ebenfalls erkannt und entsprechend behandelt.

## Projektstruktur

```text
Rechner/
├── Rechner.java
└── README.md
```

## Ausführen

Voraussetzung ist eine installierte Java-Version.

Das Programm kann über die Kommandozeile kompiliert werden:

```bash
javac Rechner.java
```

Anschließend:

```bash
java Rechner
```

## Lernziele

Mit diesem Projekt wurden insbesondere folgende Grundlagen praktisch angewendet:

* Aufbau einer grafischen Benutzeroberfläche mit Swing
* Verarbeitung von Benutzerinteraktionen mit ActionListenern
* Konvertierung und Verarbeitung numerischer Eingaben
* Fehlerbehandlung mit `try-catch`
* Strukturierung eines einfachen Java-Programms

