import java.util.Scanner;

public class bai_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Hãy nhập vào một số nguyên: ");
        int inputNum = sc.nextInt();
        int sum = 0;

        if (inputNum < 0){
            inputNum = inputNum * -1;
        }

        while(inputNum > 0){
            int soDu;
            soDu = inputNum % 10;
            sum += soDu;
            inputNum = inputNum / 10;
        }

        System.out.printf("Tổng của số vừa nhập là: %d",sum);
        sc.close();
    }
}
