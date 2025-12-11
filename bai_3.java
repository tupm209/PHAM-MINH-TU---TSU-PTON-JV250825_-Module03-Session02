import java.util.Scanner;

public class bai_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Hãy nhập vào một số nguyên dương: ");
        int inputNum = sc.nextInt();
        int inputSum = 0;

        if(inputNum == 0 || inputNum < 0){
            System.err.println("Số nhập vào không hợp lệ");
        }else{
            for (int i = 1; i <= inputNum ; i++) {
                inputSum += i;
            }
            System.out.printf("Tổng các số từ 1 đến %d là: %d", inputNum, inputSum);
        }
        sc.close();
    }
}
