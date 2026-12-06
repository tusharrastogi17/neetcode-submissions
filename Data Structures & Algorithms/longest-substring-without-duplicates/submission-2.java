class Solution {
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> map = new HashMap<>();
        int maxLen=0;
        int l=0;
        for(int i=0; i<s.length(); i++){
            Character c = s.charAt(i);
            
            if(map.containsKey(c)){
                l= Math.max(l, map.get(c)+1);
            }
            map.put(c, i);
            maxLen=Math.max(maxLen, i-l+1);
        }
        
        return maxLen;
        
    }
}
