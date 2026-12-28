package phase3;

public class ValidParentheses {
    public static boolean isValid(String s){
        char[] stack = new char[s.length()];
        int top = -1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // Push opening brackets
            if (c == '(' || c == '{' || c == '[') {
                stack[++top] = c;
            } else {
                // Closing bracket: stack must not be empty
                if (top == -1) return false;

                char open = stack[top--]; // pop

                // Check if it matches the closing bracket
                if (c == ')' && open != '(') return false;
                if (c == '}' && open != '{') return false;
                if (c == ']' && open != '[') return false;
            }
        }

        // All opening brackets must be closed
        return top == -1;
    }

    public static void main(String[] args) {
        String[] tests = {"()[]{}", "{[]}", "(]", "([)]", "((", ")", ""};
        for (String test : tests) {
            System.out.println("\"" + test + "\" -> " + isValid(test));
        }
    }
}
