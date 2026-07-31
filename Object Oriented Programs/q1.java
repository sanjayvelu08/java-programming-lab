class customer{
	int n,prev,now;
	String name,type;

	void cal(int n,String name,int prev,int now,String type){
		this.n=n;
		this.name=name;
		this.prev=prev;
		this.now=now;
		this.type=type;
		double tot_bill=0;

		if(now<=100){
			if(type.equals("domestic")){
				tot_bill=(now*1.0);
			}

			else{
				tot_bill=(now*2.0);
			}

		}
		if(now>100 && now<=200){
			if(type.equals("domestic")){
				tot_bill=(100*1.0)+((now-100)*2.50);
			}

			else{
				tot_bill=(100*2.0)+((now-100)*4.50);
			}

		}
		if(now>200 && now<=500){
			if(type.equals("domestic")){
				tot_bill=(100*1.0)+(100*2.50)+((now-200)*4.0);
			}

			else{
				tot_bill=(100*2.0)+(100*4.50)+((now-200)*6);
			}

		}
		if(now>500){
			if(type.equals("domestic")){
				tot_bill=(100*1.0)+(100*2.50)+(300*4.0)+((now-500)*6);
			}

			else{
				tot_bill=(100*2.0)+(100*4.50)+(300*6)+((now-500)*7);
			}

		}
		System.out.println("-----ELECTRICITY BILL-------");
		System.out.println("customer number: " +n);
		System.out.println("customer name : " +name);
		System.out.println("previous reading: "+prev);
		System.out.println("current reading: "+now);
		System.out.println("tpe: "+type);
		System.out.println("Total Bill: "+tot_bill);


	}
}
class q1{
	public static void main(String[] args){
		customer c1=new customer();
		c1.cal(164,"sanjay",200,300,"domestic");
		customer c2=new customer();
		c2.cal(165,"rahul",300,1000,"commercial");
		

	}
}