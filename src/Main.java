public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        // 1: пустой конструктор + сеттеры
        products[0] = new Product();
        products[0].setName("Mechanical Keyboard");
        products[0].setCategory("Peripherals");
        products[0].setPrice(38500.0);

        products[1] = new Product("USB-C Hub", "Accessories", 19900.0);

        products[2] = new Product();
        products[2].setName("Gaming Mouse");
        products[2].setCategory("Peripherals");
        products[2].setPrice(24000.0);

        // 4: конструктор с параметрами
        products[3] = new Product("Monitor Arm", "Workspace", 31500.0);

        products[4] = new Product("External SSD 1TB", "Storage", 54000.0);

        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i]);
        }
    }
}