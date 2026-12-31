class Solution {
    public boolean isPalindrome(String s) {

        for(int l=0, r=s.length()-1; l<=r; l++, r--){
            if(!Character.isLetterOrDigit(s.charAt(l))) {
                r++;
                continue;
            }

            if(!Character.isLetterOrDigit(s.charAt(r))){
                l--;
                continue;
            }

            if(Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
        }

        return true;
    }
}
