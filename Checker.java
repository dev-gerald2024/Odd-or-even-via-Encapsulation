import java.util.Scanner;

public class Checker {  //encapsulation application to check if odd or even
    private int num1;
    private int checker;

    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        num1 = sc.nextInt();
    }
    public void check () {
        if (num1 % 2 == 0) {
            System.out.print("Even ");
        } else  {
            System.out.print("odd ");
        }
    }
    public int getNum1 () {

        return num1;
    }

    public void setNum1 (int myNum1) {

        this.num1 = myNum1;
    }

    public int getChecker() {

        return checker;
    }
    public void setChecker (int myChecker) {

        this.checker = myChecker;
    }
}

