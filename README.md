<p align="center">
  <img src="assets/banner.png" alt="GeneLab Banner" width="100%">
</p>

# 🧬 GeneLab — JavaFX Bioinformatics Toolkit

![Java](https://img.shields.io/badge/Java-17+-red?logo=java)
![JavaFX](https://img.shields.io/badge/JavaFX-23-blue?logo=openjdk)
![License](https://img.shields.io/badge/License-MIT-green)
![Build](https://img.shields.io/github/actions/workflow/status/kselionis/GeneLab/ci.yml?label=Build&logo=github)
![Platform](https://img.shields.io/badge/Platform-Windows%20%7C%20macOS%20%7C%20Linux-lightgrey)

> **GeneLab** is a modern desktop bioinformatics toolkit for analysing and visualising genetic sequence data.  
> Built with **JavaFX**, it provides a clean interface for FASTA/FASTQ parsing, GC content, ORF detection and sequence visualisation.

---

## 🧠 Features

✅ Clean, responsive **JavaFX GUI**  
✅ **FASTA / FASTQ** file support  
✅ **Length**, **GC%** and **k-mer count** statistics  
✅ **Open Reading Frame (ORF)** detection across all 6 frames  
✅ ORF visualisation with sequence highlighting  
✅ Extensible service architecture (alignment, plots, export)  

---

## 🧩 Screenshots

| Stats Tab | ORF Finder |
|------------|------------|
| ![Stats](assets/screenshot-stats.png) | ![ORFs](assets/screenshot-orfs.png) |

---

## ⚙️ Requirements

| Dependency | Version |
|-----------|--------|
| **Java JDK** | 17 or newer |
| **Maven** | 3.8+ |
| **JavaFX SDK** | Pulled in by Maven |
| *(Optional)* **WiX Toolset** | Building the Windows `.msi` installer |

---

## 🚀 Run (Development Mode)

```bash
# Clone the project
git clone https://github.com/kselionis/GeneLab.git
cd GeneLab

# Run with Maven
mvn clean javafx:run
```

---

## 🏗️ Build Executable JAR

```bash
mvn clean package -DskipTests
java -jar target/genelab-0.1.0.jar
```

> If you see “JavaFX runtime components are missing”, run it through Maven instead:
> ```bash
> mvn javafx:run
> ```

---

## 💾 Build an MSI Installer (Windows)

Requirements:
- **WiX Toolset** on your PATH  
- **jpackage** (ships with JDK 17+)

```bash
mvn clean javafx:jlink
jpackage --type msi --name "GeneLab" ^
  --input target ^
  --main-jar genelab-0.1.0.jar ^
  --main-class com.konsel.genelab.GeneLabApp ^
  --icon assets/genelab.ico ^
  --app-version 0.1.0 ^
  --win-menu --win-shortcut ^
  --vendor "Konsel Labs"
```

The installer is written to `dist/`.

---

## 📁 Project Structure

```
src/
 ├─ main/java/com/konsel/genelab/
 │   ├─ GeneLabApp.java
 │   ├─ ui/MainView.java
 │   ├─ bio/
 │   │   ├─ StatsService.java
 │   │   ├─ OrfService.java
 │   │   └─ AlignmentService.java
 │   ├─ io/
 │   │   ├─ FastaParser.java
 │   │   └─ FastqParser.java
 │   └─ model/
 │       ├─ SequenceRecord.java
 │       └─ Orf.java
 ├─ main/resources/
 │   ├─ ui/main_view.fxml
 │   ├─ styles.css
 │   └─ assets/genelab.ico
 └─ test/java/... (JUnit 5 tests)
```

---

## 🧪 Run Tests

```bash
mvn test
```

---

## 🧑‍💻 Author

**Konstantinos “Konsel” Selionis**  
📍 Greece  
💼 Informatics student, Ionian University 

🔗 [GitHub @kselionis](https://github.com/kselionis)

---

## ⚖️ License

This project is licensed under the **MIT License**.  
See the [LICENSE](LICENSE) file for details.

---

## 🌟 Star History

[![Star History Chart](https://api.star-history.com/svg?repos=kselionis/GeneLab&type=Date)](https://star-history.com/#kselionis/GeneLab&Date)

---

<p align="center">
  <i>Made with 💙 by Konsel — for science, code, and creativity.</i>
</p>
