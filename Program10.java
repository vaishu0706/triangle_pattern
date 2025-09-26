import java.util.*;
class Program10 {
	public static void main(String[]args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();

		for(int i=1; i<=row; i++) {
			int num = 64+i;
			for(int j=1; j<=row-i+1; j++) {
				
				int n2 = row+i+j;

				if(n2 %2 == 0) {
				System.out.print(num + "	");
				num++;

				}else {
					System.out.print((char)num + "	");
					num++;
				}
			}
		System.out.println();
		}
	}
}
