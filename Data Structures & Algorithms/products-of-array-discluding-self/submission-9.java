class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];

        int prefix = 1;

        for (int i = 0; i < result.length; i++) {
            if (i == 0) {
                result[i] = 1;
                prefix *= nums[i];
            } else {
                result[i] = prefix;
                prefix *= nums[i];
            }
        }

        int suffix = 1;
        for(int i = nums.length - 1; i >= 0; i--){
            if(i == nums.length -1){
                suffix *= nums[i];
            }else{
                result[i] *= suffix;
                suffix *= nums[i];
            }
        }

        return result;
    }
}
