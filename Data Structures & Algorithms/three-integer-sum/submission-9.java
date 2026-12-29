class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> numList = new ArrayList<>();

        Arrays.sort(nums);

        for(int i = 0; i < nums.length; i++){
            if(i > 0 && nums[i - 1] == nums[i]) continue;
            if(nums[i] > 0) break;
            int target = -nums[i];
            int p = i + 1;
            int q = nums.length - 1;

            while(p < q){
                if(nums[p] + nums[q] == target){
                    List<Integer> tempList = new ArrayList<>(List.of(nums[i], nums[p], nums[q]));
                    numList.add(tempList);
                    p++;
                    q--;
                    while(p < q && nums[p] == nums[p - 1]){
                        p++;
                    }
                    while(p < q && nums[q] == nums[q + 1]){
                        q--;
                    }
                }else if(nums[p] + nums[q] < target){
                    p++;
                }else{
                    q--;
                }
            }
        }

        return numList;

    }
}
