class Solution {
    public int characterReplacement(String s, int k) {

        int arr[] = new int[26];
        int maxL=0;
        int maxr=0, left=0;
        for(int i=0; i<s.length(); i++){

            arr[s.charAt(i)-'A']++;
            maxr = Math.max(maxr, arr[s.charAt(i)-'A']);
            if((i-left+1)-maxr >k){
                arr[s.charAt(left)-'A']--;
                left++;
            }

            maxL= Math.max(maxL, i-left+1);

        }
        return maxL;
    }
}
