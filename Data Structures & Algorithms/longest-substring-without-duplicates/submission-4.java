class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxCount = 0;
        int count = 0;
        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            if(map.get(s.charAt(i)) == null){
                count++;
                map.put(s.charAt(i), i);
            }else{
                maxCount = Math.max(count, maxCount);
                i = map.get(s.charAt(i));
                count = 0;
                map.clear();
            }
        }

        return Math.max(count, maxCount);
    }
}