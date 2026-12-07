class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int arr1[] = new int[26];
        int arr2[] = new int[26];
        int start=0;
        int end = s1.length();
        boolean flag=false;
        int left=0;

        for(int j=0; j<s1.length(); j++){
            arr1[s1.charAt(j)-'a']++;
        }

        for(int i=0; i<s2.length(); i++){
            arr2[s2.charAt(i)-'a']++;
            if((i-left+1) > end){
                arr2[s2.charAt(left)-'a']--;
                left++;
            }
            if(Arrays.equals(arr1,arr2)){
                return true;
            }
        }
        return false;
    }
}
