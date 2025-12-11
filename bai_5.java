import java.util.Scanner;

public class bai_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Hãy nhập vào số nguyên từ 1 - 12 tương ứng với tháng 1 đến tháng 12: ");
        int inputNum;

            if(sc.hasNextInt()){
                inputNum = sc.nextInt();
                switch (inputNum){
                    case 1, 3, 5, 7, 8, 10, 12:
                        System.out.printf("Tháng %d có 31 ngày", inputNum);
                        break;
                    case 4, 6, 9, 11:
                        System.out.printf("Tháng %d có 30 ngày", inputNum);
                        break;
                    case 2:
                        System.out.printf("Tháng %d có 28 hoặc 29 ngày", inputNum);
                        break;
                    default:
                        System.err.println("Tháng không hợp lệ");
                }
            }else{
                System.err.println("Hãy nhập số nguyên từ 1 - 12");
            }
        sc.close();
        }

    }

