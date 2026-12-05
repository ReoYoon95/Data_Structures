package idusw.dsa.Reo261204_exam_ex;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main { // 클래스 이름 Main
    static void main() { // 메소드 이름 main(), 자바 애플리케이션의 시작 지점(메소드)
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        IO.println(String.format("Hello and welcome!"));

        // 단일행 주석(comment) : 개발자에게 코드에 대한 설명을 하는데 사용, 실행되지 않음

        // 클래스(객체에 대한 정의, 설계)로부터 객체를 생성하고(메모리 영역 중 힙에 생성)
        // calculator라는 참조 변수에 배정
        Calculator calculator = new Calculator(30.0, 5.0); // new와 생성자로 객체 초기화 & 생성
        /*
            이 문장에서 '+'는 연결 연산자임,
            앞의 자료 값과 뒷 자료 값을 연결(필요시 형변환, double -> 실수 문자열)
        */
        // calculator 라는 참조 변수가 참조하는 객체의 sum() 메소드를 호출
        IO.println("더하기 결과 : " + calculator.sum());

        IO.println("빼기 결과 : " + calculator.substract());

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            IO.println("i = " + i);
        }
    }
}
