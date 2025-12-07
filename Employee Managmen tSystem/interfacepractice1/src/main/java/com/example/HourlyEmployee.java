package com.example;

public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private int hoursWorked;

    public HourlyEmployee(int id , String name , int hoursWorked , double hourlyRate){
        super(name , id);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary(){
        return hourlyRate*hoursWorked;
    }
    
}
