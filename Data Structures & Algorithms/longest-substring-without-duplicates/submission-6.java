class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxCount = 0;
        int count = 0;
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            if (map.get(s.charAt(i)) == null) {
                count++;
                map.put(s.charAt(i), i);
            } else {
                maxCount = Math.max(count, maxCount);
                char k = s.charAt(i);
                count = i - map.get(s.charAt(i));
                Iterator<Character> it = map.keySet().iterator();
                while (it.hasNext()) {
                    Character key = it.next();
                    if (map.get(key) < map.get(k)) {
                        it.remove();
                    }
                }
                map.put(s.charAt(i), i);
            }
        }

        return Math.max(count, maxCount);
    }
}