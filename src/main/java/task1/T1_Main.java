package task1;

/**
 * Главный класс задачи №1.
 * Создаёт два потока и запускает их асинхронно через start().
 *
 * Важно: вызываем именно start(), а не run()!
 * - start() — создаёт новый поток ОС и вызывает run() в нём.
 * - run()   — просто вызов метода в текущем потоке (без многопоточности).
 */
public class T1_Main {

    public static void main(String[] args) {
        System.out.println("1: Создание потоков \n");

        // 1. Первый поток — через наследование Thread
        Thread evenThread = new EvenThread();
        evenThread.setName("EvenThread");

        // 2. Второй поток — через Runnable
        Thread oddThread = new Thread(new OddRunnable());
        oddThread.setName("OddThread");

        // Запускаем потоки последовательно
        // оба потока выполняются асинхронно
        evenThread.start();
        oddThread.start();

        // Ждём завершения обоих потоков
        try {
            evenThread.join(); // блокирует main, пока evenThread не завершится
            oddThread.join();  // блокирует main, пока oddThread не завершится
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Главный поток был прерван.");
        }

        System.out.println("\n=== Оба потока завершены. Программа окончена. ===");
    }
}