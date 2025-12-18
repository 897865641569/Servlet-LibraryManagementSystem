package com.model;

public class Employee {
    private int UniqId;
    private String Name;
    private String Dept;
    private double Salary;
    
    public Employee() {
    	
    }
    
    public Employee(int UniqId,String Name, String Dept,double Salary) {
    	 this.UniqId = UniqId;
    	 this.Name=Name;
    	 this.Dept=Dept;
    	 this.Salary=Salary;
    	 }
    
    public void setUniqId(int UniqId) {
    	 this.UniqId =UniqId;
    }
    public int getUniqId() {
    	 return UniqId;
    }
    public void setName(String Name) {
    	 this.Name= Name;
    }
    public String getName() {
    	 return Name;
    }
    
    public void setDept(String Dept) {
    	 this.Dept=Dept;
    }
    public String getDept() {
    	 return Dept;
    }
    public void setSalary(double Salary) {
    	this.Salary=Salary;
    }
    public double getSalary() { 
    	return Salary;
    }
    @Override
    public String toString() {
    	 return "Employee[UniqId=" + UniqId + "Name" + Name + "Dept" + Dept + "Salary" + Salary +"]";
    	 
    }
}
