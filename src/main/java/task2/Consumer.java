package task2;

public class Consumer implements Runnable {

    private final ShoeWarehouse warehouse;
    private final int ordersToProcess; // обычно 5

    public Consumer(ShoeWarehouse warehouse, int ordersToProcess) {
        this.warehouse = warehouse;
        this.ordersToProcess = ordersToProcess;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println("[" + threadName + "] Consumer запущен. " +
                "Обработает " + ordersToProcess + " заказов.\n");

        int processed = 0;

        while (processed < ordersToProcess) {
            // Извлекаем заказ со склада
            Order order = warehouse.fulfillOrder();

            if (order != null) {
                processed++;
                System.out.println("[" + threadName + "]  Обработал заказ #" +
                        processed + "/" + ordersToProcess + ": " + order);

                // Имитация времени обработки
                try {
                    Thread.sleep(300); // 300 мс на обработку
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("[" + threadName + "] Consumer прерван.");
                    return;
                }
            }
        }

        System.out.println("[" + threadName + "] Consumer обработал все " +
                ordersToProcess + " заказов. Завершён.");
    }
}