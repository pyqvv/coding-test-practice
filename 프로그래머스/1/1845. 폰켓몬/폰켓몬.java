import java.util.*;

class Solution {
    public int solution(int[] nums) {
        
        Set<Integer> hashSet = new HashSet<>();
        
        for(int n : nums) {
            hashSet.add(n);
        }
        
        if (hashSet.size() < (nums.length / 2))
            return hashSet.size();
        
        return nums.length / 2;
    }
}