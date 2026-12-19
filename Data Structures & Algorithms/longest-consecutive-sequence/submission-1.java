class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();

        for(int num : nums){
            numSet.add(num);
        }


        int maxSoFar = 0;

        for(Integer num : numSet){

            if(numSet.contains(num -1)) continue;

            int currentStreak = 1;
            int currentNum = num;

            while(numSet.contains(currentNum + 1)){
                currentStreak++;
                currentNum++;
            }

            maxSoFar = Math.max(maxSoFar, currentStreak);
        }

        return maxSoFar;
    }
}
