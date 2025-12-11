import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Hãy nhập vào một số nguyên: ");
        int inputNum = sc.nextInt();

        if(inputNum == 0) {
            System.out.print("Số không phải chẵn cũng không phải lẻ");
        }else if(inputNum % 2 == 0){
            System.out.printf("Số %d là số chẵn", inputNum);
        }else{
            System.out.printf("Số %d là số lẻ", inputNum);
        }

        sc.close();
    }
}