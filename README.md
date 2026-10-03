# Scanner und rekursiver Parser

Aelteres Java-Lernprojekt aus dem Compilerbau. Es implementiert einen lexikalischen Analysator mit Zustandsautomat, eine Tokenliste und einen rekursiven Parser fuer eine kleine Sprache.

Der fest codierte Windows-Pfad wurde durch ein Kommandozeilenargument ersetzt:

```text
java ScannerUndParser.Main <eingabedatei>
```

Drei abhaengigkeitsfreie Smoke-Tests pruefen die Tokenisierung arithmetischer Ausdruecke, Keywords/Bezeichner/Fliesskommazahlen und einen gueltigen Ausdruck mit Klammern:

```powershell
.\run-tests.ps1
```

Die Tests sind hier sinnvoll, weil der Scanner zustandsbasiert arbeitet und kleine Aenderungen leicht mehrere Tokentypen beeinflussen. Vor einer Veroeffentlichung fehlen weiterhin eine dokumentierte Grammatik, gezielte Negativtests sowie eine sprachliche Bereinigung der Bezeichner und Fehlermeldungen. Das Projekt sollte als Lernprojekt bezeichnet werden.
