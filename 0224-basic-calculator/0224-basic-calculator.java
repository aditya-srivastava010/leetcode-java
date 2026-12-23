class Solution {
    public int calculate(String s) {
        Stack<Integer> st = new Stack<>();
        int number = 0;
        int result = 0;
        int sign = 1;

        for (int i = 0; i < s.length(); i++) {

            if (Character.isDigit(s.charAt(i))) {

                number = 10 * number + (s.charAt(i) - '0');

            } 
            else if (s.charAt(i) == '+') {

                result += sign * number;
                number = 0;
                sign = 1;

            } 
            else if (s.charAt(i) == '-') {

                result += sign * number;
                number = 0;
                sign = -1;

            } 
            else if (s.charAt(i) == '(') {

                st.push(result);
                st.push(sign);

                result = 0;
                number = 0;
                sign = 1;

            } 
            else if (s.charAt(i) == ')') {

                result += sign * number;
                number = 0;

                int top = st.pop();
                result *= top;

                top = st.pop();
                result += top;
            }
        }

        result += sign * number;

        return result;
    }
}