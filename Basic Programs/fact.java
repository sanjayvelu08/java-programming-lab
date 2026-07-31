import java.util.Scanner;
class fact{
	public static void main(String[] args){
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number to be factorial:");
		int n=sc.nextInt();
		int s=1;
		int sum=1;
		while(s!=n){
			sum=sum*n;
			n--;
				



}
System.out.printf("The factorial is :%d",sum);

sc.close();

}

}