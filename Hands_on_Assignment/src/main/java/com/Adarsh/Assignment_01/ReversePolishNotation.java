package com.Adarsh.Assignment_01;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class ReversePolishNotation {

    static int evaluateReversePolishNotation(String[] tokens){
        Deque<Integer> stack = new ArrayDeque<>();

        for(String token : tokens) {
            switch (token) {
                case "+":
                    stack.push(stack.pop() + stack.pop());
                    break;
                case "-":
                    stack.push(stack.pop() - stack.pop());
                    break;
                case "*":
                    stack.push(stack.pop() * stack.pop());
                    break;
                case "/":
                    int right = stack.pop();
                    int left = stack.pop();
                    stack.push(left / right);
                    break;
                default:
                    stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }

    public static void main(String agrs[]){

        String[] arr1 = {"2", "1", "+", "3", "*"};
        String[] arr2 = {"4", "13", "5", "/", "+"};

        System.out.print(Arrays.toString(arr1));
        System.out.println(" = " + evaluateReversePolishNotation(arr1));

        System.out.print(Arrays.toString(arr2));
        System.out.println(" = " + evaluateReversePolishNotation(arr2));

    }

}
