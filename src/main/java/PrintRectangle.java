/*************************************************************
* PrintRectangle.java
* John Young
* ID# 001145530
* Advanced Java Programming - BCIS 3342 - 021
* Unit 3 Assigment
* Due Date: February 9, 2025
*************************************************************/
import java.util.Scanner;

public class PrintRectangle {
  private int height = 0, width = 0; // instance variables added for the last step
  
  public void draw(){
    //System.out.println("In draw");
    Scanner stdIn = new Scanner(System.in);
    //int height, width; // rectangle's dimensions commented out for the last step
    char printCharacter;
    boolean validInput = true;

    do { //Input and Validation for integer height
      System.out.print("Enter height: ");
      try {
        height = Integer.parseInt(stdIn.next());
        break;
      }
      catch (NumberFormatException ignore) {
          System.out.println("Invalid input. Please enter an integer.");
          validInput = false;
      }
    } while (validInput = true);

    do {  //Input and Validation for integer width
    System.out.print("Enter width: ");
      try {
        width = Integer.parseInt(stdIn.next());  
        break;
      }
      catch (NumberFormatException ignore) {
          System.out.println("Invalid input. Please enter an integer.");
          validInput = false;
      }
    } while (validInput = true);

    System.out.print("Enter character: "); // No Validation required
    printCharacter = stdIn.next().charAt(0);
    for (int i = 0; i < height; i++){
      drawLine(width, printCharacter);
    }

  }
  private void drawLine(double width, char printCharacter){
    //System.out.println("In drawLine, width = " + width + ", printCharacter = " + printCharacter);
    for (int i = 0; i < width; i++){
      System.out.print(printCharacter);
    }
    System.out.println();
  }  
}
/* Changing the class to use instance variables required commenting out the height and width variables from the draw method. Changing them to instance variables did not require any additional changes to the drawLine method or the top level module (Main). 
*/