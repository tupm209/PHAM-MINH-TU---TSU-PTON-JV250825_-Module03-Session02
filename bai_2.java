import java.util.Scanner;

public class bai_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Hãy nhập vào một số nguyên từ 1 đến 7: ");
        int inputNum = sc.nextInt();

        switch (inputNum){
            case 1:
                System.out.printf("Số %d: Chủ nhật", inputNum);
                break;
            case 2:
                System.out.printf("Số %d: Thứ 2", inputNum);
                break;
            case 3:
                System.out.printf("Số %d: Thứ 3", inputNum);
                break;
            case 4:
                System.out.printf("Số %d: Thứ 4", inputNum);
                break;
            case 5:
                System.out.printf("Số %d: Thứ 5", inputNum);
                break;
            case 6:
                System.out.printf("Số %d: Thứ 6", inputNum);
                break;
            case 7:
                System.out.printf("Số %d: Thứ 7", inputNum);
                break;
            default:
                System.err.println("Số nhập vừa rồi không hợp lệ");

        }
        sc.close();
    }
}
