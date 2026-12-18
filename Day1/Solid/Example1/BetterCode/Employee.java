
/**
 * This will single Responsibilty Principle 
 * 
 * We have segregated the classes in a way such that their is one core responsibility every class has,
 * Hence there is only one reason to change a class 
 * 
 * */ 

public class Employee {

    private int id; //Employee id
    private String name; //Employee Name
    private String address; //Employee address
    
    Employee(int id,String name,String address){
        this.id = id;
        this.name = name;
        this.address = address;
    }
    
    public int getEmployeeId(){
        return this.id
    }

    public int getEmployeeName(){
        return this.name
    }

    public int getEmployeeAddress(){
        return this.address
    }

    public void SetEmployeeAddress(String address){
        this.address = address
    }

    public void SetEmployeeAddress(String name){
        this.name = name
    }
}
