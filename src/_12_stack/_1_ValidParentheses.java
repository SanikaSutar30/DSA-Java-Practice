package _12_stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/** LeetCode 20: Valid Parentheses. Input contains only ()[]{}. */
public class _1_ValidParentheses {

    // Approach 1: Brute force using repeated string replacement.
    // TC: O(n^2), SC: O(n) peak auxiliary space.
    public static boolean stringReplacement(String s) {
        while (s.contains("()") || s.contains("[]") || s.contains("{}")) {
            // Remove adjacent matching pairs until no more remain.
            s = s.replace("()", "");
            s = s.replace("[]", "");
            s = s.replace("{}", "");
        }
        return s.isEmpty();
    }

    // Approach 2: StringBuilder, deleting adjacent matching pairs.
    // TC: O(n^2) due to shifting after deletions, SC: O(n).
    public static boolean stringBuilder(String s) {
        StringBuilder sb = new StringBuilder(s);
        int i = 0;
        while (i < sb.length() - 1) {
            char first = sb.charAt(i);
            char second = sb.charAt(i + 1);
            if ((first == '(' && second == ')') ||
                (first == '[' && second == ']') ||
                (first == '{' && second == '}')) {
                sb.delete(i, i + 2);
                // Revisit the preceding position after deleting the pair.
                i = Math.max(0, i - 1);
            } else {
                i++;
            }
        }
        return sb.length() == 0;
    }

    // Approach 3: Traditional Stack, store opening brackets.
    // TC: O(n), SC: O(n).
    public static boolean stackApproach(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                    (ch == ']' && top != '[') ||
                    (ch == '}' && top != '{')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    // Approach 4: Stack + HashMap (accepted LeetCode approach).
    // TC: O(n), SC: O(n); the map has only three entries.
    public static boolean stackHashMap(String s) {
        Map<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put(']', '[');
        map.put('}', '{');

        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (map.containsKey(ch)) {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (top != map.get(ch)) return false;
            } else {
                stack.push(ch);
            }
        }
        return stack.isEmpty();
    }

    // Approach 5: ArrayDeque as stack, store expected closing brackets.
    // TC: O(n) amortized, SC: O(n).
    public static boolean arrayDeque(String s) {
        if (s.length() % 2 != 0) return false;

        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                stack.push(')');
            } else if (ch == '[') {
                stack.push(']');
            } else if (ch == '{') {
                stack.push('}');
            } else if (stack.isEmpty() || stack.pop() != ch) {
                return false;
            }
        }
        return stack.isEmpty();
    }

    // Approach 6: Primitive char array as a custom stack.
    // TC: O(n), SC: O(n). Avoids Character boxing and collection overhead.
    public static boolean customStack(String s) {
        if (s.length() % 2 != 0) return false;

        char[] stack = new char[s.length()];
        int top = -1;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                stack[++top] = ')';
            } else if (ch == '[') {
                stack[++top] = ']';
            } else if (ch == '{') {
                stack[++top] = '}';
            } else if (top == -1 || stack[top--] != ch) {
                // Short-circuit evaluation prevents access at index -1.
                return false;
            }
        }
        return top == -1;
    }

    private static void check(String approach, boolean actual, boolean expected) {
        if (actual != expected) {
            throw new AssertionError(approach + ": expected " + expected
                    + ", got " + actual);
        }
        System.out.println(approach + ": " + actual + " PASS");
    }

    public static void main(String[] args) {
        String[] inputs = {"()", "()[]{}", "(]", "([])", "{[()]}", "{[(])}",
                "(((", "())", "", "]", "([)]", "((()))", "}{", "[{}]()"};
        boolean[] expected = {true, true, false, true, true, false,
                false, false, true, false, false, true, false, true};

        // Compare all six solutions on sample inputs and edge cases.
        for (int i = 0; i < inputs.length; i++) {
            String s = inputs[i];
            System.out.println("\nTest " + (i + 1) + ": " + s);
            check("String replacement", stringReplacement(s), expected[i]);
            check("StringBuilder", stringBuilder(s), expected[i]);
            check("Stack", stackApproach(s), expected[i]);
            check("Stack + HashMap", stackHashMap(s), expected[i]);
            check("ArrayDeque", arrayDeque(s), expected[i]);
            check("Custom stack", customStack(s), expected[i]);
        }

        // Large nested input: run only the linear-time approaches.
        String nested = "(".repeat(5000) + ")".repeat(5000);
        check("Large Stack", stackApproach(nested), true);
        check("Large Stack + HashMap", stackHashMap(nested), true);
        check("Large ArrayDeque", arrayDeque(nested), true);
        check("Large custom stack", customStack(nested), true);

        System.out.println("\nAll 88 checks passed.");
    }
}
