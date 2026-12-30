class Solution {
    public int[] solution(int[] prices) {
        int[] answer = new int[prices.length];
        
        for(int i = 0; i < answer.length; i++) {
            int target = prices[i];
            for(int j = i + 1; j < answer.length; j++) {
                if (target <= prices[j]) {
                    answer[i] += 1;
                }
                else {
                    answer[i] += 1; break;
                }
            }
        }
        
        return answer;
    }
}