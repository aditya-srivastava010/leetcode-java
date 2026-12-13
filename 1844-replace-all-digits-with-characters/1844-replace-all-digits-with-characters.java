class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for(int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if(i % 2 != 0 && Character.isDigit(ch)) {
                int num = ch - '0';
                int st=s.charAt(i-1);
                sb.append((char)(st+ num));
            }
            else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}