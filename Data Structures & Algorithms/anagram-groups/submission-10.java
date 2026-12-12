class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> groups = new HashMap<>();

        for(String str : strs){

            char[] chars = new char[26];

            for(int i = 0; i < str.length(); i++){
                chars[str.charAt(i) - 'a']++;
            }

            String key = new String(chars);

            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<List<String>>(groups.values());
    }
}


/*
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> groups = new HashMap<>();

        for(String str : strs){

            char[] chars = new char[26];

            for(int i = 0; i < str.length(); i++){
                chars[str.charAt(i) - 'a']++;
            }

            String key = new String(chars);

            groups.computeIfAbsent(key, k -> new ArrayList<>().add(str));
        }

        return new ArrayList<List<String>>(groups.values);
    }
}

*/