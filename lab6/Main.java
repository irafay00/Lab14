package lab6;

public class Main {

	public static void main(String[] args) {
		
		Movie m1= new Movie("One Piece", "Eichiro Oda");
		
		m1.addActor("Luffy");
		m1.addActor("Sanji");
		m1.addActor("Zoro");
		
		m1.addReview("best anime in history");
		m1.addReview("goat anime");
		m1.addReview("best and longest anime in history");
		
		m1.displayInfo();
		m1.showReviews();

	
	
	}

}
