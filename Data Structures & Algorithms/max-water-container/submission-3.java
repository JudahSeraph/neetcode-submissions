class Solution {
    public int maxArea(int[] heights) {
        int maxSoFar = 0;

        int p = 0;
        int q = heights.length - 1;

        while(p < q){
            int length = q - p;
            maxSoFar = Math.max(maxSoFar, Math.min(heights[p], heights[q]) * length);
            if(heights[p] < heights[q]){
                p++;
            }else{
                q--;
            }
        }
        
        return maxSoFar;
    }
}
