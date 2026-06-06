import java.util.Scanner

class BankersAlgorithm(
    private val numProcesses: Int,
    private val numResources: Int,
    private val allocation: Array<IntArray>,
    private val max: Array<IntArray>,
    private var available: IntArray
) {
    private val need = Array(numProcesses) { IntArray(numResources) }

    init {
        // Calculate Need Matrix: Need = Max - Allocation
        for (i in 0 until numProcesses) {
            for (j in 0 until numResources) {
                need[i][j] = max[i][j] - allocation[i][j]
            }
        }
    }

    // --- Part A: Check if the system is in a Safe State ---
    fun isSafeState(printSequence: Boolean = true): Boolean {
        // Work is a copy of Available resources
        val work = available.clone()
        val finish = BooleanArray(numProcesses) { false }
        val safeSequence = ArrayList<Int>()

        var count = 0
        while (count < numProcesses) {
            var found = false
            for (p in 0 until numProcesses) {
                if (!finish[p]) {
                    // Check if Need <= Work
                    var canAllocate = true
                    for (j in 0 until numResources) {
                        if (need[p][j] > work[j]) {
                            canAllocate = false
                            break
                        }
                    }

                    if (canAllocate) {
                        // Process can finish, return its resources to Work
                        for (j in 0 until numResources) {
                            work[j] += allocation[p][j]
                        }
                        safeSequence.add(p)
                        finish[p] = true
                        found = true
                        count++
                    }
                }
            }
            // If we couldn't find any process to allocate, system is Unsafe
            if (!found) {
                if (printSequence) println("[UNSAFE] System is NOT in a Safe State! Deadlock implies.")
                return false
            }
        }

        if (printSequence) {
            println("[SAFE] System is in a SAFE State.")
            println("Safe Sequence: ${safeSequence.joinToString(" -> ") { "P$it" }}")
        }
        return true
    }

    // --- Part B: Request Resources for a Process ---
    fun requestResources(pid: Int, request: IntArray) {
        println("\n--- Processing Request for P$pid: ${request.contentToString()} ---")

        // 1. Check if Request <= Need
        for (j in 0 until numResources) {
            if (request[j] > need[pid][j]) {
                println("[ERROR] Process has exceeded its maximum claim.")
                return
            }
        }

        // 2. Check if Request <= Available
        for (j in 0 until numResources) {
            if (request[j] > available[j]) {
                println("[WAIT] Resources are not available right now. P$pid must wait.")
                return
            }
        }

        // 3. Pretend to allocate resources (Provisional Allocation)
        for (j in 0 until numResources) {
            available[j] -= request[j]
            allocation[pid][j] += request[j]
            need[pid][j] -= request[j]
        }

        // 4. Check if the new state is Safe
        if (isSafeState(printSequence = false)) {
            println("[GRANTED] Request Granted! System remains in a Safe State.")
            // State is already updated, so we keep it.
        } else {
            println("[DENIED] Request Denied! Granting this would lead to an Unsafe State.")
            // Rollback changes
            for (j in 0 until numResources) {
                available[j] += request[j]
                allocation[pid][j] -= request[j]
                need[pid][j] += request[j]
            }
        }
    }
}

fun main() {
    val scanner = Scanner(System.`in`)

    println("Hello User! Let's initialize the Banker.")

    // 1. Get Setup Info
    print("Enter number of processes: ")
    val n = scanner.nextInt()

    print("Enter number of resource types: ")
    val m = scanner.nextInt()

    val allocation = Array(n) { IntArray(m) }
    val max = Array(n) { IntArray(m) }
    val available = IntArray(m)

    // 2. Input Allocation Matrix
    println("\nEnter Allocation Matrix ($n x $m):")
    for (i in 0 until n) {
        println("Process P$i Allocation:")
        for (j in 0 until m) {
            allocation[i][j] = scanner.nextInt()
        }
    }

    // 3. Input Max Matrix
    println("\nEnter Max Matrix ($n x $m):")
    for (i in 0 until n) {
        println("Process P$i Max:")
        for (j in 0 until m) {
            max[i][j] = scanner.nextInt()
        }
    }

    // 4. Input Available Resources
    println("\nEnter Available Resources ($m values):")
    for (j in 0 until m) {
        available[j] = scanner.nextInt()
    }

    // Create Banker Object
    val banker = BankersAlgorithm(n, m, allocation, max, available)

    // --- Part A: Initial Safety Check ---
    println("\n--- Part A: Initial Safety Check ---")
    banker.isSafeState()

    // --- Part B: Request Resources ---
    println("\n--- Part B: Resource Request ---")
    print("Do you want to make a request? (yes/no): ")
    val ans = scanner.next()

    if (ans.equals("yes", ignoreCase = true)) {
        print("Enter Process ID (0 to ${n - 1}): ")
        val pid = scanner.nextInt()

        val request = IntArray(m)
        println("Enter request vector for P$pid ($m values): ")
        for (j in 0 until m) {
            request[j] = scanner.nextInt()
        }

        banker.requestResources(pid, request)
    }
}