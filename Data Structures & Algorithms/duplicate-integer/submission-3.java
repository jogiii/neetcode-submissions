class Solution {
    public boolean hasDuplicate(int[] nums) {
       Set<Integer> seen = new HashSet<>();
        for(int num : nums){
           if(!seen.add(num)){
                return true; // Agar add karte waqt false return hua, iska matlab duplicate hai
           }
        }
        return false;

        
    }
}