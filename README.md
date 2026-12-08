Kathi Péter
# AgenticWorkflow


Egy keretrendszer nélküli, objektumorientált Java alkalmazás, amely **ügynökalapú (agentic) munkafolyamatok** modellezésére, fájlból történő betöltésére, validálására és szimulált futtatására szolgál.

A projekt bemutatja a tiszta csomagstruktúrát, a defenzív másolást (defensive copying), a saját kivételkezelést (`WorkflowFormatException`), a szöveges workflow-leíró fájlok feldolgozását (parsing), valamint a JUnit unit tesztelést.

---

## Fő funkciók

* **Ügynökök és lépések kezelése (`Agent`, `WorkflowStep`):** Egy ügynök (`Agent`) egymást követő munkafolyamat-lépésekből (`WorkflowStep`) áll, amelyek egyedi névvel, felhasználói prompttal, rendszer-prompttal és elvárt strukturált kimenettel rendelkeznek.
* **Strukturált kimeneti sémák (`SchemaType`, `StructuredOutput`):** Támogatott kimeneti típusok: `INT`, `STRING`, `BOOLEAN`, `LIST_INT`, `LIST_STRING`, `MAP_STRING_STRING`.
* **Workflow betöltés fájlból (`Agent.loadAgent`):** Szöveges leíró fájlok (`.txt`, `.agent`) feldolgozása szigorú formátum- és duplikáció-ellenőrzéssel.
* **Szimulált futtatás (`Agent.run`):** A lépések sorrendben történő végrehajtása és a kimeneti sématípusnak megfelelő mintaválaszok generálása.
* **Hibakezelés:** Érvénytelen paraméterek esetén `IllegalArgumentException` / `NullPointerException`, hibás fájlformátum vagy duplikált lépésnevek esetén pedig saját `WorkflowFormatException` kivétel dobódik.

---

## Projekt felépítése

```text
.
├── agentic/
│   └── workflow/
│       ├── Agent.java                     # Ügynök osztály (lépések kezelése, fájlból betöltés, futtatás)
│       ├── Main.java                      # Belépési pont a futtatható JAR-hoz
│       ├── WorkflowFormatException.java   # Saját ellenőrzött kivétel hibás fájlformátumhoz
│       ├── WorkflowStep.java              # Egy munkafolyamat-lépés modellje és szimulációja
│       ├── AgentTest.java                 # JUnit tesztek az Agent osztályhoz
│       ├── WorkflowStepTest.java          # JUnit tesztek a WorkflowStep osztályhoz
│       └── llm/
│           ├── SchemaType.java            # Támogatott kimeneti típusok (enum)
│           ├── StructuredOutput.java      # Strukturált kimeneti séma tárolása és lekérdezése
│           └── StructuredOutputTest.java  # JUnit tesztek a StructuredOutput osztályhoz
├── agent_CalcHelper.txt                   # Minta workflow fájl (érvényes)
├── agent_CalcHelperDuplicateNames.txt     # Tesztfájl (duplikált lépésnév)
├── agent_CalcHelperMissingHeader.txt      # Tesztfájl (hiányzó fejléc)
├── calculator.agent                       # Minta workflow fájl
└── study-coach.agent                      # Minta workflow fájl
```

---

## Gyors kipróbálás (Futtatható JAR)

A projekt kipróbálásához nincs szükség fejlesztőkörnyezetre, csak telepített **Java futtatókörnyezetre (JDK/JRE)**.

1. Töltsd le a legfrissebb **`AgenticWorkflow.jar`** fájlt a jobb oldali **Releases** menüből.
2. Indítsd el parancssorból:

**Futtatás beépített minta ügynökkel:**
```bash
java -jar AgenticWorkflow.jar
```

**Futtatás külső workflow fájllal:**
```bash
java -jar AgenticWorkflow.jar calculator.agent
```

---

## Fordítás forráskódból

Ha saját magad szeretnéd lefordítani a projektet és elkészíteni a futtatható `.jar` fájlt:

```bash
mkdir build_jar
javac -d build_jar agentic/workflow/llm/SchemaType.java agentic/workflow/llm/StructuredOutput.java agentic/workflow/WorkflowFormatException.java agentic/workflow/WorkflowStep.java agentic/workflow/Agent.java agentic/workflow/Main.java
jar cfe AgenticWorkflow.jar agentic.workflow.Main -C build_jar .
```

---

## Workflow fájlformátum

Az `Agent.loadAgent(String filename)` metódus az alábbi felépítésű szöveges fájlokat várja:

```text
AGENT: Calculator Helper
STEP
NAME: ParseInput
PROMPT: Alakitsd at a bemenetet szamma
SYSTEMPROMPT: Csak egesz szamot adj vissza
OUTPUT: INT
ENDSTEP
```

**Validációs szabályok:**
* A fájlnak az `AGENT: <név>` fejléccel kell kezdődnie (üres sorok megengedettek előtte).
* Minden lépésnek a `STEP` kulcsszóval kell kezdődnie és az `ENDSTEP` kulcsszóval kell zárulnia.
* Nem szerepelhet két azonos nevű lépés ugyanabban az ügynökben.
* Az `OUTPUT:` mező csak a `SchemaType` enum valamelyik érvényes értékét tartalmazhatja.

---

## Tesztek

A repó tartalmazza a főbb osztályokhoz tartozó JUnit teszteket (`AgentTest.java`, `WorkflowStepTest.java`, `StructuredOutputTest.java`), amelyek lefedik:
* a lépések hozzáadását és számlálását,
* a duplikált lépésnevek elutasítását,
* a név szerinti keresést (meglévő és hiányzó lépés esetén),
* a sikeres és hibás workflow fájlok betöltését,
* valamint a `StructuredOutput` műveleteit.
