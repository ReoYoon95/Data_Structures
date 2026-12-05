package idusw.dsa.Reo261204_exam_ex.list;

public class ListTest {
    public static void main(String[] args) {
        String[] strings = new String[10];
        for (int i = 0; i < strings.length; i++) {
            strings[i] = "Wish" + i;
        }

        // 9개짜리 리스트 - 배열로 구현
        String[] nine = new String[9];
        int j = 0;
        for (int i = 0; i < strings.length; i++) {
            if(i != 4) {// 5번째는 0부터 시작하는 인덱스 기준 4인 원소
                nine[j] = strings[i]; // i가 9인경우 strings 가능한 인덱스, nine은 0 ~ 8 인덱스만 가능
                j++; // j-i : 0-0, 1-1, 2-2, 3-3, 4-5, 5-6, 6-7, 7-8, 8-9
            }
        }

        for (int i = 0; i < strings.length; i++) { // .length 속성은 배열의 크기(원소 수)를 값으로 가짐
            System.out.println(strings[i] + "을 이루다");
        }

        for (int i = 0; i < nine.length; i++) {
            System.out.println(nine[i] + "을 이루다");
        }
    }
}
