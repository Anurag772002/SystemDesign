/**
 * This class is Doing Too Many Things
 * So we have too many Reason to change the same piece of code
 * Because the above class we will to many thing we have to many reasons to chnage the code which violates
 * the single responsibilty Principle
 * Single Responsiblity Principle states that , there is only one and one reason to change the code 
 */

class Employee{
    private int id; //Employee id
    private String name; //Employee Name
    private String address; //Employee address
    
    Employee(int id,String name,String address){
        this.id = id;
        this.name = name;
        this.address = address;
    }

    //Member Function 
    /**
     * Whats the Problem ?
     * If Report Format Changes we might have to change the Function 
     */
    public void PrintPerforamceReport(){
        //Code to Print Performance Report
        System.out.println("Performance Report Employee" + this.name);
    }

    /**
     * Whats the Problem ?
     * If Taxation changes we might have to change the logic in Compute salary
    */
    public double ComputeSalary(){
        //Code to Compute Salary
        return 1000.0; 
    }
    
    /**
     * Whats the Problem ?
     * If Data storage requirements change we might need to update the Function 
     */
    public void UpdateEmployeeData(){
        //Code to Update Employee Data
        System.out.println("Employee Data Updated Successfully");
    }

    public void FetchEmployeeDetails(){
        System.out.println("Fetch Employee Details");
    }
}