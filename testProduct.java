package example;
import java.util.ArrayList;
public class testProduct {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("Notebook", 60.0));
        products.add(new Product("Headphones", 250.0));
        products.add(new Product("Mouse", 80.0));
        
        for(Product product : products){
            if(product.getPrice() < 100.0){
                double updatedPrice = product.getPrice() * 1.15;
                product.setPrice(updatedPrice);
            }
            
        }
        for(Product product : products){
            System.out.println(product);
        }
        
        
        
        
        
    }
    
    
    
}
