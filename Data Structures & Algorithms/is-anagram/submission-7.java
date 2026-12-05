class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }

        int[] count = new int[26]; // Assuming only lowercase letters a-z
        for(int i=0;i<s.length();i++){
            int sIndex = s.charAt(i) - 'a'; // 'a'->0, 'b'->1, ... 'z'->25
            int tIndex = t.charAt(i) - 'a';

            count[sIndex]++; // s ka letter: +1
            count[tIndex]--; // t ka letter: -1
        }

        for(int c : count){
            if(c !=0){
                return false;
            }
        }
        return true;

    }
}
