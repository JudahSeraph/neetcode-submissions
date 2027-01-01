class Solution {
    public int lengthOfLongestSubstring(String s) {
        int length = 0, count = 0;
        int stale = 0;

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++){
            if(!map.keySet().contains(s.charAt(i)) || map.get(s.charAt(i)) < stale){
                map.put(s.charAt(i), i);
                count++;
            }else{
                length = Math.max(length, count);
                stale = map.get(s.charAt(i));
                count = i - stale;//?
                map.put(s.charAt(i), i);
                
            }
        }
        return Math.max(length, count);
    }
}
