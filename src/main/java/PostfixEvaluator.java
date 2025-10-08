package edu.umn.d.cs1632;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public final class PostfixEvaluator {
    private PostfixEvaluator() {}

    // Evaluates a legal postfix expression made of integers and + - * / ; tokens.
    // Integer division for '/'.
    public static int evaluate(List<Token> tokens) {
        Deque<Integer> stack = new ArrayDeque<>();

        for (Token tok : tokens) {
            if (tok == null) continue;

            if (tok instanceof OpToken) {
                char op = (char) ((OpToken) tok).getOperator();
                switch (op) {
                    case '+' -> stack.push(stack.pop() + stack.pop());
                    case '-' -> {
                        int b = stack.pop();
                        int a = stack.pop();
                        stack.push(a - b);
                    }
                    case '*' -> stack.push(stack.pop() * stack.pop());
                    case '/' -> {
                        int b = stack.pop();
                        int a = stack.pop();
                        stack.push(a / b); // integer division
                    }
                    case ';', '.' -> {
                        // end-of-equation marker(s): ignore for math
                    }
                    default -> throw new IllegalArgumentException("Unknown operator: " + op);
                }
            } else {
                // Non-operator token => integer operand
                int val = Integer.parseInt(tok.getTokenString().trim());
                stack.push(val);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalStateException("Illegal postfix expression: leftover stack size " + stack.size());
        }
        return stack.pop();
    }
}
