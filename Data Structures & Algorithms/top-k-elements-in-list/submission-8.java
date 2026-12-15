class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        
        List<Integer>[] bucket  = new List[nums.length + 1];

        for(int i = 0; i < bucket.length; i++){
            bucket[i] = new ArrayList<>();
        }

        for(Integer key : map.keySet()){
            bucket[map.get(key)].add(key);
        }

        int index = 0;
        int[] result = new int[k];
        for(int i = bucket.length -1; i > 0 && index < k; i--){
            for(Integer b : bucket[i]){
                result[index++] = b;
            }
        }

        return result;
    }
}

//path
/*
Use a HashMap to store frequencies.
Read those frequencies into a bucket
Start reading the bucket from the last array
*/
