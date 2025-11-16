/* name: معاذ فواز بن جطيل
   id: 446106976
  
   name: عبدالله بالغنيم
   id: 446100824
   
   name: عبدالرحمن العمري
   id: 445101074
*/


import java.util.Scanner;

public class LibrarySimulator {

	public static void main(String[] args) {
		
		
		Scanner input = new Scanner(System.in);
		
		Member ali = new Member(44598,"ali",0);
        Member guy = new Member(44102,"guy",0);
        Member moath = new Member(44610,"Moath",0);
	    
	    Member member = new Member(0, "", 0);

	        
	     // Main Program Loop
	    boolean running = true;
	    while (running) {
	        System.out.println("\n===== Welcome to the Library Simulator =====");
	        System.out.println("1. Login as User");
	        System.out.println("2. Login as Administrator");
	        System.out.println("3. Exit");
	        System.out.print("\nEnter your choice: ");
	        int mainChoice = input.nextInt();
	        switch(mainChoice){
	         	
	         case 1:
	         	//user selection menu
				System.out.println("\nSelect your account: ");
				System.out.println("1-Ali\n2-guy\n3-Moath");
				int userSelection = input.nextInt();
				boolean inUserSelection = true;

				while(inUserSelection){
						if(userSelection == 1){
							member = ali;
							inUserSelection = false;
						}
						else if(userSelection == 2){
							member = guy;
							inUserSelection = false;
						}
						else if(userSelection == 3){
							member = moath;
							inUserSelection = false;
						}
						else
							System.out.println("\ninvalid input try again.");
				}
				//user menu
			 	int choice;
	         	do {
	         		System.out.println("\n===== User Menu (" + member.getName() + ") =====");
	         		System.out.println("1- View borrowed books count");
	         		System.out.println("2- Borrow a book");
	         		System.out.println("3- Return a book");
	         		System.out.println("4- View Session Summary");
	         		System.out.println("5- Reset session");
	         		System.out.println("6- Exit");
	         		System.out.print("\nEnter your choice: ");
	         		choice = input.nextInt();

	         		switch (choice) {
	        	 			case 1: 
	        	 					member.viewBorrowedCount();
	        	 					break;
	        	 			case 2: 
	        	 					member.borrowOne();
	        	 					break;
	        	 			case 3:
	        	 					member.returnOne();
	        	 					break;
	        	 			case 4:
	        	 					member.displayStatistics(); 
	        	 					break;
	        	 			case 5:
	        	 					member.reset();
	        	 					break;
	        	 			case 6:
	        	 					System.out.println("\nYou picked exit. Goodbye :)");
	        	 					break;
	        	 			default:
	        	 					System.out.println("\nInvalid choice. Try again ");
	         		}

	         	 }while (choice != 6);
	         	 break;

				 //case 2 in main choice
				 case 2:
				 	boolean inAdmin = true;
				 	while(inAdmin){
						System.out.println("\n===== Administrator Menu =====");
                        System.out.println("1. View Total Revenue");
                        System.out.println("2. View Most Frequent Operation");
                        System.out.println("3. Exit to Main Menu");
                        System.out.println("\nEnter your choice: ");
                        int adminChoice = input.nextInt();
						
						switch(adminChoice){
							case 1:
								System.out.println("Total revenue: " + Member.TotalRevenue);
								break;
							case 2:
								if(Member.TotalBorrows > Member.TotalReturns)
									System.out.println("\nMost frequent operation: Borrow." );
								else if(Member.TotalReturns > Member.TotalBorrows)
									System.out.println("\nMost frequent operation: Return." );
								else
									System.out.println("\nBoth Borrow and Return operations are equal.");
								break;
							case 3:
								inAdmin = false;
								System.out.println("\nExiting admin menu....");
								break;
							default:
								System.out.println("\ninvalid input try again.");
						}
					}
					break;
				 //case 3 in main menu
				 case 3:
					running = false;
					System.out.println("Thank you for using the Library Simulator!");
					break;
				 //default in main menu
				 default:
					System.out.println("invalid input try again.");

	        }
	        
	    }
	

		
		
	}
}
