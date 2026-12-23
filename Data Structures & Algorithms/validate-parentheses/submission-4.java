class Solution {
    public boolean isValid(String s) {
        HashMap<Character, Character> map  = new HashMap<>();

        char z = '[';
        char y = '{';
        char x = '(';

        map.put(x, ')');
        map.put(y, '}');
        map.put(z, ']');
        
        Deque<Character> stack = new ArrayDeque<>();

        for(char c : s.toCharArray()){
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
