import java.util.TreeSet;

class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set = new TreeSet<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                set.add(ch - '0');
            }
        }
        
        if (set.size() < 2) {
            return -1;
        }
        
        return set.lower(set.last());
    }
}