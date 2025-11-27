package Problems;

import java.util.Scanner;

public class Problem3 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter a number : ");
		int a=sc.nextInt();
		int limit=(a%2==0)? a-1:a;
		for(int i=0;i<limit;i++)
			System.out.println((2*i+1)+(i<limit-1 ? ", ": ""));
	}
}
