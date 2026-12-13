package ex2;

public class Device {
    protected String brand;
    protected double price;
    protected String[] features;
    
    public Device(String brand, double price, String[] features){
        this.brand = brand;
        this.features = features;
        this.price = price;
    }
    @Override
    public String toString(){
        return "Brand: "+brand+" Price: "+price;
    }
    public boolean equals(Device d){
        return this.brand.equals(d.brand);
    }
    public int comparePrice(Device d){
        if(this.price > d.price)
            return 1;
        else if (this.price < d.price)
            return -1;
        else
            return 0;
    }
    public double calculateDisPrice(){
        return price * 0.90;
    }
}
