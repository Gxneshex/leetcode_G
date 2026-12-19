class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        for(String word:words){
            if(word.length()>s.length()-i) return false;
            for (char ch : word.toCharArray()) {
                if (s.charAt(i) != ch) return false;
                ++i;
                }
                if(i==s.length()) return true;
            }
            return false;
    }
}