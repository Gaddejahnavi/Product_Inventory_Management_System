package Product_Inventory_Management_System;

public class InventoryManagement extends AbstractInventoryReport implements InventoryOperations{
    private Product[] products;

    InventoryManagement(Product[] products) {
        this.products = products;
    }
    public void displayProductName() {
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i].getName());
        }
    }
    public int countTotalProduct() {
        return Product.getCount();
    }
    public int sumOfTotalStock(){
        int sum = 0;
        for (int i = 0; i < products.length; i++) {
            sum += products[i].getQuantity();
        }
        return sum;
    }
    public Product maxPrice(){
        Product max = products[0];
        for (int i = 1; i < products.length; i++) {
            if (products[i].getPrice() > max.getPrice()) {
                max = products[i];
            }
        }
        return max;
    }
 public Product minPrice(){
     Product min = products[0];
     for (int i = 1; i < products.length; i++) {
         if (products[i].getPrice() < min.getPrice()) {
             min = products[i];
         }
     }
     return min;
 }
    public void hasLowStock() {
        System.out.println("Products has low Stock: ");

        for (int i = 0; i < products.length; i++) {
            if (products[i].getQuantity() < 5) {
                System.out.println(products[i].getName());
            }
        }
    }


    public Product[] inStock() {
        int count = 0;
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].getQuantity() > 0) {
                count++;
            }
        }
        Product[] inStock = new Product[count];
        int index = 0;
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].getQuantity() > 0) {
                inStock[index++] = products[i];
            }
        }
        return inStock;
    }
    public Product[] outOfStock() {
        int count = 0;
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].getQuantity() == 0) {
                count++;
            }
        }
        Product[] outOfStock = new Product[count];
        int index = 0;
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].getQuantity() == 0) {
                outOfStock[index++] = products[i];
            }
        }
        return outOfStock;
    }
    public Product[] abovePrice(double price) {
        int count = 0;
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].getPrice() > price) {
                count++;
            }
        }
        Product[] result = new Product[count];
        int index = 0;
        for (int i = 0; i < products.length; i++) {
            if (products[i] != null && products[i].getPrice() > price) {
                result[index++] = products[i];
            }
        }
        return result;
    }
    public void Report(Product[] products) {
        System.out.println("Inventory Report:");
        for (int i = 0; i < products.length; i++) {
            Product p = products[i];
            System.out.println("a00"+p.getId()+ ": " +p.getName() + ": ₹" + p.getPrice() + ", Quantity: " + p.getQuantity()+", Brand: "+ p.getBrand());
        }
    }

}
