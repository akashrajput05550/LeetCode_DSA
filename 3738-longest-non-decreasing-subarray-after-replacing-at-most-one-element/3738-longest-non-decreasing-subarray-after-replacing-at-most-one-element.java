class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        if(n<=1){
            return n;
        }
        int nums1[] = new int[n];
        nums1[0] =1;
        int maxlen=1;
        for(int i=1; i<n; i++ ){
            if(nums[i] >= nums[i-1]){
                nums1[i] = nums1[i-1] +1;
                
            }
            else{
                nums1[i] =1;
            }
            maxlen = Math.max(maxlen, nums1[i]);
        }
        int nums2[] = new int[n];
        nums2[n-1]= 1;
        for(int i=n-2; i>=0; i--){
            if(nums[i] <= nums[i+1]){
                nums2[i] =nums2[i+1] + 1;
                
            }
            else{
                nums2[i]=1;
            }
        }
        if(n>1){
            maxlen=Math.max(maxlen, 1+nums2[1]);
        }

        if(n>1){
            maxlen =Math.max(maxlen, nums1[n-2] + 1);
        }
        for(int i=1; i<n-1; i++){
            if(nums[i-1] <= nums[i+1]){
                maxlen =Math.max(maxlen, nums1[i-1] + 1+ nums2[i+1]);
            }
            else{
                maxlen =Math.max(maxlen, nums1[i-1] +1);
                maxlen= Math.max(maxlen, 1 + nums2[i+1]);
            }
        }
        return maxlen;
    }
}