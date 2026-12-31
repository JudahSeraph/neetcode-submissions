class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxCount = 0;
        int count = 0;
        HashSet<Character> set = new HashSet<>();

        for(int i = 0; i < s.length(); i++){
            if(set.add(s.charAt(i))){
                count++;
            }else{
                maxCount = Math.max(maxCount, count);
                set.clear();
                count = 0;
                char c = s.charAt(i);
                i--;
                while(c != s.charAt(i) && i > 0){
                    i--;
                }
            }
        }
        return Math.max(maxCount, count);
    }
}