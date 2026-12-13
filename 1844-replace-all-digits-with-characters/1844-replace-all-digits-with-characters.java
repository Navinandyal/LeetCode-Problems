class Solution {
    public String replaceDigits(String s) {
        StringBuilder res=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(Character.isLetter(s.charAt(i)))
                res.append(s.charAt(i));
            else
                res.append(shift(s.charAt(i-1),s.charAt(i)-'0'));
        }
        return res.toString();
    }
    private char shift(char c,int n){
        return (char)(c+n);
    }
}