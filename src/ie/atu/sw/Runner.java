package ie.atu.sw;
import java.util.Scanner;

/**
 * @author Muhammad Hinan Ali
 * @version 1.0
 * @since 21
 * 
 * See Runner
 * Creates a Menu for the user using do while loop
 */

public class Runner {

	public static void main(String[] args) throws Exception {
		
        Scanner scanner = new Scanner(System.in);
        int choice;
        
        do {
            /** Display menu options */
    		System.out.println(ConsoleColour.WHITE);
    		System.out.println("************************************************************");
    		System.out.println("*     ATU - Dept. of Computer Science & Applied Physics    *");
    		System.out.println("*                                                          *");
    		System.out.println("*             Virtual Threaded Sentiment Analyser          *");
    		System.out.println("*                                                          *");
    		System.out.println("************************************************************");
    		System.out.println("(1) Specify a Text File");
    		System.out.println("(2) Specify an Output File (default: ./out.txt)");
    		System.out.println("(3) Configure Lexicons");
    		System.out.println("(4) Execute, Analyse and Report");
    		System.out.println("(5) Quit");

            // Prompt the user for input
            System.out.print("\nEnter your choice: ");
            choice = scanner.nextInt();

            // Process the user's choice
            switch (choice) {
                case 1:
                    System.out.println("You selected Option 1");
                    // Add code for Option 1
                    break;
                case 2:
                    System.out.println("You selected Option 2");
                    // Add code for Option 2
                    break;
                case 3:
                    System.out.println("You selected Option 3");
                    // Add code for Option 3
                    break;
                case 4:
                    System.out.println("You selected Option 4");
                    // Add code for Option 3
                    break;
                case 5:
                    System.out.println("Exiting the menu. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
                    break;
            }

        } while (choice != 5);

        /** Close the scanner */
        scanner.close();	
		
		//Output a menu of options and solicit text from the user
		System.out.print(ConsoleColour.BLACK_BOLD_BRIGHT);
		System.out.println();
		
		/**
		 * Change the colour of the console text
		 * The size of the meter. 100 equates to 100%
		 * The loop equates to a sequence of processing steps
		 * After each (some) steps, update the progress meter
		 * Slows things down so the animation is visible 
		 */
		System.out.print(ConsoleColour.YELLOW);
		int size = 100;							
		for (int i =0 ; i < size ; i++) {		
			printProgress(i + 1, size); 		
			Thread.sleep(10);					
		}
	}
	
	/**
	 * printprogess() function taking in two parameters
	 * @param index
	 * @param total
	 * Out of range
	 * Must be less than console width
	 * Change to whatever you like.
	 * Change to whatever you like.
	 */
	public static void printProgress(int index, int total) {
		if (index > total) return;
        int size = 50; 			
	    char done = '█';		
	    char todo = '░';			
	    
	    //Compute basic metrics for the meter
        int complete = (100 * index) / total;
        int completeLen = size * complete / 100;
        
        /**
         * A StringBuilder should be used for string concatenation inside a 
         * loop. However, as the number of loop iterations is small, using
         * the "+" operator may be more efficient as the instructions can
         * be optimized by the compiler. Either way, the performance overhead
         * will be marginal.  
         */
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++) {
        	sb.append((i < completeLen) ? done : todo);
        }
        
        /**
         * The line feed escape character "\r" returns the cursor to the 
         * start of the current line. Calling print(...) overwrites the
         * existing line and creates the illusion of an animation.
         */
        System.out.print("\r" + sb + "] " + complete + "%");
        
        /** Once the meter reaches its max, move to a new line. */
        if (done == total) System.out.println("\n");
    }
}