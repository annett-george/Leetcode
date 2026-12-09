class Solution {
    public String longestWord(String[] words) {
        Arrays.sort(words);
        TreeSet<String> set = new TreeSet<>();
        set.add("");
        for(String str: words){
            String temp = str.substring(0,str.length()-1);
            if(set.contains(temp)){
                set.add(str);
            }
        }
        String res="";
        int len=0;
        for(String str: set){
            if(str.length()>len){
                len=str.length();
                res=str;
            }
        }
        return res;
    }
}