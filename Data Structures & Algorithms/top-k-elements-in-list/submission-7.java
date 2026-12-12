class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> frequency = new HashMap<>();

        for(int num : nums){
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        List<Integer>[] bucket = (List<Integer>[]) new List[nums.length + 1];

        for(int i = 0; i < nums.length + 1; i++){
            bucket[i] = new ArrayList<>();
        }

        for(Integer key : frequency.keySet()){
            bucket[frequency.get(key)].add(key);
        }

        int index = 0;
        int[] topK = new int[k];
        for(int i = nums.length; i > 0 && index < k; i--){
            for(Integer n : bucket[i]){
                topK[index++] = n;
            }
        }

        return topK;
    }
}

/*
We use a hashmap to store the key and the count, you can use getordefalut
Then we initialize an array with arraylists. numbers and their counts are added to the arrayList at that index
*/