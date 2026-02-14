import java.util.concurrent.*;
import java.time.LocalTime;

/**
 * A simple task representing a report being generated.
 */
class ReportTask implements Runnable {
    private final int taskId;

    public ReportTask(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public void run() {
        try {
            String threadName = Thread.currentThread().getName();
            System.out.println("[START] Task " + taskId + " being handled by " + threadName + " at " + LocalTime.now());

            // Simulate work (8. Real-world use case: Generating a PDF/Report)
            Thread.sleep(1500);

            // 7. Handle failures (Example)
            if (taskId == 3) throw new RuntimeException("Simulated error in Task 3");

            System.out.println("[FINISH] Task " + taskId + " completed by " + threadName);
        } catch (InterruptedException e) {
            System.err.println("Task " + taskId + " was interrupted.");
        } catch (Exception e) {
            System.err.println("[ERROR] Task " + taskId + " failed: " + e.getMessage());
        }
    }
}

public class TaskSchedulerDemo {
    public static void main(String[] args) {
        int totalTasks = 6;

        // 2. Create a fixed thread pool of 3 threads
        // This means only 3 tasks can run at a time; others wait in a queue.
        ExecutorService executor = Executors.newFixedThreadPool(3);

        System.out.println("--- Submitting " + totalTasks + " tasks to the pool ---");

        // 3. Submit multiple tasks
        for (int i = 1; i <= totalTasks; i++) {
            executor.submit(new ReportTask(i));
        }

        // 5. Gracefully shut down executor
        // shutdown() stops accepting new tasks but finishes existing ones.
        executor.shutdown();

        try {
            // 4. Monitor task execution - Wait for tasks to finish
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                executor.shutdownNow(); // Force stop if it takes too long
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
        }

        System.out.println("\n--- All tasks processed. Executor shut down. ---");

        // 6. Performance Comparison Log
        printPerformanceComparison();
    }

    private static void printPerformanceComparison() {
        System.out.println("\n=== Performance Comparison: Manual Threads vs Executor ===");
        System.out.println("1. Resource Overhead: Manual threads create new OS threads (heavy). Executor reuses idle threads (light).");
        System.out.println("2. Management: Manual threads require join() and manual cleanup. Executor handles the lifecycle automatically.");
        System.out.println("3. Safety: Too many manual threads = OutOfMemoryError. Executor queues extra tasks safely.");
    }
}