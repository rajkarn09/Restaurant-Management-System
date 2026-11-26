import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Order {

    public enum Status {
        PENDING("Pending"),
        PREPARING("Preparing"),
        READY("Ready"),
        COMPLETED("Completed");

        private final String label;

        Status(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private final int orderNumber;
    private final Map<MenuItem, Integer> items = new LinkedHashMap<>();
    private Status status = Status.PENDING;

    public Order(int orderNumber) {
        if (orderNumber <= 0) {
            throw new IllegalArgumentException(
                "Order number must be positive."
            );
        }

        this.orderNumber = orderNumber;
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public void addItem(MenuItem item, int quantity) {
        if (item == null) {
            throw new IllegalArgumentException(
                "Food item cannot be null."
            );
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be greater than zero."
            );
        }

        int existingQuantity = items.getOrDefault(item, 0);

        if (quantity > Integer.MAX_VALUE - existingQuantity) {
            throw new IllegalArgumentException(
                "Total quantity exceeds the supported limit."
            );
        }

        items.put(item, existingQuantity + quantity);
    }

    public Map<MenuItem, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public BigDecimal calculateTotal() {
        BigDecimal total = BigDecimal.ZERO;

        for (Map.Entry<MenuItem, Integer> entry : items.entrySet()) {
            BigDecimal lineTotal = entry.getKey().getPrice()
                .multiply(BigDecimal.valueOf(entry.getValue()));

            total = total.add(lineTotal);
        }

        return total;
    }

    public Status getStatus() {
        return status;
    }

    public void updateStatus(Status newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException(
                "Order status cannot be null."
            );
        }

        status = newStatus;
    }
}