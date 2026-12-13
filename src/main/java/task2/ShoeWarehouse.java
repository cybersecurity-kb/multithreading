package task2;

import java.util.LinkedList;
import java.util.List;

/**
 * ShoeWarehouse — склад заказов, реализующий паттерн Producer-Consumer.
 *
 * Ключевые моменты:
 * 1. Все методы, работающие с очередью, синхронизированы (synchronized).
 * 2. Используем wait() / notifyAll() для координации потоков.
 * 3. Проверка условия в цикле while (не if!) — защита от ложных пробуждений.
 * 4. FIFO-подход: LinkedList с addLast() / removeFirst().
 */
public class ShoeWarehouse {

    /** Максимальная вместимость склада (очереди заказов). */
    private static final int CAPACITY = 10;

    /**
     * Публичное статическое поле — список доступных типов товаров.
     * По требованию задания должно быть public static.
     */
    public static final List<String> SHOE_TYPES = List.of(
            "Nike", "Adidas", "Puma", "Reebok", "New Balance"
    );

    /**
     * Приватный список заказов — наша очередь.
     * LinkedList удобен для FIFO: добавляем в конец, забираем с начала.
     */
    private final LinkedList<Order> orders = new LinkedList<>();

    /**
     * receiveOrder() — вызывается Producer.
     * Добавляет заказ в очередь. Если очередь полна — ждёт (wait()).
     *
     * synchronized — захватывает монитор объекта this.
     * Все потоки, вызывающие этот метод, блокируются на одном мониторе,
     * что гарантирует потокобезопасность.
     */
    public synchronized void receiveOrder(Order order) {
        String threadName = Thread.currentThread().getName();

        // Цикл while (не if!) — защита от ложных пробуждений (spurious wakeup).
        // После notifyAll() поток просыпается, но условие могло измениться,
        // поэтому проверяем его заново.
        while (orders.size() >= CAPACITY) {
            System.out.println("[" + threadName + "] Склад полон (" +
                    orders.size() + "/" + CAPACITY + "). Ждём...");
            try {
                wait(); // освобождаем монитор и засыпаем
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("[" + threadName + "] Producer прерван.");
                return;
            }
        }

        // Добавляем заказ в конец очереди (FIFO)
        orders.addLast(order);
        System.out.println("[" + threadName + "]  Заказ принят: " +
                order + " (на складе: " + orders.size() + ")");

        // Уведомляем всех ждущих потоков, что появился заказ
        notifyAll();
    }

    public synchronized Order fulfillOrder() {
        String threadName = Thread.currentThread().getName();

        // Ждём пока очередь не станет пустой
        while (orders.isEmpty()) {
            System.out.println("[" + threadName + "] Склад пуст. Ждём заказы...");
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("[" + threadName + "] Consumer прерван.");
                return null;
            }
        }

        // Извлекаем первый заказ
        Order order = orders.removeFirst();
        System.out.println("[" + threadName + "]  Заказ обработан: " +
                order + " (осталось: " + orders.size() + ")");

        // Уведомляем Producer что освободилось место
        notifyAll();

        return order;
    }

    /** Геттер для получения текущего размера очереди (для отладки). */
    public synchronized int getQueueSize() {
        return orders.size();
    }
}