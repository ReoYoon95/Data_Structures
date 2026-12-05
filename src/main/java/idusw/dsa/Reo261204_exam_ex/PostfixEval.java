package idusw.dsa.Reo261204_exam_ex;

public class PostfixEval {
    public static void main(String[] args) {
        String postfix =  "700 3 47 + 6 * - 4 /"; // 테스트 샘플 입력(후위 표현식)"12 6 + 3 2 * /";//
        System.out.println("Input string: " + postfix);
        int answer = evaluate(postfix);
        System.out.println("Answer: " + answer);
    }

    private static int evaluate(String p) {
        int A, B;
        //Stack<Integer> s = new Stack<>(); // java 에서 기본적으로 제공하는 자료구조
        ArrayStack<Integer> s = new ArrayStack<>();
        boolean digitPreviously = false;
        for (int i = 0; i < p.length(); i++) {
            char ch = p.charAt(i); // postfix의 번 문자. 번호는 0번부터.
            if (Character.isDigit(ch)) { // ch가 숫자
                if (digitPreviously == true) {
                    int tmp = s.pop();
                    tmp = 10 * tmp + (ch - '0');
                    s.push(tmp);
                } else s.push(ch - '0');
                digitPreviously = true;
            } else if (isOperator(ch)) { // ch가 연산자
                A = s.pop();
                B = s.pop();
                int val = operation(A, B, ch);
                s.push(val);
                digitPreviously = false;
            } else digitPreviously = false; // ch가 공백
        }
        return s.pop();
    }

    private static int operation(int a, int b, char op) { // 연산하기
        int val = 0;
        switch (op) {
            case '+':
                val = b + a;
                break;
            case '-':
                val = b - a;
                break;
            case '*':
                val = b * a;
                break;
            case '/':
                val = b / a; // a != 0 이어야 함  18 6 / -> 18 / 6
                break;
        }
        return val;
    }

    private static boolean isOperator(char ch) { // 연산자인가?
        return ch == '+' || ch == '-' || ch == '*' || ch == '/';
    }
}
