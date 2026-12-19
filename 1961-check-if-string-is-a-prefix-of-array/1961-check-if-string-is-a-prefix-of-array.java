class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        StringBuilder str=new StringBuilder();
        for(String word:words){
            str.append(word);
            if(str.length()>s.length())
                return false;
            if(str.toString().equals(s))
                return true;
        }
        return false;
    }
}