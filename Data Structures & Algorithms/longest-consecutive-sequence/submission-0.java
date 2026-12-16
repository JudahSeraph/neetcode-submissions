class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> numSet = new HashSet<>();

        for(int num : nums){
            numSet.add(num);
        }

        if(numSet.size() == 0) return 0;

        int maxSoFar = 0;
        for(int num : nums){    

            if(!numSet.contains(num - 1)){
                int currentStreak = 1;
                int currentNum = num;

                while(numSet.contains(currentNum + 1)){
                    currentStreak++;
                    currentNum++;
                }

                maxSoFar = Math.max(maxSoFar, currentStreak);
            }
        }

        return maxSoFar;
    }
}
