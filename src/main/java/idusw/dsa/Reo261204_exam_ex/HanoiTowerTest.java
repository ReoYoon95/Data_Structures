package idusw.dsa.Reo261204_exam_ex;

public class HanoiTowerTest {
    public static void main(String[] args) {
        int n = 100; // 원판의 개수
        System.out.println("총 이동 횟수: " + (int)(Math.pow(2, n) - 1));
        hanoi(n, 'A', 'B', 'C'); // A 기둥에서 C 기둥으로 B 기둥을 경유하여 이동
    }

    /**
     * @param n     원판의 개수
     * @param from  시작 기둥
     * @param mid   보조 기둥
     * @param to    목표 기둥
     */
    public static void hanoi(int n, char from, char mid, char to) {
        // 원판이 1개일 때는 직접 이동
        if (n == 1) {
            System.out.println("원판 1을 " + from + "에서 " + to + "로 이동");
            return;
        }
        // 1. N-1개의 원판을 시작 기둥에서 보조 기둥으로 이동 (목표 기둥을 경유지 삼음)
        hanoi(n - 1, from, to, mid);
        // 2. 가장 큰 N번째 원판을 시작 기둥에서 목표 기둥으로 이동
        System.out.println("원판 " + n + "을 " + from + "에서 " + to + "로 이동");
        // 3. 보조 기둥에 있는 N-1개의 원판을 목표 기둥으로 이동 (시작 기둥을 경유지 삼음)
        hanoi(n - 1, mid, from, to);
    }
}
