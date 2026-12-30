class Solution {
    public String solution(String s, int n) {
        String answer = "";
        
        char[] charArr = new char[s.length()];
        
        for (int i = 0; i < s.length(); i++) {
            char temp = s.charAt(i);
            if (temp == ' ') {
                charArr[i] = temp;
            } else {
                boolean upper;
                if (temp <= 'Z') upper = true;
                else upper = false;
                
                temp = (char)(temp + n);
                if (temp > 'Z' && upper == true) {
                    charArr[i] = (char)(temp - 26);
                } else if (temp > 'z') {
                    charArr[i] = (char)(temp - 26);
                } else {
                    charArr[i] = temp;
                }
            }
        }
        
        for(char c : charArr) {
            answer += c;
        }        
        return answer;
    }
}