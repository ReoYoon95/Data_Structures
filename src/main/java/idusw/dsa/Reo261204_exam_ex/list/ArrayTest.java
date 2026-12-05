package idusw.dsa.Reo261204_exam_ex.list;

public class ArrayTest {
    public static void main(String[] args) {
        // String 형 배열, 각 원소는 String 형 객체임 , String : 문자열을 효과적으로 다루기 위해 정의한 클래스
        String[] companies = { "SSG", "LG", "KT", "키움", "KIA", "NC", "롯데", "삼성", "두산", "한화"}; // 배열 객체 생성, 초기화 후 참조변수에 배정
        String[] teams = { "랜더스", "트윈스", "위즈", "히어로즈", "타이거즈", "다이노스", "자이언츠", "라이온즈", "베어스", "이글스"};

        System.out.print("회사명" + "\n");
        for(int i = 0; i < 10; i++){ // 배열의 시작은 0번 인덱스
            System.out.printf("%s \t", companies[i]);
        }

        System.out.print("\n" + "팀이름" + "\n"); // +는 연결(concatenation) 연산자,
        // 자바 배열 객체는 lengths 필드를 가지고 있으며, 배열의 크기
        for(int i = 1; i < teams.length; i=i+2){ // 자바 배열은 객체로 처리, 클래스를 실체화 한 것, 필드, 메소드를 가질 수 있음
            System.out.printf("%s \t", teams[i]);
        }
        System.out.print("\n" + "개선된 for 문 사용" + "\n");
        for(String t : teams){ // 배열, 컬렉션, iterator 인터페이스를 구현한 객체
            System.out.printf("%s \t", t);
        }
        int count = 1;
        for(int i = 1; i < 1000; i++) { // 총 반복 횟수
            if(i % 3 == 0) { // 3의 배수 조건
                System.out.print(i + ", ");
                if (count++ >= 10) { // 출력 개수 제한 조건
                    break;
                }
            }
        }

    }
}
