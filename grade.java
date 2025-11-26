import java.util.Scanner;

public class grade
{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your grade: ");
        int grade = input.nextInt();

        // Ternary operator to determine pass or fail
        String result = (grade >= 40) ? "Pass" : "Fail";

        System.out.println("Result: " + result);

        input.close();
    
}
   }