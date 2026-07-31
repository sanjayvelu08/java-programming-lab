import java.util.Scanner;
class arm{
	public static void main(String[] args){
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number to check armstrong:");
		int n=sc.nextInt();
int y=n;
int u=n;

double s=0;
int i=0;
while(u!=0){


i++;
u=u/10;
}


		while(y!=0){
			int r=y%10;
			
			s=s+Math.pow(r,i);
			y=y/10;


			
			



}
if (s==n){
	System.out.println("It is the a armstrong number");




}
else
	System.out.println("It is not the armstrong number");

sc.close();

}

}