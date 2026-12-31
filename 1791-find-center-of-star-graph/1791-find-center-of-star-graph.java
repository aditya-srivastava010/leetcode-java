class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int row = edges.length;
        int cols = edges[0].length;

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < cols; j++) {
                map.put(edges[i][j], map.getOrDefault(edges[i][j], 0) + 1);
            }
        }
        int maxFreq = 0;
        int ans = -1; 
        for (int k : map.keySet()) {
            int freq = map.get(k);
            if (freq > maxFreq) {
                maxFreq = freq;
                ans = k;
            }
        }

        return ans;
    }
}