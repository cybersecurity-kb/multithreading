package task3;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ShoeWarehouse {

    private static final int CAPACITY = 10;

    public static final List<String> SHOE_TYPES = List.of(
            "Nike", "Adidas", "Puma", "Reebok", "New Balance"
    );

    private final LinkedList<Order> orders = new LinkedList<>();

    private final ExecutorService processingPool;

    public ShoeWarehouse(int poolSize) {
        this.processingPool = Executors.newFixedThreadPool(poolSize);
    }

    /** Конструктор по умолчанию с пулом из 4 потоков. */
    public ShoeWarehouse() {
        this(4);
    }

    public synchronized void receiveOrder(Order order) {
        String threadName = Thread.currentThread().getName();

        while (orders.size() >= CAPACITY) {
            System.out.println("[" + threadName + "] Склад полон. Ждём...");
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        orders.addLast(order);
        System.out.println("[" + threadName + "]  Заказ принят: " + order +
                " (на складе: " + orders.size() + ")");
        notifyAll();
    }

    public synchronized Order fulfillOrder() {
        String threadName = Thread.currentThread().getName();

        while (orders.isEmpty()) {
            System.out.println("[" + threadName + "] Склад пуст. Ждём...");
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return null;
            }
        }

        Order order = orders.removeFirst();
        System.out.println("[" + threadName + "]  Заказ извлечён: " + order +
                " (осталось: " + orders.size() + ")");
        notifyAll();

        return order;
    }

    public void fulfillOrderAsync() {
        processingPool.submit(() -> {
            Order order = fulfillOrder(); // синхронизированный вызов
            if (order != null) {
                String threadName = Thread.currentThread().getName();
                System.out.println("[" + threadName + "] 🏷 Обрабатываю в пуле: " + order);

                // Имитация обработки
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

                System.out.println("[" + threadName + "]  Обработано: " + order);
            }
        });
    }

    public void shutdown() {
        System.out.println("\n Завершаем пул обработки заказов...");
        processingPool.shutdown();
        try {
            // Ждём до 10 секунд завершения всех задач
            if (!processingPool.awaitTermination(10, TimeUnit.SECONDS)) {
                // Если не успели — принудительно завершаем
                processingPool.shutdownNow();
                System.out.println("Пул завершён принудительно.");
            } else {
                System.out.println("Пул завершён корректно.");
            }
        } catch (InterruptedException e) {
            processingPool.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    public synchronized int getQueueSize() {
        return orders.size();
    }
}