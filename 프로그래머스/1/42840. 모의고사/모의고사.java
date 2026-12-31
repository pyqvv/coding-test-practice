import java.util.*;

class Solution {
    public int[] solution(int[] answers) {
        
        Queue<Integer> s1 = new ArrayDeque<>(List.of(1, 2, 3, 4, 5));
        Queue<Integer> s2 = new ArrayDeque<>(List.of(2, 1, 2, 3, 2, 4, 2, 5));
        Queue<Integer> s3 = new ArrayDeque<>(List.of(3, 3, 1, 1, 2, 2, 4, 4, 5, 5));
        
        int[] scores = new int[3];
        
        for(int j = 0; j < answers.length; j++) {
            if (answers[j] == s1.peek()) scores[0] += 1;
            if (answers[j] == s2.peek()) scores[1] += 1;
            if (answers[j] == s3.peek()) scores[2] += 1;
            int t1 = s1.poll(); s1.offer(t1);
            int t2 = s2.poll(); s2.offer(t2);
            int t3 = s3.poll(); s3.offer(t3);
        }
        
        List<Integer> answer = new ArrayList<>();
        
        int max = scores[0];
        if (max < scores[1]) max = scores[1];
        if (max < scores[2]) max = scores[2];
        
        for(int i = 0; i < 3; i++) {
            if(scores[i] == max) {
                answer.add(i);
            }
        }
        
        int[] result = new int[answer.size()];
        for(int i = 0; i < answer.size(); i++) {
            result[i] = answer.get(i) + 1;
        }
        
        return result;
    }
}