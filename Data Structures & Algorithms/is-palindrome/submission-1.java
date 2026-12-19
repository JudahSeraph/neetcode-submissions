class Solution {
    public boolean isPalindrome(String str) {
        
        int p = 0;
        int q = str.length() - 1;

        while(p < q){
            while(p < q && !Character.isLetterOrDigit(str.charAt(p))){
                p++;
            }

            while(p < q && !Character.isLetterOrDigit(str.charAt(q))){
                q--;
            }

            if(Character.toLowerCase(str.charAt(p)) != Character.toLowerCase(str.charAt(q))) return false;
            p++;
            q--;
        }

        return true;
    }
}
