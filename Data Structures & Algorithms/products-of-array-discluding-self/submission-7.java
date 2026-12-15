class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        int[] result = new int[nums.length];

        int prefix = 1;

        for(int i = 0; i < result.length; i++){
            if(i == 0){
                result[i] = prefix;
            }
            result[i] = prefix;
            prefix *= nums[i];
        }

        int suffix = 1;

        for(int i = result.length - 1; i >= 0; i--){
            if(i == result.length - 1){
                suffix = nums[i];
            }else{
                result[i] *= suffix;
                suffix *= nums[i];
            }


        }

        return result;
    }
}  

/*
Solution
Using the array approach: 
. Each index in the array should store the product of all indexes to the left of it.
[1, 2, 3, 4, 5] after the first pass -> [1, 1, 2, 6, 24]
. Each index in the array should now store the product of all indexes to the right of it.
[1, 2, 3, 4, 5] after the second pass -> [120, 60, 20, 5, 1]

So the product of the extremes would be the result at the extremes multiplied by 1. 
The real trick comes to when it is not at the bounds. Then we start multiplying it with the second array.
Lets put that into code, put we can do it in one pass
-> First we build the results array
-> Then we iterate through the other side and multiply it by what is at the right in the original array.
-. Now to put into code
*/
