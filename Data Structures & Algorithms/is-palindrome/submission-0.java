class Solution {
    public boolean isPalindrome(String s) {
        int p = 0;
        int q = s.length() - 1;

        while(p < q){
            while(p < q && !Character.isLetterOrDigit(s.charAt(p))){
                p++;
            }
            while(p < q && !Character.isLetterOrDigit(s.charAt(q))){
                q--;
            }

            if(Character.toLowerCase(s.charAt(p)) != Character.toLowerCase(s.charAt(q))) return false;
            p++;
            q--;
        }

        return true;
    }
}


//keep two pointers
