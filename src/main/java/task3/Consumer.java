package task3;
public class Consumer implements Runnable {

    private final ShoeWarehouse warehouse;
    private final int ordersToProcess;

    public Consumer(ShoeWarehouse warehouse, int ordersToProcess) {
        this.warehouse = warehouse;
        this.ordersToProcess = ordersToProcess;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println("[" + threadName + "] Consumer запущен. " +
                "Запросит " + ordersToProcess + " заказов.\n");

        for (int i = 0; i < ordersToProcess; i++) {
            // Делегируем обработку пулу склада
            warehouse.fulfillOrderAsync();

            // Небольшая пауза между запросами
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("[" + threadName + "] Consumer запросил все " +
                ordersToProcess + " заказов. Завершён.");
    }
}