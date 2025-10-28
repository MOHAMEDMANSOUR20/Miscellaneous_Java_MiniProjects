
	
				
	import java.util.Scanner;
	 
public class task {

	    public static void main(String[] args)
	    {
	        System.out.println("Enter string to check:");
	        // declaring 3 variables, "input" for user input, "str" for removing special characters from user input, "reversed" for for reversing str 
	        Scanner read = new Scanner(System.in);
	        String input = read.nextLine();
	        String reversed = "";
	        String str = "";
	        // removing special characters using ASCII table
	        for(int i1 = 0; i1 < input.length() ; i1++)
	        {
	        	// range of upper case=[65,90],range of lower case=[97,122]
	        	if ((input.charAt(i1)>64 && input.charAt(i1)<91)||(input.charAt(i1)>96 && input.charAt(i1)<123) )
	            str += input.charAt(i1);
	        }
	        str = str.toLowerCase();
	        
	        // reversing process
	        for(int i2 = str.length() - 1; i2 >= 0; i2--)
	        {
	        	
	        		reversed += str.charAt(i2);
	          
	        }
	        // string values before and after reversing
	        System.out.println("str=  "+ str);
	        System.out.println("reversed=  "+ reversed);

	        // palindrome check result
	        if (reversed .equals (str) ) {
	        System.out.println("True");}
	        else { System.out.println("false");}

	      
	    }
	}