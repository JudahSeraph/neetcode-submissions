class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);

        List<List<Integer>> lists = new ArrayList<>();

        for(int i = 0; i < nums.length - 2; i++){
            if(nums[i] > 0) break;
            if(i > 0 && nums[i] == nums[i - 1]){
                continue;
            }
            int p = i + 1;
            int q = nums.length - 1;
            int target = -nums[i];
            while(p < q){
                int sum = nums[p] + nums[q];
                if(target == sum){
                    List<Integer> list = new ArrayList<>(List.of(nums[i], nums[p], nums[q]));
                    lists.add(list);
                    p++;
                    q--;
                    while(p < q && nums[p] == nums[p-1]){
                        p++;
                    }
                }else if(sum < target){
                    p++;
                }else{
                    q--;
                }


            }
        }

        return lists;
    }
}
