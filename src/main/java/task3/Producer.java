package task3;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Producer implements Runnable {

    private final ShoeWarehouse warehouse;
    private final int orderCount;
    private final Random random = new Random();

    private final ExecutorService senderPool;

    public Producer(ShoeWarehouse warehouse, int orderCount) {
        this.warehouse = warehouse;
        this.orderCount = orderCount;
        this.senderPool = Executors.newSingleThreadExecutor();
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println("[" + threadName + "] Producer запущен. " +
                "Будет создано " + orderCount + " заказов.\n");

        for (int i = 1; i <= orderCount; i++) {
            final int orderId = i;

            String shoeType = ShoeWarehouse.SHOE_TYPES.get(
                    random.nextInt(ShoeWarehouse.SHOE_TYPES.size())
            );
            int quantity = random.nextInt(5) + 1;
            Order order = new Order(orderId, shoeType, quantity);

            // Отправляем задачу на добавление заказа в пул
            senderPool.submit(() -> warehouse.receiveOrder(order));

            try {
                Thread.sleep(random.nextInt(150) + 30);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        // Завершаем пул отправителя после создания всех заказов
        senderPool.shutdown();
        try {
            senderPool.awaitTermination(5, java.util.concurrent.TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            senderPool.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("[" + threadName + "] Producer завершил создание " +
                orderCount + " заказов.");
    }
}