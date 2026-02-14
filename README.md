# Task 16: Executor Framework Task Scheduler

This project demonstrates the transition from manual thread management to the **Java Executor Framework**. It uses a thread pool to handle concurrent tasks efficiently.

## 🚀 Key Benefits
* **Thread Reuse:** Instead of destroying and recreating threads, the pool keeps worker threads alive, significantly reducing latency.
* **Controlled Concurrency:** By using `newFixedThreadPool(3)`, we ensure that our system never attempts to process more than 3 heavy reports at once, protecting CPU and Memory.
* **Graceful Shutdown:** Ensures that even if the application stops, the threads are cleaned up properly using the `shutdown()` lifecycle.

## 🛠️ Implementation Details
- **Fixed Thread Pool:** Limits resource consumption.
- **Runnable Tasks:** Encapsulates the logic of report generation.
- **Error Handling:** Catch-blocks within the `run()` method ensure that one failing task doesn't crash the entire thread pool.

## 📊 Comparison Table
| Feature | Manual Threads (`new Thread()`) | ExecutorService |
| :--- | :--- | :--- |
| **Creation Cost** | High (Every time) | Low (Threads are recycled) |
| **Scaling** | Uncontrolled (Risk of OOM) | Controlled (Fixed/Cached limits) |
| **API** | Primitive | Sophisticated (Future, Callable, etc.) |
