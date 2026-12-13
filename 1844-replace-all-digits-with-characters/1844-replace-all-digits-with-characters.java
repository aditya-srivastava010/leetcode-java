class Solution {
    static char shift(int no, char c) {
        return (char)(c + no);
    }

    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        int n = s.length();

        for(int i = 0; i < n; i++) {
            char ch = s.charAt(i);

            if(i % 2 != 0 && Character.isDigit(ch)) {
                int num = ch - '0';
                sb.append(shift(num, s.charAt(i-1)));
            }
            else {
                sb.append(ch);
            }
        }

        return sb.toString();
    }
}