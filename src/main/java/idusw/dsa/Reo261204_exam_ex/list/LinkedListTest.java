package idusw.dsa.Reo261204_exam_ex.list;

import java.util.LinkedList;

public class LinkedListTest {
    public static void main(String[] args) {
        LinkedList<String> stringLinkedList = new LinkedList<>();

        for(int i = 0; i < 10; i++) {
            stringLinkedList.add("linked " + i); // 맨 뒤에 추가(append)
        }
        for(int i = 0; i < stringLinkedList.size(); i++) { // size() : list가 저장할 수 있는 원소 수 반환
            System.out.printf("%s ", stringLinkedList.get(i));
        }
        System.out.println();
        //System.out.println(stringLinkedList.subList(3, 5));
        System.out.println("Test : " + new LinkedListTest().mySubListLast(stringLinkedList,5));
        //System.out.println(new LinkedListTest().mySubList(stringLinkedList, 3, 4));
        stringLinkedList.remove(4); // 원소가 삭제 : 오버헤드가 적음
        stringLinkedList.add(4, "haha"); // 지정한 인덱스 위치에 추가
        for(int i = 0; i < stringLinkedList.size(); i++) { // size() : list가 저장할 수 있는 원소 수 반환
            System.out.printf("%s ", stringLinkedList.get(i));
        }
    }
    // static : 정적 메소드로 선언, 메모리 상주, 객체를 생성하지 않고 바로 사용이 가능
    public LinkedList<String> mySubList(LinkedList<String> stringLinkedList, int start, int end) {
        LinkedList<String> retLinkedList = new LinkedList<>();

        for(int i = start; i < end; i++) {
            retLinkedList.add(stringLinkedList.get(i));
        }

        return retLinkedList;
    }
    public LinkedList<String> mySubListLast(LinkedList<String> stringLinkedList, int position) {
        LinkedList<String> retLinkedList = new LinkedList<>();

        for(int i = 0; i < position; i++) {
            retLinkedList.add(stringLinkedList.get(i));
        }

        return retLinkedList;
    }
}
