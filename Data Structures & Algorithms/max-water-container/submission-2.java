class Solution {
    public int maxArea(int[] heights) {
        int max = 0;
        int j = heights.length - 1;
        int i = 0;
        while (i < j) {
            int area = Math.min(heights[i], heights[j]) * (j - i);
            max = Math.max(max, area);

            if(heights[j] > heights[i]){
                i++;
            }else{
                j--;
            }
        }
        return max;
    }
}

// Modus Operandi
/*
fix two pointers at the end of the array
keep moving each and keep a list of max so far.
*/
