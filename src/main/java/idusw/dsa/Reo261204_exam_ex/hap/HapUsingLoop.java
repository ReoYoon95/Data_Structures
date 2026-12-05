package idusw.dsa.Reo261204_exam_ex.hap;

public class HapUsingLoop {
    private int from, to; // 필드, 인스턴스 변수, private 접근 수정자, 클래스 안에서만 접근하여 사용할 수 있도록 허용
    public HapUsingLoop(int start, int end) {
        // Hap -> HapUsingLoop : 생성자는 클래스 이름과 동일, 반환 유형(return type) 이 없음, 객체 초기화
        from = start;
        to = end;
    }
    public int sum() { // public : 접근 수정자, 모든 사용자가 접근하여 사용할 수 있도록 허용
        int result = 0;
        for(int i = from; i <= to; i++)
            result = result + i;
        return result;
    }
}
