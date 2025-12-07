package com.example;

public abstract class Employee {

    protected String name;
    protected int id;
     
    public Enmployee(String name , int id){
        this.name = name;
        this.id = id;

    }

    public void displyInfo(){
        System.out.println("Employee name : " + name);
        System.out.println("Employee ID : " + id);

    }
    public abstract  double calculateSalary();
    
}
