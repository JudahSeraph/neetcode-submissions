class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> map = new HashMap<>();

        char x = '{';
        char y = '[';
        char z = '(';
        map.put(x, '}');
        map.put(y, ']');
        map.put(z, ')');

        Deque<Character> stack = new ArrayDeque<>();
        
        char[] sArray = s.toCharArray();
        if(sArray.length % 2 == 1) return false;
        for(char c : sArray){
            if(c == x || c == y || c == z){
                  stack.push(c);
            }else{
                if(stack.isEmpty()) return false;
                char k = stack.pop();
                if(map.get(k) != c) return false;
            }
        }

        if(!stack.isEmpty()) return false;
        return true;
    }
}
