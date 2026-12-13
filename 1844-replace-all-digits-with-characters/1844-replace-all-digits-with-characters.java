class Solution {
    public String replaceDigits(String s) {
        char []ch = s.toCharArray();
        for(int i = 1; i < s.length(); i+=2){
                int prev = (int)s.charAt(i-1);
                int n = s.charAt(i) - '0';
                if(prev+n <= 122){
                    ch[i] = (char)(prev+n);
                }else{
                    ch[i]='z';
                }
            }
        return new String(ch);
    }
}