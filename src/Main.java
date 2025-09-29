import java.util.Scanner;
public class Main {
    public static void main(String [] agrs){
        Scanner in = new Scanner(System.in);
        int birthMonth = 0;
        System.out.println("Enter your birthmonth [1-12}");
        birthMonth = in.nextInt();
        in.nextLine(); //clears buffer
            if (birthMonth>= 1 && birthMonth <=12){
                System.out.println("Your birth month is: "+ birthMonth);
            }
            else{
                System.out.println("You entered an incorrect month value: " + birthMonth);
            }

    }
}
