package io.days;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.Stack;

public class Day13 {


    public static boolean isValid(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }

        Stack<Character> stack = new Stack<>();
        char[] inputCharArray = input.toCharArray();
        for (int i = 0; i <= inputCharArray.length - 1; i++) {
            // Last in first out
            char current = inputCharArray[i];
            if (current == '(') {
                stack.push('(');
            }

            if (current == '[') {
                stack.push('[');
            }

            if (current == '{') {
                stack.push('{');
            }

            if (stack.isEmpty()) {
                return false;
            }

            Character characterOnTop = stack.peek();
            boolean match = characterOnTop == '(' && current == ')';

            if (characterOnTop == '[' && current == ']') {
                match = true;
            }

            if (characterOnTop == '{' && current == '}') {
                match = true;
            }

            if (match) {
                stack.pop();
            }
        }
        return stack.empty();
    }

    public static boolean isValidClaude(String input) {
        if (input == null || input.isEmpty()) {
            return true;  // Most implementations consider empty string valid
        }

        ArrayDeque<Character> stack = new ArrayDeque<>();

        for (char current : input.toCharArray()) {
            // If it's an opening bracket, push to stack
            if (current == '(' || current == '[' || current == '{') {
                stack.push(current);
            }
            // If it's a closing bracket
            else if (current == ')' || current == ']' || current == '}') {
                // If stack is empty, no matching opening bracket
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                // Check if the popped bracket matches the current closing bracket
                if (current == ')' && top != '(' ||
                        current == ']' && top != '[' ||
                        current == '}' && top != '{') {
                    return false;
                }
            }
        }

        // If stack is empty, all brackets were matched
        return stack.isEmpty();
    }


    public static boolean isValidNaturalOrderUnusual(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }

        ArrayDeque<Character> top = new ArrayDeque<>();

        for (char current : input.toCharArray()) {
            // Natural order, we are supposed to encounter opening brackets
            if (current == '(' || current == '[' || current == '{') {
                top.push(current);
            }

            // it means we didn't encounter an opening bracket so it is not valid
            if (top.isEmpty()) {
                return false;
            }

            // if one closing bracket is matching we remove the corresponding opening bracket from the top
            if (top.peek() == '(' && current == ')'
                    || top.peek() == '[' && current == ']'
                    || top.peek() == '{' && current == '}') {

                top.pop();
            }
        }

        // if the bottom is reached after traversal the input is valid otherwise unmatched brackets remain and input is not valid
        return top.isEmpty();
    }

    public static boolean isValidNaturalOrder(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }

        Deque<Character> stack = new ArrayDeque<>();
        Map<Character, Character> matchingBrackets = Map.of(')', '(', ']', '[', '}', '{');

        for (char current : input.toCharArray()) {
            if (matchingBrackets.containsValue(current)) {
                // If it's an opening bracket, push it onto the stack
                stack.push(current);
            } else if (matchingBrackets.containsKey(current)) {
                // If it's a closing bracket, check for matching
                if (stack.isEmpty() || stack.pop() != matchingBrackets.get(current)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
