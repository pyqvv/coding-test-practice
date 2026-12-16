import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        
        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 0; i < progresses.length; i++) {
            int until_finish = (100 - progresses[i]) / speeds[i];
            if ((100 - progresses[i]) % speeds[i] != 0)
                q.offer(until_finish + 1);
            else
                q.offer(until_finish);
        }
        
        List<Integer> list = new ArrayList<>();
        
        int i = 1;
        int temp = q.poll();
        list.add(1);
        
        while(!q.isEmpty()) {
            if(temp < q.peek()) {
                list.add(1);
                i++;
                temp = q.poll();
            } else {
                list.set(i - 1, list.get(i-1) + 1);
                q.poll();
            }
        }
        
        int[] answer = new int[list.size()];
        for(int j = 0; j < list.size(); j++) {
            answer[j] = list.get(j);
        }
        
        return answer;
    }
}