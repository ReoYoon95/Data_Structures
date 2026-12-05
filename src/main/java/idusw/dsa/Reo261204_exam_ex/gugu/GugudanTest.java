package idusw.dsa.Reo261204_exam_ex.gugu;

public class GugudanTest {
    public static void main(String[] args) { // 자바 애플리케이션의 시작 : main()

        int i; // int형의 변수 선언, 프로그래밍 언어가 제공하는 기본 자료형
        Gugudan gugudan; // Gugudan 클래스형의 참조 변수 선언, 클래스형은 사용자 정의 자료형
        gugudan= new Gugudan(); // 필요한 객체를 클래스로부터 생성&초기화(생성자 활용),
        // 배정 (=, assignment)
        gugudan.printUsingCol(5);// 객체를 참조하는 참조 변수(gugudan)를 활용하여 객체를 사용
        //gugudan.printUsingRow(1);// 참조 변수(4byte) 는 객체에 대한 리모컨과 같은 기능을 가짐

        //new Gugudan().printUsingCols();  // 익명 클래스로 부터 객체를 생성하여 호출, 재사용 불가
        //new Gugudan().printUsingRows();
    }
}
