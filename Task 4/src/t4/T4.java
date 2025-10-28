package t4;
import java.util.Scanner;
public class T4 {
	
	 
	//Mohamed Mansour
	//Sec.: 2
	//B.N.: 19
		public static void main(String[] args) {
			
			Scanner input = new Scanner (System.in);
			System.out.println(" This program multyplies first matrix by second matrix  in the order of [ 1st x 2nd ]");
			int x,y,c,r;
			System.out.println("Enter the size of the first marrix :");
			x=input.nextInt();
			System.out.print("*");
			y=input.nextInt();
			
			int first [][];
			first = new int [x][y];
			System.out.println("Enter its values (row by row) :");
			for(int i =0 ; i<=x-1 ; i++) {
				for (int k =0 ; k<=y-1 ; k++) {
					first [i][k]= input.nextInt();
				}
			}
			System.out.println("Enter the size of the second marrix :");
			
			c=input.nextInt();
			System.out.print("*");
			r=input.nextInt();
			if ( y==c ) {
			int second [][];
			second = new int [c][r];
			System.out.println("Enter its values (row by row) :");
			for(int i =0 ; i<=c-1 ; i++) {
				for (int k =0 ; k<=r-1 ; k++) {
					second [i][k]= input.nextInt();
				}
			}
			int RESULT [][];
			RESULT = new int [x][r];
			
				int s=0;
				for(int i =0 ; i<=x-1 ; i++) {
					for (int k =0 ; k<=r-1 ; k++) {
						for ( int j=0 ; j<=y-1 ; j++) {
							
							s+= first [i][j] * second[j][k];
						}
						RESULT [i][k]=s;
						s=0;
					}
				
					}
				System.out.println("The multiplycation of the two matrcies is :");
				for ( int f =0 ; f<=x-1 ; f++) {
					for ( int d=0 ; d<= r-1 ; d++) {
						System.out.print( RESULT [f][d] + "\t" );	
					}
					System.out.println();
				}
			}
			else {
				System.out.println("This multiplycation is not valid.");
			}
			
		}

	}
