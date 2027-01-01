class Solution {
    public int characterReplacement(String s, int k) {
        int left=0,maxlength=0,difference=0;
        int arr[] = new int[26];
        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);
            arr[ch-'A']++;
            difference=Math.max(difference,arr[ch-'A']);
            if(right-left+1-difference>k){
                arr[s.charAt(left)-'A']--;
                left++;
            }
              if ((right - left + 1) - difference <= k) {
                maxlength= Math.max(maxlength, right - left + 1);
            }
        } 
        return maxlength;
    }
}