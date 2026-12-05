package idusw.dsa.Reo261204_exam_ex;
import idusw.dsa.Reo261204_exam_ex.hap.*;

//import idusw.dsa200412345.hap.*;


import java.util.Scanner;

public class HapTest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); // 표준 입력문 (standard input)
        System.out.print("시작 값 : ");
        int start = input.nextInt();
        System.out.print("종료 값 : "); // 10000000
        int end = input.nextInt();
        input.nextLine();

        long stime = System.nanoTime(); // 현재 시간을 1/10,000,000,000 초 값으로 반환
        HapUsingLoop loop = new HapUsingLoop(start, end);
        long etime = System.nanoTime();
        System.out.println("반복문으로 처리한 합은 : " + loop.sum()); // 표준 출력문 (standard output)
        System.out.println("소요시간 : " + (etime - stime));

        stime = System.nanoTime();
        HapUsingGauss gauss = new HapUsingGauss(start, end);
        etime = System.nanoTime();
        System.out.println("가우스의 합은 : " + gauss.sum());
        System.out.println("소요시간 : " + (etime - stime));
    }
}
