class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> complements = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            int complement = target - nums[i];

            if(complements.containsKey(complement)) return new int[] {complements.get(complement), i};

            complements.put(nums[i], i);
        }

        return new int[] {};
    }
}

/*
We iterate through the array and look at the number.
If the complement of the number is already in the map, we return the index we 
are currently in and the index of the number

e.g. [a, b, c, d, e, f, g, h, i]

once we get to f and we realize the complement is a, we return the index of a, therefore we need to keep a as the key and 
the index as the value

the complement of a number should be target - complement;
*/