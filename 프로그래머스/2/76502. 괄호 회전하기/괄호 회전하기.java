import java.util.*;

class Solution {
    public int solution(String s) {
        int answer = 0;
        
        for(int x = 0; x < s.length(); x++) {
            
            Deque<Character> d = new ArrayDeque<>();
            for(int i = 0; i < s.length(); i++) {
                d.addLast(s.charAt(i));
            }
            
            for(int y = 0; y < x; y++) {
                Character temp = d.removeFirst();
                d.addLast(temp);
            }
            
            Deque<Character> stack = new ArrayDeque<>();
            while(!d.isEmpty()){
                Character temp = d.removeFirst();
                if(temp == '(' || temp == '{' || temp == '[')
                    stack.push(temp);
                else {
                    if (stack.isEmpty()) {
                        stack.push(temp);
                        break;
                    }
                    if (temp == ')') {
                        if (stack.peek() != '(') break;
                        stack.pop();
                    } else if (temp == ']') {
                        if (stack.peek() != '[') break;
                        stack.pop();
                    } else if (temp == '}') {
                        if (stack.peek() != '{') break;
                        stack.pop();
                    }
                }
            }
            
            if (stack.isEmpty() && d.isEmpty()) answer++;
        }
        
        return answer;
    }
}