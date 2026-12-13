package ex2;
import java.util.ArrayList;
import java.util.Arrays;
public class TestDevice {
    public static void main(String[] args) {
        String[] l_features = {"Backlit Keyboard", "Thunderbolt", "SSD"};
        Laptop l1 = new Laptop("Asus",3200.0,l_features, 16);
        Laptop l2 = new Laptop("Lenovo",28500.0,l_features, 16);
        
        System.out.println("Are Ram sizes same?: "+ l1.equals(l2));
        System.out.println("Compare prices: "+ l1.comparePrice(l2));
        
        String[] s_features = {"5G", "OLED", "NFC"};
        SmartPhone s1 = new SmartPhone("Samsung", 40000.0, s_features, 50.0);
        
        System.out.println("Discounted price of Samsung: " + s1.calculateDisPrice(2500.0));

        ArrayList<Device> inventory = new ArrayList<>();
        for(int i = 0; i<6; i++){
            int rand = (int) (Math.random() * 2);
            if(rand == 0){
                inventory.add(new Laptop("HP_" + i, 26000.0 + (i * 1500), l_features, 16));            
            } else {
                inventory.add(new SmartPhone("Xiaomi_" + i, 22000.0 + (i * 2000), s_features, 108.0));
            }
        }
        int c1=0;
        int c2=0;
        Device mostExpensive = inventory.get(0);
        for(Device d : inventory){
            System.out.println(d.toString());
        if(d instanceof Laptop)
            c1++;
        else if( d instanceof SmartPhone)
            c2++;
        if(d.price > mostExpensive.price)
            mostExpensive = d;
        }
        System.out.println("Total Laptops: " + c1);
        System.out.println("Total SmartPhones: " + c2);
        System.out.println("Most Expensive Device: " + mostExpensive.brand + " - " + mostExpensive.price + " TL");

        
        
        
    }
    
}
