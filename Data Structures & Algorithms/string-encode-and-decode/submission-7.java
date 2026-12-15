class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb  = new StringBuilder();

        for(String str : strs){
            String length = String.valueOf(str.length());
            sb.append(length);
            sb.append("#");
            sb.append(str);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        ArrayList<String> result  = new ArrayList<>();

        int i = 0;

        while(i < str.length()){
            int j = i;
            
            while(str.charAt(j) != '#'){
                j++;
            }

            Integer length = Integer.parseInt(str.substring(i, j));
            Integer start = j + 1;
            Integer end = start + length;
            String word = str.substring(start, end);
            result.add(word);

            i = end;

        }

        return result;
    }
}
