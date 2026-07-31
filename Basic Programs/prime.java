import java.util.Scanner;
class prime{
	public static void main(String[] args){
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number of values of prime sum:");
		int n=sc.nextInt();
		int count=0;
		int sum=0;
		for(int i=2;count!=n;i++){
int h=0;
			for(int j=2;j<i;j++){
				if(i%j==0){
				   h=1;
break;

}
}
if(h==0){
	count=count+1;
	sum=sum+i;


}





	



}
System.out.printf("%d is the sum ",sum);
sc.close();		
		




}

}