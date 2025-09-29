import java.util.Scanner;
public class Main {//Class BirthMonth
    public static void main(String [] agrs){//main()
        Scanner in = new Scanner(System.in);
        int birthMonth = 0;//int userMonth=0
        System.out.println("Enter your birthmonth [1-12}");//output "enter your birth month using only 1-12"
        birthMonth = in.nextInt();//input userMonth
        in.nextLine();
            if (birthMonth>= 1 && birthMonth <=12){//if userMonth >=1 && userMonth <= 12 then
                System.out.println("Your birth month is: "+ birthMonth);//output "Your birth month is" +userMonth
            }
            else{//else
                System.out.println("You entered an incorrect month value: " + birthMonth);//output "You entered an incorrect month value: ” +userMonth
            }//endif
    }//return
}//endClass
