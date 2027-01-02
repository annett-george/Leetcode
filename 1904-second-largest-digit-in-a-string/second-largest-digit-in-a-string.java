class Solution {
    public int secondHighest(String s) {
        int res=-1;
        int max= -1;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int x = ch -'0';
                if(x>max){
                    res=max;
                    max=x;
                }
                else if(x>res && x<max){
                    res=x;
                }
            }
        }
        return res;
    }
}