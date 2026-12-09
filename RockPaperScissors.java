import java.util.Scanner;
import java.util.Random;
/**
 * Class description.
 *
 * @author labmate1 <labmate1@mtu.edu>
 * @author labmate2 <labmate2@mtu.edu>
 * @date 11/11/2026
 */
public class RockPaperScissors {

    /**
     * Method description.
     *
     * @return returnvalue description.
     */
    public boolean rockPaperScissors() {
    Scanner scanner = new Scanner(System.in);
     while(true){
        String list[] = {"Rock", "Paper", "Scissors"};
        Random random = new Random();
        int Choice = random.nextInt(2);

        System.out.print("Choose Rock, Paper or Scissors: ");
        String input = scanner.next();
       
        
        if (input.equals("Rock") && Choice == 1 || input.equals("Paper") && Choice == 2 || input.equals("Scissors") && Choice == 0){
            System.out.println("Computer Chose: " + list[Choice]);
            scanner.close();
            return false;
        }
        else if (input.equals("Rock") && Choice == 2 || input.equals("Paper") && Choice == 0 || input.equals("Scissors") && Choice == 1){
            System.out.println("Computer Chose: " + list[Choice]);
            scanner.close();
            return true;

        }
        else if (!input.equals("Rock") && !input.equals("Paper") && !input.equals("Scissors")){

            System.out.println("Please Only input Rock, Paper or Scisors");
        }
        else{
            System.out.println("Computer Chose: " + list[Choice]);
            System.out.println("You Tied");
        }
     }
        
    }
    
    /**
     * Method description.
     *
     * @param args parameter description.
     */
    public static void main(String[] args) {
        RockPaperScissors runner = new RockPaperScissors();
        if (runner.rockPaperScissors()) {
            System.out.println("You win!");
        }
        else {
            System.out.println("You lost.");
        }
    }
}
