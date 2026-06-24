import java.util.Scanner;

public class Myinfo {
    static void main() {
        Scanner myobj = new Scanner(System.in);


        System.out.println("WHAT IS YOUR NAME");
        String name = myobj.nextLine();

        System.out.println("WHAT IS YOUR CONTACT");
        long contact = myobj.nextLong();

        System.out.println("Are you a student of Ktu?");
        boolean answer = myobj.nextBoolean();

        System.out.println("How much do you have in your account?");
        double money = myobj.nextDouble();

        System.out.println("which level are you?");
        int level = myobj.nextInt();

        System.out.printf("My name is %s \nMy contact is %d \n %s \nmy account balance is %f \nI am in level %d",name,contact,answer,money,level);












    }
}
