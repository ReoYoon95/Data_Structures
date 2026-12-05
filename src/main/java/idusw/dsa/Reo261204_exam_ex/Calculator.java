package idusw.dsa.Reo261204_exam_ex;

public class Calculator { // 2개의 실수 값에 대하여 사칙연산, 클래스 이름은 대문자로 시작
    double result; // (클래스) 멤버 변수, 변수 이름은 소문자, $, _로 시작, 대문자/소문자/숫자를 사용할 수 있음
    double op1, op2; // 멤버 변수

    public Calculator() {
        // 디폴트 생성자
    }

    public Calculator(double op1, double op2) {
        // 생성자 - 매개변수(argument)가 있는 경우
        this.op1 = op1;
        this.op2 = op2;
    }

    public double sum() {
        result = op1 + op2;
        return result;
    }
    public double substract() {
        result = op1 - op2;
        return result;
    }
    public double multiply() {
        result = op1 * op2;
        return result ;
    }
    public double divide() {
        if(op2 != 0) {
            result = op1 / op2;
            return result;
        }
        else
            return 0.0; // 무한대 , 0은 정수 리터럴, 0.0은 실수형 리터럴
    }
}
