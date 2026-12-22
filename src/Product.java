public class Product {
    private int id;
    private String name;
    private String category;
    private double price;
    private static int idGenerator = 1;

    public Product() {
        this.id = idGenerator++;
    }

    public Product(String name, String category, double price) {
        this.id = idGenerator++;
        setName(name);
        setCategory(category);
        setPrice(price);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Category: " + category + ", Price: " + price;
    }
}