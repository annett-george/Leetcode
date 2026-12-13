class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder("");
        int i=0;
        while(i<s.length()){
            str.append(s.charAt(i));
            i++;
            if(i<s.length() && Character.isDigit(s.charAt(i))){
                str.append(shift(s.charAt(i-1),s.charAt(i)));
                i++;
            }
        }
        return str.toString();
        
    }
    public char shift(char ch, char x){
        int y = x-'0';
        return (char)(ch+y);
    }
}