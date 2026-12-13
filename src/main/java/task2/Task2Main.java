package task2;
public class Task2Main {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("2: Producer-Consumer (склад обуви)\n");

        // Создаём склад
        ShoeWarehouse warehouse = new ShoeWarehouse();

        // Параметры сценария
        int ordersPerConsumer = 5;
        int numConsumers = 3;
        int totalOrders = ordersPerConsumer * numConsumers; // 15

        System.out.println("Параметры:");
        System.out.println("  Всего заказов: " + totalOrders);
        System.out.println("  Потребителей:  " + numConsumers);
        System.out.println("  Заказов на потребителя: " + ordersPerConsumer);
        System.out.println("  Вместимость склада: " + 10);
        System.out.println();

        // Создаём поток Producer
        Thread producerThread = new Thread(
                new Producer(warehouse, totalOrders),
                "Producer-1"
        );

        // Создаём потоки Consumer
        Thread[] consumerThreads = new Thread[numConsumers];
        for (int i = 0; i < numConsumers; i++) {
            consumerThreads[i] = new Thread(
                    new Consumer(warehouse, ordersPerConsumer),
                    "Consumer-" + (i + 1)
            );
        }

        // Запускаем все потоки
        producerThread.start();
        for (Thread ct : consumerThreads) {
            ct.start();
        }

        // Ждём завершения всех потоков
        producerThread.join();
        for (Thread ct : consumerThreads) {
            ct.join();
        }

        System.out.println("\n Все потоки завершены. Склад пуст: " +
                warehouse.getQueueSize() + " заказов.");
    }
}