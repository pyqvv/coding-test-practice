class Solution {
    public int solution(int n) {
        
        String binary = Integer.toBinaryString(n);
        
        int target = 0;
        for(int i = 1; i < binary.length(); i++) {
            if(binary.charAt(i) == '1') 
                target++;
        }
        
        int j = 1;
        while(true) {
            String temp = Integer.toBinaryString(n + j);
            int count = 0;
            for(int i = 1; i < temp.length(); i++) {
                if(temp.charAt(i) == '1') 
                    count++;
            }
            if (count == target) return Integer.parseInt(temp, 2);
            j++;
        }
    }
}