package src.com.java8;
public class Employee{
    public String getName() {
        return name;
    }
    public Employee(String name){
        this.name = name;
    }
    public void setName(String name) {
        this.name = name;
    }

    private String name;
    private String lastName;

}