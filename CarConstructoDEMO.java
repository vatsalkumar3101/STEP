class CarConstructor{
    String brand;
	String color;
	
	CarConstructor(string b, strinf c){
	 brand=b;
	 color=c;
	
	}
	
	
	void start(){
	  System.out.println( brand +" is starting..");
}

void carDetails(){
     System.out.println(brand + "is in" + color);
}
}
public class CarConstructoDEMO {
         public static void main(String[] args){
		  CarConstructor c1= new CarConstructor("Toyota", "Red");
		  c1.start();
		  c1.carDetails();
		 }
		 
}