import com.csc483.assignment1.search.*;

public class ManualTest {
    public static void main(String[] args) {
        Product p1 = new Product(1, "Laptop", "Electronics", 999.99, 10);
        Product p2 = new Product(2, "Phone", "Electronics", 699.99, 20);
        Product p3 = new Product(3, "Tablet", "Computers", 399.99, 15);
        Product[] products = {p1, p2, p3};
        
        Product found1 = SearchAlgorithms.sequentialSearchById(products, 2);
        System.out.println("Test 1 - Sequential find ID 2: " + (found1 != null ? "PASSED" : "FAILED"));
        
        Product found2 = SearchAlgorithms.sequentialSearchById(products, 99);
        System.out.println("Test 2 - Sequential find ID 99: " + (found2 == null ? "PASSED" : "FAILED"));
        
        java.util.Arrays.sort(products, java.util.Comparator.comparingInt(Product::getProductId));
        
        Product found3 = SearchAlgorithms.binarySearchById(products, 2);
        System.out.println("Test 3 - Binary find ID 2: " + (found3 != null ? "PASSED" : "FAILED"));
        
        Product found4 = SearchAlgorithms.binarySearchById(products, 99);
        System.out.println("Test 4 - Binary find ID 99: " + (found4 == null ? "PASSED" : "FAILED"));
        
        Product found5 = SearchAlgorithms.searchByName(products, "Phone");
        System.out.println("Test 5 - Search by name 'Phone': " + (found5 != null ? "PASSED" : "FAILED"));
        
        System.out.println("\n=== ALL TESTS COMPLETED ===");
    }
}
