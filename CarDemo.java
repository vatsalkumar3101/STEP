class car{
      String brand;
	  String Color;
	  int fuelelvel;
	  
	  
	  void start(){
	    System.out.println(brand+"is starting...");
	 }
	  void drive(){
	    system.out.println(brand + " is driving..");
	    fuelLevel-=10;
	}
	
	 void refuel(){
	  fuelLevel= 100;
	  System.out.println( brand= "is refueled!");
	 }
	 
	 void carDetails(){
	    System.out.println( brand + "Car Details");
		System.out.println("Car Color");
		
	  public class CarDemo {
                 public static void main(String[]arga){
                  Car myCar= new Car();	
                  myCar.brand="Toyota";
				  myCar.color="Red";
				  myCar.fuelLevel=100;



                myCar.start();
                myCar.drive();
                myCar.refuel();
                myCar.carDetails();
}
}				