class Solution {
    public String minWindow(String s, String t) {

        int arr1[] = new int[128];
        int arr2[] = new int[128];
        int miss=t.length();
        int minLen= Integer.MAX_VALUE;
        int left=0;
        int start=0;

        for(int i=0; i<t.length(); i++){
            arr1[t.charAt(i)]++;
        }

        for(int j=0; j<s.length(); j++){
            Character ch= s.charAt(j);

            if(arr1[ch]>0){
                miss--;
            }
            arr1[ch]--;

            while(miss==0){
                if((j-left+1)<minLen){
                    minLen=j-left+1;
                    start=left;
                }
                Character lch=s.charAt(left);
                arr1[lch]++;
               
                if(arr1[lch]>0){
                    miss++;
                }
                left++;
            }

        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start+minLen);
        
    }
}
