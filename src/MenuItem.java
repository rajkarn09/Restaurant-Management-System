import java.math.BigDecimal;

public class MenuItem {
    private final String name;
    private final BigDecimal price;

    public MenuItem(String name, BigDecimal price) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "Item name cannot be empty."
            );
        }

        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException(
                "Price cannot be negative."
            );
        }

        if (price.scale() > 2) {
            throw new IllegalArgumentException(
                "Price cannot have more than two decimal places."
            );
        }

        this.name = name.trim();
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }
}