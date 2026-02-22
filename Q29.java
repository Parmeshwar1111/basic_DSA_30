import java.util.Stack;

public class Q29 {


    public static boolean isBalanced(String expr) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < expr.length(); i++) {
            char ch = expr.charAt(i);

            // Push opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } 
            // Handle closing brackets
            else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {
                    return false; // No opening bracket
                }
                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    return false; // Mismatched bracket
                }
            }
        }

        // If stack is empty, all brackets matched
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String expr1 = "{[()]}";
        String expr2 = "{[(])}";
        String expr3 = "((()))";
        String expr4 = "([)]";

        System.out.println(expr1 + " -> " + isBalanced(expr1)); // true
        System.out.println(expr2 + " -> " + isBalanced(expr2)); // false
        System.out.println(expr3 + " -> " + isBalanced(expr3)); // true
        System.out.println(expr4 + " -> " + isBalanced(expr4)); // false
    }
}

  
