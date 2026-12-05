package idusw.dsa.Reo261204_exam_ex;

public class ReverseString {
    public static void main(String[] args)
    {
        char[] charArray = {'C', 'O', 'M', 'S', 'O'};
        char[] reversedChar = new char[charArray.length];
        for(int i = 0; i < charArray.length; i++) {
            reversedChar[i] = charArray[charArray.length - i - 1]; // length - 1 , length - 2
            // charArray[4 -> 0] 을 각가 reversedChar [0 --> 4]
        }
        for(int i = 0; i < reversedChar.length; i++) {
            System.out.print(reversedChar[i]);
        }
        String input = "Induk University";
        String reversed = new ReverseString().reverse(input);
        System.out.println(input + "을 순서뒤집기를 하면 : " + reversed);
    }
    public String reverse(String s) {
        //Stack<Character> stack = new Stack<>(); // resizable 함, JCF(Java Collection Framework)에서 제공하는 Stack
        LinkedStack<Character> stack = new LinkedStack<>();
        for (int i = 0; i < s.length(); i++){            // I -> y
            stack.push(s.charAt(i)); // charAt(i) : i인덱스에 해당하는 문자, push() : 스택의 가장 위에 원소를 넣기
        }
        String output = "";
        while (!stack.isEmpty()){            // y -> I
            output += stack.pop(); // 스택의 가장 위에 있는 원소를 가져오는 연산
        }
        return output;
    }
}
