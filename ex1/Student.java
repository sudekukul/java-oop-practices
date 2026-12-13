package example;

public class Student {
    private String name;
    private int id;
    private double average;
    private static int noOfObjects;
    
    public Student(){
        this(" ",0.0);
        
    }
    public Student(String name, double average){
        this.name = name;
        this.average = average;
        this.id = ++noOfObjects;
    }

    
    public String getName() {
        return name;
    }

    
    public void setName(String name) {
        this.name = name;
    }

    
    public int getId() {
        return id;
    }

   
    public double getAverage() {
        return average;
    }

   
    public void setAverage(double average) {
        this.average = average;
    }

    
    public static int getNoOfObjects() {
        return noOfObjects;
    }
    @Override
    public String toString(){
        return "Name: "+name+" Average: "+average+" ID: "+id;
    }
    
    
    
}
