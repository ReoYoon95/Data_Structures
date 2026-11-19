package idusw.dsa.Reo261112;

public class StackTest {
    public static void main(String[] args) {
        System.out.println("=== 1. ArrayStack 테스트 ===");
        StackInterface<Integer> arrayStack = new ArrayStack<>(5);
        testStack(arrayStack);

        System.out.println("\n=== 2. LinkedStack 테스트 ===");
        StackInterface<Integer> linkedStack = new LinkedStack<>();
        testStack(linkedStack);
    }

    // 두 스택 모두 동일한 StackInterface를 구현했으므로 하나의 메서드로 공통 테스트 진행
    public static void testStack(StackInterface<Integer> stack) {
        // 1. 초기 상태 확인
        System.out.println("초기 isEmpty(): " + stack.isEmpty());
        System.out.println("빈 스택 top(): " + stack.top());
        System.out.println("빈 스택 pop(): " + stack.pop());

        // 2. 데이터 삽입 (push)
        System.out.println("\n[push: 10, 20, 30 실행]");
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println("삽입 후 isEmpty(): " + stack.isEmpty());
        System.out.println("현재 top(): " + stack.top());

        // 3. 데이터 추출 (pop) - LIFO(후입선출) 확인
        System.out.println("\n[pop 실행]");
        System.out.println("첫 번째 pop(): " + stack.pop());
        System.out.println("pop 이후 top(): " + stack.top());

        // 4. 전체 비우기 (popAll)
        System.out.println("\n[popAll 실행]");
        stack.popAll();
        System.out.println("popAll 이후 isEmpty(): " + stack.isEmpty());
        System.out.println("popAll 이후 top(): " + stack.top());
    }
}