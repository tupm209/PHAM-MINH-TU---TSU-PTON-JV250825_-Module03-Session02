import java.util.Scanner;

public class bai_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Hãy nhập 3 số nguyên tương ứng với 3 cạnh của tam giác");
        System.out.print("Cạnh A: ");
        int canhA = sc.nextInt();

        System.out.print("Cạnh B: ");
        int canhB = sc.nextInt();

        System.out.print("Cạnh C: ");
        int canhC = sc.nextInt();

        if(canhA + canhB <= canhC
        || canhA + canhC <= canhB
        || canhB + canhC <= canhA){
            System.err.println("Ba cạnh không tạo thành tam giác");

        }else if(canhA == canhB && canhA == canhC){
            System.out.println("Đây là tam giác đều");

        }else if(canhA == canhB || canhA == canhC || canhB == canhC){
            System.out.println("Đây là tam giác cân");

        }else if(canhA*canhA == canhB*canhB + canhC*canhC
        || canhB*canhB == canhA*canhA + canhC*canhC
        || canhC*canhC == canhB*canhB + canhA*canhA){
            System.out.println("Đây là tam giác vuông");

        }else {
            System.out.println("Đây là tam giác thường");
        }

        sc.close();
    }
}