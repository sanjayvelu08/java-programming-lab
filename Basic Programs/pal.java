import java.util.Scanner;
class pal{
	public static void main(String[] args){
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number to check palindrome:");
		int n=sc.nextInt();
int y=n;
int s=0;
int i=0;
		while(y!=0){

			int r=y%10;
			s=s*10+r;
			i++;
			y=y/10;
			



}
if (s==n){
	System.out.println("It is the a palingdrom number");




}
else
	System.out.println("It is not the palingdrom number");

sc.close();

}

}