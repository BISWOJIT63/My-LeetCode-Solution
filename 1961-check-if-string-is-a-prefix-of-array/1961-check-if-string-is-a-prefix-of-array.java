class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int k = words.length;
        String sb = "";
        for(int i = 0; i < k ;i++){
            if(sb.length() >= n) continue;
            String ss = words[i];
            sb = sb+ss;
        }
        return s.equals(sb);
    }
}