# 🏦 OS-Bankers-Algorithm

This project contains the implementation of the **Banker's Algorithm** for deadlock avoidance using **Kotlin**.
It simulates resource allocation and safety checks to ensure the system remains in a safe state.

## 📂 Features
- **Safety Algorithm:** Checks if the current system state is safe.
- **Resource Request Algorithm:** Handles process requests and verifies safety before provisional allocation.
- **Rollback Mechanism:** Reverts changes if a request leads to an unsafe state.

---

## 🚀 How to Run

You can run this code easily without installing heavy IDEs.

### Option 1: Kotlin Playground (Recommended) 🌐
1. Open the `.kt` source file and copy the code.
2. Go to [**Kotlin Playground**](https://play.kotlinlang.org/).
3. Paste the code and click **Run**.
4. Enter the system configuration (Allocation, Max, Available) in the console pane.

### Option 2: Local CLI (For advanced users) 💻
If you have the Kotlin compiler installed:
1. Compile: `kotlinc filename.kt -include-runtime -d output.jar`
2. Run: `java -jar output.jar`

*Don't have Kotlin installed? [Download the Compiler here](https://kotlinlang.org/docs/command-line.html).*

---

## 📝 Author
**Student:** Meysam Ahmadi\
**Course:** Operating Systems\
**University:** Azarbaijan Shahid Madani University