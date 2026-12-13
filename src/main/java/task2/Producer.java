package task2;
import java.util.Random;

public class Producer implements Runnable {

    private final ShoeWarehouse warehouse;
    private final int orderCount; // сколько заказов создать (должно быть кратно 5)
    private final Random random = new Random();

    public Producer(ShoeWarehouse warehouse, int orderCount) {
        this.warehouse = warehouse;
        this.orderCount = orderCount;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println("[" + threadName + "] Producer запущен. " +
                "Будет создано " + orderCount + " заказов.\n");

        for (int i = 1; i <= orderCount; i++) {
            // Случайный тип обуви из списка доступных
            String shoeType = ShoeWarehouse.SHOE_TYPES.get(
                    random.nextInt(ShoeWarehouse.SHOE_TYPES.size())
            );

            // Случайное количество от 1 до 5 пар
            int quantity = random.nextInt(5) + 1;

            Order order = new Order(i, shoeType, quantity);

            // Отправляем заказ на склад
            warehouse.receiveOrder(order);

            // Имитация времени на создание заказа
            try {
                Thread.sleep(random.nextInt(200) + 50); // 50–250 мс
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("[" + threadName + "] Producer прерван.");
                return;
            }
        }

        System.out.println("[" + threadName + "] Producer завершил создание " +
                orderCount + " заказов.");
    }
}