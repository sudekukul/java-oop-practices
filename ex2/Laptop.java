package ex2;

public class Laptop extends Device{
    private int ramSize;
    
    public Laptop(String brand, double price, String[] features, int ramSize){
        super(brand,price,features);
        this.ramSize = ramSize;
    }
    
    @Override
    public String toString(){
       return super.toString() + " | RAM: " + getRamSize() + " GB";
    }
    
    public boolean equals(Laptop l){
        return this.getRamSize() == l.getRamSize();
    }

    public int getRamSize() {
        return ramSize;
    }
    
    
}
