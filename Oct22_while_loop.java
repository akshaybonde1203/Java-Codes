package corejava_priyankamam;
import java.util.Scanner;

public class Oct22_while_loop {

	public static void main(String[] args) {
		//
		//
		//		// print hello 5 times
		//		int i=1;
		//		do
		//
		//		{
		//			System.out.println("hello");
		//			i++;
		//		}while(i<=5);
		//
		//		//print 1 to 10
		//		System.out.println("------------");
		//		int j=1;
		//		do
		//		{
		//			System.out.println(j);
		//			j++;
		//		}while(j<=10);
		//
		//		//print sum of 1 to 15
		//		System.out.println("------------");
		//		int k=1;
		//		int sum=0;
		//		do
		//		{
		//			sum= sum+k;
		//			k++;
		//		}while(k<=15);
		//		System.out.println("sum = "+sum);
		//
		//		//	print fact of 5
		//
		//		System.out.println("------------");
		//		int num=5;
		//		int fact=1;
		//		int n=1;
		//		do
		//		{
		//			fact=fact*n;
		//			n++;
		//		}while(n<=num);
		//		System.out.println("fact of 5 = "+fact);

//
//		System.out.println("------------");
//		int l=1;
//		int even=0;
//		do
//		{
//			if(l%2==0)
//			{
//				even = even + l;
//			}
//			l++;
//		}while(l<=100);
//		System.out.println("Sum of 1 to 100 even nos ="+even);
//		
//		
//		//Print Even and odd from 1 to 100
//		System.out.println("------------");
//		int a=1;
//		do
//		{
//			if(a%2==0)
//			{
//				System.out.println(a);
//			}
//			a++;
//		}while(a<=100);
//		
//		int b=1;
//		do
//		{
//			if(b%2!=0)
//			{
//				System.out.println(b);
//			}
//			b++;
//		}while(b<=100);
//		System.out.println("Even number:");
		
		
		
		//Menu driven code
		int ch;
		do
		{
			System.out.println("Menu :-\n"
					+"1.one\n"
					+"2.two\n"
					+"3.three\n"
					+"4.exit\n");
			System.out.println("Enter your choce :-");
			Scanner sc = new Scanner (System.in);
			ch = sc.nextInt();
			switch(ch) {
			case 1:
				System.out.println("one");
				break;
			case 2:
				System.out.println("two");
				break;
			case 3:
				System.out.println("three");
				break;
			case 4:
		System.out.println("exit");
				break;
				default:
					System.out.println("Invalid++");
			}
//			default;
			
		}while(ch!=4);
		


	}

}
