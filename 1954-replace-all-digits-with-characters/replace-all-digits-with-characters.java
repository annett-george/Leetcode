class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder("");
        int i=0;
        while(i<s.length()){
            str.append(s.charAt(i));
            i++;
            if(i<s.length() && Character.isDigit(s.charAt(i))){
                str.append((char)(s.charAt(i-1)+(s.charAt(i)-'0')));
                i++;
            }
        }
        return str.toString();
        
    }
}