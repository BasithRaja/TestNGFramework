package ComparableInterface;

import java.util.ArrayList;
import java.util.Collections;

class Movie implements Comparable<Movie>{
		
	private String name;
	private double rating;
	private int year;
	
	public Movie (String name, double rating, int year) {
		this.name=name;
		this.rating=rating;
		this.year=year;
	}
//	  public int compareTo(Movie o) {     // Sorting based on released year
//		return this.year-o.year;
//	}

//	  public int compareTo(Movie o) {    // Sorting based on ratings
//		return Double.compare(this.rating, o.rating);
//	}
	  
	  public int compareTo(Movie o) {    // Sorting based on Movie Name		
			return this.name.compareTo(o.name);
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

public class ComparableInterf {

	public static void main(String[] args) {
	
		ArrayList<Movie> li = new ArrayList<>();
		li.add(new Movie("Amarkalam", 8.5, 2000));
		li.add(new Movie("Ji", 3.5, 2003));
		li.add(new Movie("Billa", 9.5, 2007));
		li.add(new Movie("Veeram", 7.5, 2013));
		
		Collections.sort(li);
		
		System.out.println("Movie Name, Ratings, Released Year: ");
		
		for(Movie y : li) {
			System.out.println(y.getName()+", "+ y.getRating()+", "+ y.getYear());
		}		
	}
}