import java.util.*;

class Solution
{
    public int solution(String s)
    {
        int answer = 0;
        Deque<Character> d1 = new ArrayDeque<>();
        Deque<Character> d2 = new ArrayDeque<>();
        
        for(int i = 0; i < s.length(); i++) {
            d2.addLast(s.charAt(i));
        }
        
        d1.addLast(d2.removeFirst());
        while(!d2.isEmpty()) {
            if(d1.peekLast() == d2.peekFirst()) {
                d1.removeLast();
                d2.removeFirst();
            } else {
                d1.addLast(d2.removeFirst()); 
            }
        }
        
        return d1.isEmpty() ? 1 : 0;
    }
}