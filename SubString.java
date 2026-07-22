import java.util.*;

class SubString{

    static int longestValidParentheses(String str){

        int n = str.length();
        int maxLength = 0;


        Stack<Integer> stack = new Stack<>();
        stack.push(-1);


        for (int i = 0; i < n; i++) {

            if (str.charAt(i) == '(') {
                stack.push(i);
            } else {
                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(i);
                } else {
                    maxLength = Math.max(maxLength, i - stack.peek());
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        
        String str1 = "(()";

        String str2 = ")()())";

        String str3 = "";

        System.out.println("longest valid parentheses substring of `" + str1 + "` is: " + longestValidParentheses(str1));
        System.out.println("longest valid parentheses substring of `" + str2 + "` is: " + longestValidParentheses(str2));
        System.out.println("longest valid parentheses substring of `" + str3 + "` is: " + longestValidParentheses(str3));

        
    }

}