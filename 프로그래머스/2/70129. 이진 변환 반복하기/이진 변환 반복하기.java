class Solution {
    public int[] solution(String s) {
        int[] answer = new int[2];
        
        while (!s.equals("1")) {
            String newS = s.replace("0", "");
            answer[1] += s.length() - newS.length();
            s = Integer.toBinaryString(newS.length());
            answer[0] += 1;
        }
        
        return answer;
    }
}