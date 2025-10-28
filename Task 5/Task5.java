package task5;

import java.util.Scanner;
public class Task5 {
	
	static double GetSmallestNumber (double x,double y,double z) {
		double []num= {x,y,z};
		double smallest =x ;
		for (int i=1; i<=2; i++) {
			if( num [i]<= smallest) {
				smallest =num[i];
			}
		}
		return smallest;
	}
	
	
	static double GetAreaOfTriangle(double x, double y,double z) {
		if (x+y>z&&y+z>x&&x+z>y) {
		double p = (x+y+z)/2 ;double s= p*(p-x)*(p-y)*(p-z) ;  
		 double A =Math.sqrt(s);
		 return A;}
		else {return 0;}
	}
	
	
	static String GetPassword() {
		Scanner input = new Scanner (System.in);
		System.out.println("Enter the password");
		String password = input.nextLine();
		return password;
	}
	
	
	static void CheckPassword(String password) {
		String pattern1 =".{10,2200000}" ;
		boolean x = password.matches(pattern1);
		 password= password.replaceAll("[A-Za-z0-9]","");
		 String pattern2 =".{0}" ;
		 boolean y = password.matches(pattern2);
		 System.out.println(password);
		 if (x&&(!y)) {
				System.out.println("This Password is valid.");}
				else { System.out.println("This password is not valid.");
			}
	}
	
	
	static void  GetInvestementValue(double x, double y, int z) {
		for (int i=1; i<=z;i++) {
			double []r=new double [z];
			r[i-1] = x*Math.pow((1+y/100),i);
			System.out.print("The Investement Value of year no. "+i);System.out.print( "=" + r[i-1]); System.out.println();
		}
		
	}
	
	
	public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		System.out.println("Problem 1 :");
		System.out.println("Enter the three numbers");
		double x = input.nextDouble();
		double y = input.nextDouble();
		double z = input.nextDouble();
		double r = GetSmallestNumber ( x, y,z);
		System.out.println("The smallest number is "+ r);
		
		
		System.out.println("Problem 2 :" );
		System.out.println("Enter the three sides");
		double a = input.nextDouble();
		double b = input.nextDouble();
		double c = input.nextDouble();
		double A= GetAreaOfTriangle(a, b,c);
		System.out.println("The area of the triangle is "+A);
		
		
		System.out.println("Problem 3 :");
		String Password = GetPassword();
		CheckPassword (Password);
		
		
		System.out.println("Problem 4 :");
		System.out.println("Enter the investment amount");
		double u = input.nextDouble();
		System.out.println("Enter the rate of interest");
		double g = input.nextDouble();
		System.out.println("Enter the number of years");
		int j = input.nextInt();
		GetInvestementValue(u,g, j);
	}
	 
}
