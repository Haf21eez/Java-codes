import java.util.Scanner;
public class miniatm {

    static void main(){
    System.out.println("--Mini Atm--");
    System.out.println("1.check balance");
    System.out.println("2.Deposit");
    System.out.println("3.withdraw");
    System.err.println("4.exit");
    System.out.print("choose the option ");


}
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int choice ;
    double balance = 5000.0;

    do { 
        main();
        choice = sc.nextInt();

        switch(choice) {
            case 1:
            System.out.println("your current balance" + balance);

            case 2:
            System.out.println("enter the amount to deposit");
            double deposited = sc.nextDouble();
            System.out.println("deposite amount ");
            if(deposited >0){
                balance += deposited;
                System.out.println("amount was deposited " + balance);
            }else{
                System.out.println("invalid amount ,check the amount u enterd");
            }

            case 3:
            double withdraw = sc.nextDouble();

            System.out.println("enter the amount to withdraw");

            if(withdraw>0 && withdraw<=balance){
                balance -= withdraw;
                System.out.println("balance amount" + balance);
            }else{
                System.out.println("invalid balance");
            }

            case 4:
            System.out.println("thank you for banking with us ");
            break;

            default:
            System.out.println("invalid option");
            break;

            
        }

    }
    while(choice!=4);

    sc.close();
}
}