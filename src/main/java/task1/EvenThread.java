package task1;

public class EvenThread extends Thread {

    @Override
    public void run() {
        // Получаем имя текущего потока для наглядности вывода
        String threadName = Thread.currentThread().getName();

        System.out.println("[" + threadName + "] Поток чётных чисел запущен.");

        for (int i = 1; i <= 5; i++) {
            int evenNumber = i * 2; // 2, 4, 6, 8, 10
            System.out.println("[" + threadName + "] Чётное число: " + evenNumber);

            try {
                Thread.sleep(100); // пауза 100 мс
            } catch (InterruptedException e) {
                // Если поток прервут — восстановим флаг прерывания
                Thread.currentThread().interrupt();
                System.out.println("[" + threadName + "] Поток был прерван.");
                break;
            }
        }

        System.out.println("[" + threadName + "] Поток чётных чисел завершён.");
    }
}