class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
            if(i%2 == 0){
                sb.append(s.charAt(i));
            }else{
                int prev = (int)s.charAt(i-1);
                int n = s.charAt(i) - '0';
                if(prev+n <= 122){
                    sb.append((char)(prev+n));
                }else{
                    sb.append('z');
                }
            }
        }
        return sb.toString();
    }
}