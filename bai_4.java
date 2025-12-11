import java.util.Objects;
import java.util.Scanner;

public class bai_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = 0;
        String inputEmpty;

        System.out.print("Hãy nhập vào tuổi của bạn: ");
        do {
            if(sc.hasNextInt()){
                age = sc.nextInt();
                if(age <= 0){
                    System.err.println("Vui lòng nhập vào một số nguyên và lớn hơn 0");
                }
            }else{
                System.err.println("Vui lòng nhập vào một số nguyên và lớn hơn 0");
                sc.next();
            }
        }while (age <= 0);

        System.out.printf("Tuổi của bạn là: %d", age);
        sc.close();
    }
}
