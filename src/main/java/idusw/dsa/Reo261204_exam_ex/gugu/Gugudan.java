package idusw.dsa.Reo261204_exam_ex.gugu;

public class Gugudan {
    public void printUsingCol(int col) {
        // col 2 인 경우
        // row 4 임
        // start 2 -> 4 -> 6 ->8
        // end 4 -> 6 -> 8 -> 10

        // col 4 , row 2
        // start 2 = +col => 6
        // end   6 = +col => 10
        int row = (int) Math.ceil(8.0 / col); // 올림

        for(int j = 1; j <= row; j++) {
            int start = 2 + (j - 1) * col;
            int end = start + col;
            for (int i = 1; i <= 9; i++) {
                for (int dan = start; dan < end; dan++) {
                    if(dan > 9 )
                        break; // 9단까지만 실행하는 분기문 처리
                    System.out.printf("%d * %d = %2d\t", dan, i, dan * i); // printf(), \n 줄바꿈 발생
                    // 단과 단 사이에 한 줄 공백 추가
                }
                System.out.println();
            }
            System.out.println();
        }
    }
    public void printUsingRow(int row) { // printUsingRow(int rows); 1, 2, 4, 8 입력하면 1행, 2행, 4행, 8행
        // 2단   3단  4단  5단
        // 6단   7단  8단  9단
        // row를 알면 col 수를 알 수있다.
        // row == 2, col == 4, j : 1 ~ 2 범위
        // 2 + (j - 1) * col -> 2 + j * col :
        // 2-6,
        // 6-9

        // row == 4, col == 2, j : 1 ~ 4 범위 :
        // 2-3,
        // 4-5,
        // 6-7,
        // 8-9

        // 2. 구구단 내용 출력 (1~9 곱하기)
        int col = 8 / row; // 8은 총 단의 갯수

        for (int j = 1; j <= row; j++) {
            int start = 2 + (j - 1) * col; // 2, < 6 -> 6, < 10
            int end = 2 + j * col;
            for (int i = 1; i <= 9; i++) { // 행이 증가
                for (int dan = start; dan < end; dan++) {
                    // \t(탭)을 사용하여 열 간격을 맞춥니다.
                    System.out.printf("%d * %d = %2d\t\t", dan, i, dan * i);
                }
                System.out.println(); // 한 줄(1~9 중 하나) 출력이 끝나면 줄바꿈
            }
            System.out.println();
        }
    }
}
