package basics;

import java.util.Scanner;

public class Calculator {
    private int num1;
    private int num2;

    static {
        System.out.println("Class is loaded");
    }

    {
        System.out.println("object ");
    }
    public  Calculator(){

    }
    public Calculator(int num1,int num2){
        this.num1 = num1;
        this.num2 = num2;
    }
    public  int getNum1(){
        return num1;
    }
    public  void setNum1(int num1){
        this.num1 = num1;
    }
    public int getNum2(){
        return num2;
    }
    public void setNum2(){
        this.num2 = num2;
    }
    //four type of method
    public void displaycalculator(){
        System.out.println("Simple Calculator for performing Curd Operation");
    }
    public void substraction(int a,int b){
        System.out.println("Substraction = " + (a-b));
    }
    public int multiplication(){
        return num1 * num2;
    }
    public int addition(int a,int b){
        return a+b;
    }
    //static
    public static  double division(int a,int b){
        return (double)a/b;
    }

    @Override
    public String toString() {
        return "Calculator{" +
                "num1=" + num1 +
                ", num2=" + num2 +
                '}';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First  Number :");
        int num1 = sc.nextInt();
        System.out.println("Enter Second Number :");
        int num2 = sc.nextInt();
        Calculator calc = new Calculator(num1,num2);
        calc.displaycalculator();
        System.out.println("\n 1.Addtion");
        System.out.println("2.Substraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");
        System.out.println("\nEnter Choice");
        int choice = sc.nextInt();
        switch (choice){
            case 1:
                System.out.println("Addition  = " + calc.addition(num1,num2));
                break;
            case 2:
                calc.substraction(num1,num2);
                break;
            case 3:
                System.out.println("Multiplication  = " + calc.multiplication());
                break;
            case 4:
                System.out.println("Division  = " + Calculator.division(num1,num2));
                break;
            default:
                System.out.println("Invalid Choice");

        }
        sc.close();
    }
}
