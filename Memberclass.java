
public class Member {

	private int id;
	private String name;
	private int borrowedCount;
	private int numViewBorrowed;
	private int numBorrows;
	private int numReturns;
	private double sessionFees;
	
	public static double TotalRevenue = 0;
	public static int TotalViewBorrowed = 0;
	public static int TotalBorrows = 0;
	public static int TotalReturns = 0;
	
	
	//constructor
	public Member(int id, String name, int borrowedCount) {
		this.id = id;
		this.name = name;
		this.borrowedCount = borrowedCount;
		
		numViewBorrowed = 0;
		numBorrows = 0;
		numReturns = 0;
		sessionFees = 0;

	}
	
	//private methods
	private boolean canBorrow() {
		if(this.borrowedCount < 5)
			return true;
		else
			return false;
			
	}
	
	private boolean canReturn( ) {
		if(borrowedCount >= 1)
			return true;
		else
			return false;
	}
	
	//public methods
	public void viewBorrowedCount() {
		System.out.println("");
		System.out.println(this.name + " current borrowed books:" + this.borrowedCount);
		
		this.numViewBorrowed++;
		TotalViewBorrowed++;
	}
	
	public boolean borrowOne( ) {
		if(canBorrow()) {
			
			System.out.println("");
			System.out.println("you borrowed one more book.");
			
			this.borrowedCount++;
			this.numBorrows++;
			this.sessionFees += 0.5;
			TotalRevenue += 0.5;
			TotalBorrows++;
			return true;
		}
		else
			System.out.println("");
			System.out.println("you can\'t borrowed more than 5 books.");
			return false;
	}
	
	public boolean returnOne() {
		if(canReturn()) {
			System.out.println("");
			System.out.println("you returned a book.");

			this.borrowedCount--;
			this.numReturns++;
			TotalReturns++;
			return true;
		}
		else
			System.out.println("");
			System.out.println("you got no books to return.");
			return false;
	}
	
	public void displayStatistics() {
		
		System.out.println("");
		System.out.println("--- Session Stat ---");
		System.out.println("name: "+this.name);
		System.out.println("id: "+this.id);
		System.out.println("current borrowed books: "+this.borrowedCount);
		System.out.println("number of times view borrowed books was used: "+this.numViewBorrowed);
		System.out.println("number of times the operation borrow book was used: "+this.numBorrows);
		System.out.println("number of times the operation return book was used: "+this.numReturns);
		System.out.println("total amount of fees that incurred during the session: "+this.sessionFees);
		
	}
	
	public void reset() {
		this.numBorrows = 0;
		this.numReturns = 0;
		this.numViewBorrowed = 0;
		this.sessionFees = 0;
		
		System.out.println("");
		System.out.println("Session Stat reset is done.");
	}
	
	//gettr
	public String getName() {
		return this.name;
	}
	
	
}
