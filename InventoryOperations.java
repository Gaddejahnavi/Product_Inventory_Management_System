package Product_Inventory_Management_System;

public interface InventoryOperations {
        void displayProductName();
        int countTotalProduct();
        int sumOfTotalStock();
        Product maxPrice();
        Product minPrice();
        Product[] abovePrice(double price);
        void hasLowStock();
        Product[] inStock();
        Product[] outOfStock();
}
