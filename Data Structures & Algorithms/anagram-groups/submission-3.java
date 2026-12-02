class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

       Map<String, List<String>> ans = new HashMap<>();

        for(String s: strs){

            int arr[] = new int[26];
            for(Character c: s.toCharArray()){
                arr[c-'a']++;
            }
            String key = Arrays.toString(arr);
            ans.putIfAbsent(key, new ArrayList<>());
            ans.get(key).add(s);
        }
        return new ArrayList<>(ans.values());
    }
}
