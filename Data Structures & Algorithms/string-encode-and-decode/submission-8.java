class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for(String str : strs){
            String length  = String.valueOf(str.length());
            sb.append(length);
            sb.append("#");
            sb.append(str);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();

        int i = 0;

        while(i < str.length()){
            int j = i;

            while(str.charAt(j) != '#'){
                j++;
            }

            Integer length = Integer.valueOf(str.substring(i, j));

            int start = j + 1;
            int end = start + length;

            String word = str.substring(start, end);
            i = end;

            list.add(word);
        }

        return list;
    }
}
