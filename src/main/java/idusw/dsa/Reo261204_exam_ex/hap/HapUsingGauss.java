package idusw.dsa.Reo261204_exam_ex.hap;

public class HapUsingGauss {
    private int from, to; // 필드, 인스턴스 변수, private 접근 수정자, 클래스 안에서만 접근하여 사용할 수 있도록 허용
    public HapUsingGauss(int start, int end) {
        // Hap -> HapUsingLoop : 생성자는 클래스 이름과 동일, 반환 유형(return type) 이 없음, 객체 초기화
        from = start;
        to = end;
    }
    // return type : int, 해당 범위의 수들의 합
    public int sum() {
        return (from + to) * (to - from + 1) / 2; // 개선된 알고리즘 : 합 * 갯수 / 2
    }
}
