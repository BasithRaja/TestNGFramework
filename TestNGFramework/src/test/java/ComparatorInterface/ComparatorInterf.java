package ComparatorInterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class movies2 {
	
	private String name;
	private double rating;
	private int year;
	
	public movies2(String name, double rating, int year) {
	
		this.name=name;
		this.rating=rating;
		this.year=year;		
	}

	public String getName() {
		return name;
	}

	public double getRating() {
		return rating;
	}

	public int getYear() {
		return year;
	}
}

class NameCompare implements Comparator<movies2>{
	public int compare(movies2 o1, movies2 o2) {	
	return o1.getName().compareTo(o2.getName());
	}
}

class RatingCompare implements Comparator<movies2>{
	public int compare(movies2 o1, movies2 o2) {
	return Double.compare(o1.getRating(), o2.getRating());
	}
}

class YearCompare implements Comparator<movies2>{
	public int compare(movies2 o1, movies2 o2) {
	return Double.compare(o1.getYear(), o2.getYear());
	}
}

public class ComparatorInterf {

	public static void main(String[] args) {
	
		ArrayList<movies2> lil = new ArrayList<>();
		lil.add(new movies2("Amarkalam", 8.5, 2000));
		lil.add(new movies2("Ji", 3.5, 2003));
		lil.add(new movies2("Billa", 9.5, 2007));
		lil.add(new movies2("Veeram", 7.5, 2013));
	
		Collections.sort(lil, new NameCompare());
              System.out.println("Movie Name, Ratings, Released Year: ");
		for(movies2 x : lil) {
			System.out.println(x.getName()+", "+ x.getRating()+", "+ x.getYear());
		} 
			
			System.out.println();
			
			Collections.sort(lil, new RatingCompare());
            System.out.println("Movie Name, Ratings, Released Year: ");
		for(movies2 y : lil) {
			System.out.println(y.getName()+", "+ y.getRating()+", "+ y.getYear());
		}
			
			System.out.println();
			
			Collections.sort(lil, new YearCompare());
            System.out.println("Movie Name, Ratings, Released Year: ");
		for(movies2 z : lil) {
			System.out.println(z.getName()+", "+ z.getRating()+", "+ z.getYear());
	                         }
   }      
}