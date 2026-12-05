class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for(String str : strs){
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.putIfAbsent(key, new ArrayList<>());
           List<String> temp = map.get(key);
           temp.add(str);
           map.put(key, temp);
        }
        return new ArrayList<>(map.values());
    }
}
