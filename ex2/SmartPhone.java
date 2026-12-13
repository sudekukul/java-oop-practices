package ex2;

public class SmartPhone extends Device{
    protected double cameraMP;
    
    public SmartPhone(String brand, double price, String[] features, double cameraMP){
        super(brand, price, features);
        this.cameraMP = cameraMP;
    }
    @Override
    public String toString(){
        return super.toString()+" | Camera: " + cameraMP + " MP";
    }
    public double calculateDisPrice(double extraDis){
    return (price * 0.85) - extraDis;
    }
    
    
}
