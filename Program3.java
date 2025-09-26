import java.util.*;
class Program3 {
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number:");
		int row = sc.nextInt();

		for(int i=1; i<=row; i++) {
			
			int ch = 64+i;		
			for(int j=1; j<=i; j++) {
				System.out.print((char)ch++ +"	");
			}
		System.out.println();	
		}
	}
}
