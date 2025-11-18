import java.io.Serializable;

public class Product implements Serializable {
    private static final int NAME_LEN = 35;
    private static final int DESC_LEN = 75;
    private static final int ID_LEN = 6;

    private String name;
    private String description;
    private String id;
    private double cost;

    public Product(String name, String description, String id, double cost) {
        this.name = name;
        this.description = description;
        this.id = id;
        this.cost = cost;
    }

    private String padString(String s, int length) {
        if (s.length() > length) {
            return s.substring(0, length);
        }
        return String.format("%-" + length + "s", s);
    }

    public String toFixedRecord() {
        return padString(name, NAME_LEN) +
                padString(description, DESC_LEN) +
                padString(id, ID_LEN) +
                String.format("%-10.2f", cost);
    }

    public String getName() { return name.trim(); }
    public String getDescription() { return description.trim(); }
    public String getId() { return id.trim(); }
    public double getCost() { return cost; }

    @Override
    public String toString() {
        return "Product [ID=" + id.trim() + ", Name=" + name.trim() +
                ", Desc=" + description.trim() + ", Cost=" + cost + "]";
    }
}