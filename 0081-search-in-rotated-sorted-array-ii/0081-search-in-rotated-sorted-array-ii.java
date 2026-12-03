class Solution {
    public boolean search(int[] nums, int target) {
        int lo = 0,hi = nums.length-1;
        while(lo<=hi){
            int mid =(lo+hi)/2;
            if(nums[mid]== target){
                return true;
            }
            if(nums[lo]==nums[mid] && nums[mid]==nums[hi]){
                lo = lo+1;
                hi = hi-1;
                continue;//or bhi elem duplicate ho skte h unko check krne k liye
            }
            //left is sorted
            if(nums[lo]<=nums[mid]){
                if(nums[lo]<=target && target<=nums[mid]){
                    hi = mid-1;
                }
                else{
                    lo = mid+1;
                }

            }
            else{//if rgt part is sorted
                if(nums[mid]<=target && target<=nums[hi]){
                    lo = mid+1;
                }
                 else{
                    hi = mid-1;
                    }
            }
        }
        return false;
        
    }
}