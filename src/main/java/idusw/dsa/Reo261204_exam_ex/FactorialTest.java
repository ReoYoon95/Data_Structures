package idusw.dsa.Reo261204_exam_ex;

public class FactorialTest {
    public static void main(String[] args) {
        int number = 10; // 계산할 팩토리얼 숫자 (5! = 5 × 4 × 3 × 2 × 1)
        // 팩토리얼 결과 출력
        long result = factorial(number); // 재귀함수를 사용 O(n)
        System.out.println(number + "! = " + result);
        long factorial = 1;
        for(int i = number; i >= 1 ; i--) { // 반복문으로 사용 O(n)
            factorial = factorial * i;
        }
        System.out.println(number + "! = " + factorial);
    }
    /**
     * 재귀함수를 이용한 팩토리얼 계산 메서드
     * @param n 계산할 정수
     * @return n! 결과값
     */
    // n! = n * (n-1)!, (n-1)! = (n-1) * (n-2)!, (n-2)! = (n-2) * (n-3)!
    public static long factorial(int n) {
        // 기본 단계 (Base Case): 0!과 1!은 항상 1입니다.
        if (n <= 1) {            return 1;       }
        // 재귀 단계 (Recursive Step): n * (n - 1)! ==  n * (n-1) * (n-2)!
        return n * factorial(n - 1);
    }
}
