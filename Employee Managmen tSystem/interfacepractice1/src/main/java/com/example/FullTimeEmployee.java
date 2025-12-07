package com.example;

public class FullTimeEmployee extends Employee {

    private double monthlySalary;

    public Employee (int id,String name , int monthlySalary){
        super(id , name);
        this.monthlySalary = monthlySalary;
    }

    @Override

    public void calculateSalary() {
        return monthlySalary;


    }
    
}
