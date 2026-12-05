package idusw.dsa.Reo261204_exam_ex;

import java.util.Random;

public class MyArrayListTest {
    public static void main(String[] args) {
        MyArrayList list = new MyArrayList();
        Random random = new Random();
        for(int i = 0; i < 10; i++) // 원소는 총 10개
            list.append(random.nextInt(50)); // 0 ~ 49까지 랜덤 값을 원소의 값으로 지정
        System.out.println(list.toString()); // MyArrayList 클래스는 Object의 toString() 메소드를 재정의
        // toString() : 리스트의 원소들의 값을 [1,2,3,4,5,6,7] 문자열을 반환
        // 자바에서 모든 클래스는 Object 클래스로 부터 상속 받음
        // Object Class : hashCode(), equals(), toString() ... 메소드가 정의되어 있음
        // 기본 toString() : 객체에 대한 클래스 정보@식별번호
        System.out.println("최대값은 : " + list.getMaxIdx() + " + 1번째 원소로 값은 " + list.getMaxValue());
        System.out.println("최소값은 : " + list.getMinIdx() + " + 1번째 원소로 값은 " + list.getMinValue());
        System.out.println("subList(4, 7) : " + list.subList(4, 7)); // 4 ~ 7번 인덱스 까지

        MyArrayList list2 = list.cloneList();
        System.out.println(list2.toString());

        String str = "Induk University";
        System.out.println(str.substring(4, 8));  // 4번째 ~ 7번째 인덱스에 해당하는 문자열을 반환
    }
}
