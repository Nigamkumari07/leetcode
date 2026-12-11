class Solution {
    public int findMin(int[] nums) {
      int n=nums.length;
      int lo=0; int hi=n-1;int ans=Integer.MAX_VALUE;
      while(lo<=hi){
            int mid=(lo+hi)/2;
        if(nums[mid]==nums[lo]&& nums[mid]==nums[hi]){
            ans=Math.min(ans,nums[lo]);
            lo++;hi--;continue;
        }
        else if(nums[lo]<=nums[mid]){
            ans=Math.min(ans,nums[lo]);
            lo=mid+1;
        }
        else{
              ans=Math.min(ans,nums[mid]);
              hi=mid-1;
        }
      }  
      return ans;
    }
}