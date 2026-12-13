package task3;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Главный класс задачи №3.
 *
 * Используем два ExecutorService:
 *   1. senderPool (внутри Producer) — newSingleThreadExecutor() для отправки заказов.
 *   2. processingPool (внутри ShoeWarehouse) — newFixedThreadPool(4) для обработки.
 *
 * Также создаём внешний пул для запуска Producer и Consumer потоков.
 *
 * После обработки всех заказов корректно завершаем все пулы.
 */
public class Task3Main {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("3: ExecutorService\n");

        // Создаём склад с пулом из 4 потоков для обработки
        ShoeWarehouse warehouse = new ShoeWarehouse(4);

        // Параметры
        int ordersPerConsumer = 5;
        int numConsumers = 3;
        int totalOrders = ordersPerConsumer * numConsumers;

        System.out.println("Параметры:");
        System.out.println("  Всего заказов: " + totalOrders);
        System.out.println("  Потребителей:  " + numConsumers);
        System.out.println("  Пул обработки: 4 потока (fixed)");
        System.out.println();

        // Внешний пул для запуска Producer и Consumer
        ExecutorService mainPool = Executors.newFixedThreadPool(1 + numConsumers);

        // Отправляем Producer в пул
        mainPool.submit(new Producer(warehouse, totalOrders));

        // Отправляем Consumer в пул
        for (int i = 0; i < numConsumers; i++) {
            final int consumerId = i + 1;
            mainPool.submit(new Consumer(warehouse, ordersPerConsumer));
        }

        mainPool.shutdown();
        boolean finished = mainPool.awaitTermination(60, TimeUnit.SECONDS);

        if (finished) {
            System.out.println("\n Все Producer/Consumer завершены.");
        } else {
            System.out.println("\n Таймаут ожидания Producer/Consumer.");
            mainPool.shutdownNow();
        }

        Thread.sleep(2000);
        warehouse.shutdown();

        System.out.println("\n Программа завершена. Остаток на складе: " +
                warehouse.getQueueSize() + " ");
    }
}