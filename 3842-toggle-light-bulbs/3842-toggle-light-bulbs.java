class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer>map=new HashMap<>();
        for(int bulb:bulbs){
            map.put(bulb,map.getOrDefault(bulb,0)+1);
        }
        
        List<Integer>ans=new ArrayList<>();

        for(Map.Entry<Integer,Integer>mp:map.entrySet()){
            if(mp.getValue()%2==1){
                ans.add(mp.getKey());
            }

        }
        Collections.sort(ans);
        return ans;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna