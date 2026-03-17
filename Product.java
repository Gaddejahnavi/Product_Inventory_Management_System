package Product_Inventory_Management_System;

public class Product {
    private int id;
    private String name;
    private  String category;
    private double price;
    private double quantity;
    private String brand;
    private double rating;
    private static int count=0;
    Product( String name, String category, double price,double quantity,String brand, double rating){
        this.id=++count;
        this.name=name;
        this.category=category;
        this.price=price;
        this.quantity=quantity;
        this.brand=brand;
        this.rating=rating;
//        count++;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public double getQuantity() {
        return quantity;
    }

    public String getBrand() {
        return brand;
    }

    public double getRating() {
        return rating;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public static int getCount(){
        return count;
    }

    public static void main(String[] args) {
        Product[] products = {
                new Product( "Laptop", "Electronics", 1200, 10, "Dell", 4.5),
                new Product( "Phone", "Electronics", 800, 0, "Samsung", 4.7),
                new Product( "Book", "Stationery", 30, 3, "Penguin", 4.2),
                new Product( "Pen", "Stationery", 5, 100, "Reynolds", 4.0)
        };

        InventoryManagement manager = new InventoryManagement(products);
        System.out.println("Diplay the product names: ");
        manager.displayProductName();
        System.out.println("Total Products: " + manager.countTotalProduct());
        System.out.println("Total Stock: " + manager.sumOfTotalStock());
        System.out.println("Max Price Product: " + manager.maxPrice().getName());
        System.out.println("Min Price Product: " + manager.minPrice().getName());
        System.out.println();
        manager.hasLowStock();
        System.out.println();
        System.out.println("Products Above 500:");
        for (Product p : manager.abovePrice(500)) {
            System.out.println(p.getName());
        }
        System.out.println();
        System.out.println("In Stock Products:");
        for (Product p : manager.inStock()) {
            System.out.println(p.getName());
        }
        System.out.println();
        System.out.println("Out of Stock Products:");
        for (Product p : manager.outOfStock()) {
            System.out.println(p.getName());
        }
        System.out.println();
        manager.Report(products);
    }


}
