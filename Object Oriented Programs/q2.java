class Employee{
	int id;
	String name;
	double income;

	void display(int id,String name,double income){
		this.id=id;
		this.name=name;
		this.income=income;
		double tax=0;

		if(income<=250000){
			tax=income*0;
		}
		else if(income>250000 && income<=500000){
        	tax=income*0.05;
		}
		else if(income>500000 && income<=1000000){
			tax= 12500 + income*0.20;
		}
		else if(income>1000000){
			tax=112500 + income*0.3;
		}
		System.out.println("------EMPLOYEE DETAILS------");
		System.out.println("Employee ID: "+ id);
		System.out.println("Employee Name: "+ name);
		System.out.println("Annual income: "+income);
		System.out.println("Tax: "+tax);
	}
}

class q2{
	public static void main(String[] args){
    	Employee s1=new Employee();
    	s1.display(164,"sanjay",300000);
    	Employee e1=new Employee();
    	e1.display(165,"rahul",1000001);
		Employee e2=new Employee();
		e2.display(166,"sachin",500000);

	}
}