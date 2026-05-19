package com.calculator;

import java.util.Scanner;

public class Calculator {
	
	public void runcalculator()
	{
		while(true)
		{
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter first number");
		double x=sc.nextDouble();
		
		System.out.println("Enter second number");
	    double y=sc.nextDouble();
	    
	    System.out.println("Choose operation: +  -  *  /");
        System.out.print("Enter operator: ");
        char operator = sc.next().charAt(0);

        switch(operator)
        {
        case '+':
        	System.out.print(add(x,y));
        	break;
        	
        case '-':
        	System.out.print(substract(x,y));
        	break;
        	
        case '*':
        	System.out.print(multiply(x,y));
        	break;
        	
        case '/':
        	System.out.print(divide(x,y));
        	break;
        	
        	default:
        		System.out.print("Invalid operator");
            break;
        }
        System.out.println();
	}
	}
	public double add(double x, double y) {
		return x+y;
	}
	public double substract(double x, double y) {
		return x-y;
	}
	public double multiply(double x, double y) {
		return x*y;
	}
	public double divide(double x, double y) {
		return x/y;
	}

}
