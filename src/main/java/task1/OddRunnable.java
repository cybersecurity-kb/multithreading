package task1;

public class OddRunnable implements Runnable {

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();

        System.out.println("[" + threadName + "] Поток нечётных чисел запущен.");

        for (int i = 1; i <= 5; i++) {
            int oddNumber = 2 * i - 1; // 1, 3, 5, 7, 9
            System.out.println("[" + threadName + "] Нечётное число: " + oddNumber);

            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("[" + threadName + "] Поток был прерван.");
                break;
            }
        }

        System.out.println("[" + threadName + "] Поток нечётных чисел завершён.");
    }
}