class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                int digit = ch - '0';
                set.add(digit);
            }
        }

        int largest = -1;
        int secl= -1;
        for (int key : set) {
            if (key > largest) {
                secl = largest;
                largest = key;
            } else if (key > secl && key < largest) {
                secl= key;
            }
        }
        return secl;
    }
}