package idusw.dsa.Reo261204_exam_ex;

public class MyStackTest {
    public static void main(String[] args) {
        LinkedStack<String> stack = new LinkedStack<>();
        stack.push("작업1");
        stack.push("작업2");
        stack.push("작업3");
        stack.push("작업4");
        stack.push("작업5");

        // 취소 2번
        stack.pop();
        stack.pop();

        // 작업 추가
        stack.push("작업6");
        stack.push("작업5");
        stack.push("작업7");

        while (!stack.isEmpty()){
            System.out.println(stack.pop());
        }
    }
}
