class Solution {
    public int findMin(int[] nums) {
        int lo = 0,hi = nums.length-1;
        int ans = Integer.MAX_VALUE;
        while(lo<=hi){
            int mid = (lo+hi)/2;
            if(nums[lo]<=nums[mid]){//left half sorted hai
                ans = Math.min(ans,nums[lo]);//take the smallest value & update karo ans
                lo= mid+1;//left sorted half ko elimin karo
            }
            else{//rht half sorted hai
                ans = Math.min(ans,nums[mid]);
                hi = mid-1;
            }
        }
        return ans;
        
    }
}