import java.util.Scanner;
class binary{
	public static void main(String[] args){
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number:");
		int n=sc.nextInt();
		String binary="";
		int temp=n;
		while(temp>0){
			binary=temp%2+binary;
			temp=temp/2;



}
System.out.printf("%s is the binary",binary);
sc.close();

}

}