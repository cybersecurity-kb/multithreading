package task3;

public record Order(int orderId, String shoeType, int quantity) {

    @Override
    public String toString() {
        return "Order{id=" + orderId +
                ", type='" + shoeType + '\'' +
                ", qty=" + quantity + '}';
    }
}