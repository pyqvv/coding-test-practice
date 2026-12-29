import java.util.*;

class Solution {
    public int[] solution(int n, String[] words) {
        int[] answer = new int[2];
        
        int p = 2; // p 번째 사람
        int t = 1; // t 번째 차례
        
        List<String> list = new ArrayList<>();
        list.add(words[0]);
        
        for(int i = 1; i < words.length; i++) {
            
            list.add(words[i]);
            
            // 등장했던 단어를 또 말한 상황
            int j;
            for(j = 0; j < list.size() - 1; j++) {
                if (list.get(j).equals(words[i])) {
                    answer[0] = p;
                    answer[1] = t;
                    return answer;
                }
            }
            
            // 앞사람이 말한 단어의 마지막 문자로 시작하는 단어가 아닌 상황
            String last = list.get(j - 1);
            if (last.charAt(last.length() - 1) != words[i].charAt(0)) {
                answer[0] = p;
                answer[1] = t;
                return answer;
            } else {
                if (p == n) {
                    p = 1;
                    t++;
                } else p++;
            }  
        }

        return answer;
    }
}