class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans=new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < bulbs.size(); i++) {
            map.put(bulbs.get(i),map.getOrDefault(bulbs.get(i), 0) + 1);
        }
        for (int key : map.keySet()) {
             if(map.get(key)%2!=0){
                ans.add(key);
             }
        }
        Collections.sort(ans);
    return ans;
    }
}