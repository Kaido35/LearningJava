import java.util.Scanner;

class Calculator {
  public static void main(String[] args) {
    Scanner myObj = new Scanner(System.in);

    System.out.println("Enter operator, 1st number and 2nd number:");

    // String input
    String operator = myObj.nextLine();

    // Numerical input
    double num1 = myObj.nextDouble();
    double num2 = myObj.nextDouble();

    if (operator.equals("+")) {
      System.out.println(num1 + num2);
    } else if (operator.equals("-")) {
      System.out.println(num1 - num2);
    } else if (operator.equals("*")) {
      System.out.println(num1 * num2);
    } else if (operator.equals("/")) {
      System.out.println(num1 / num2);
    } else {
      System.out.println("You can only use +, -, *, or / operators.");
    }

  }
}