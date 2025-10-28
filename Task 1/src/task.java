import java.util.Scanner;
public class task {

	public static void main(String[] args) {
		float r,x,y ; char z ;
		Scanner input = new Scanner (System.in)                          ;
		{
			System . out.println("Enter the first number :")             ;
			 x = input . nextFloat()                                     ;
		    System . out.println("You entered : "+ x )                   ;
		    System . out.println("")                                     ;
			System . out.println("Enter the mathmatical operation :")    ;
			 z = input .next().charAt(0)                                 ;
			System . out.println("You entered : "+ z)                    ;
			System . out.println("")                                     ;
			System . out.println("Enter the second number :")            ;
			 y = input.nextFloat()                                       ;
			System . out.println("You enterd : "+ y)                     ;
			System . out.println("")                                     ;
			
			     if (z=='*') { r= x*y ; System.out.println("The result is : " + r)              ; }
			else if (z=='+') { r= x+y ; System.out.println("The result is : " + r)              ; }
			else if (z=='/') { r= x/y ; System.out.println("The result is : " + r)              ; }
			else if (z=='-') { r= x-y ; System.out.println("The result is : " + r)              ; }
			else if (z=='%') { r= x%y ; System.out.println("The result is : " + r)              ; }
			else             {          System.out.println("please enter the right operation.") ; }
		}
	}

}

