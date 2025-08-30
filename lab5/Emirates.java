package lab5;

public class Emirates implements Airplane {
     
	String name = "Emirates";
	
	@Override
		public void takeoff() {
			System.out.println(name + " is taking off");
     }
		public void InAir() {
			System.out.println(name + " is flying");
		}
		public void Landing() {
			System.out.println(name + " is landing");
		}			
			
			
						
											
	

public static void main(String[] args) {
	
	Emirates p1= new Emirates();
	p1.takeoff();
	p1.InAir();
	p1.Landing();
			
	
}
}