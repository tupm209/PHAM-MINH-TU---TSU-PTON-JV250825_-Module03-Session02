import java.util.Scanner;

public class bai_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int firstNum, secondNum, thirdNum;

        System.out.println("Hãy nhập vào 1 số nguyên tố từ 100-999");
        int inputNum = sc.nextInt();

        if(inputNum < 100 || inputNum > 999) {
            System.err.println("Số không hợp lệ");
        }else{
            thirdNum = inputNum % 10; //lấy số thứ 3
            inputNum = inputNum /10;  // xóa số thứ 3
            secondNum = inputNum % 10; // lấy số thứ 2
            firstNum = inputNum / 10; // lấy số thứ 1

            switch (firstNum){
                case 1:
                    System.out.print("Một trăm ");
                    break;
                case 2:
                    System.out.print("Hai trăm ");
                    break;
                case 3:
                    System.out.print("Ba trăm ");
                    break;
                case 4:
                    System.out.print("Bốn trăm ");
                    break;
                case 5:
                    System.out.print("Năm trăm ");
                    break;
                case 6:
                    System.out.print("Sáu trăm ");
                    break;
                case 7:
                    System.out.print("Bảy trăm ");
                    break;
                case 8:
                    System.out.print("Tám trăm ");
                    break;
                case 9:
                    System.out.print("Chín trăm ");
                    break;
                default:
                    System.err.println("Số không hợp lệ");
                    break;
            }

            switch (secondNum){
                case 0:
                    if(thirdNum != 0){
                        System.out.print("lẻ ");
                    }
                    break;
                case 1:
                    System.out.print("mười ");
                    break;
                case 2:
                    System.out.print("hai mươi ");
                    break;
                case 3:
                    System.out.print("ba mươi ");
                    break;
                case 4:
                    System.out.print("bốn mươi ");
                    break;
                case 5:
                    System.out.print("năm mươi ");
                    break;
                case 6:
                    System.out.print("sáu mươi ");
                    break;
                case 7:
                    System.out.print("bảy mươi ");
                    break;
                case 8:
                    System.out.print("tám mươi ");
                    break;
                case 9:
                    System.out.print("chín mươi ");
                    break;
                default:
                    System.err.println("Số không hợp lệ");
                    break;
            }

            switch (thirdNum){
                case 0:
                    break;
                case 1:
                    System.out.print("một");
                    break;
                case 2:
                    System.out.print("hai");
                    break;
                case 3:
                    System.out.print("ba");
                    break;
                case 4:
                    System.out.print("bốn");
                    break;
                case 5:
                    if(secondNum == 0){
                        System.out.print("năm");
                    }else{
                        System.out.print("lăm");
                    }
                    break;
                case 6:
                    System.out.print("sáu");
                    break;
                case 7:
                    System.out.print("bảy");
                    break;
                case 8:
                    System.out.print("tám");
                    break;
                case 9:
                    System.out.print("chín");
                    break;
                default:
                    System.err.println("Số không hợp lệ");
                    break;
            }
        }

    sc.close();
    }
}


//if(firstNum == 1 || secondNum == 1 || thirdNum == 1){
//                System.out.print("một");
//            } else if (firstNum == 2 || secondNum == 2 || thirdNum == 2){
//                System.out.print("hai");
//            } else if (firstNum == 3 || secondNum == 3 || thirdNum == 3){
//                System.out.print("ba");
//            } else if (firstNum == 4 || secondNum == 4 || thirdNum == 4){
//                System.out.print("bốn");
//            } else if (firstNum == 5 || secondNum == 5 || thirdNum == 5){
//                System.out.print("năm");
//            } else if (firstNum == 6 || secondNum == 6 || thirdNum == 6){
//                System.out.print("sáu");
//            } else if (firstNum == 7 || secondNum == 7 || thirdNum == 7){
//                System.out.print("bảy");
//            } else if (firstNum == 8 || secondNum == 8 || thirdNum == 8){
//                System.out.print("tám");
//            } else {
//                System.out.print("chín");
//            }