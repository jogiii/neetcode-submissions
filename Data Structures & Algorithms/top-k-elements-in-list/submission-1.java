class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for(int num : nums){
            freq.put(num, freq.getOrDefault(num, 0) +1);
        }
        List<List<Integer>> buckets = new ArrayList<>();
        for(int i=0;i<=nums.length;i++){
            buckets.add(new ArrayList<>());
        }

        for(Map.Entry<Integer, Integer> entry : freq.entrySet()){
            //array se list us freq ki us position ke list nikali
            List<Integer> list = buckets.get(entry.getValue());
            //fir us position pe key daal di
            // jaise 1 3 baar hai to buckets[3] = [1, ...]
            list.add(entry.getKey());
        }
        int[] result = new int[k];
        int index = 0;
        for(int f = nums.length; f > 0 && index < k; f--){
            for(int num : buckets.get(f)){
                result[index++] = num;
                if(index == k){
                    return result;
                }
            }
        }
        return result;
    }
}
