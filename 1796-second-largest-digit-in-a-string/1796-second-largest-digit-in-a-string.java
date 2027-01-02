class Solution {
    public int secondHighest(String s) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                int digit = ch - '0';
                map.put(digit, map.getOrDefault(digit, 0) + 1);
            }
        }

        int largest = -1;
        int secl= -1;
        for (int key : map.keySet()) {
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