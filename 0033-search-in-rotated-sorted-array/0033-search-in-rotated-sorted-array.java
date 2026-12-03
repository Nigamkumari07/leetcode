class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int lo = 0,hi = n-1;
        while(lo<=hi){
            int mid = (lo+hi)/2;
            if(nums[mid] == target){
                return mid;
            }
            //suppose left is sorted
            if(nums[lo]<=nums[mid]){
            //tar lie in left part of mid,so elim rgt part& go to left part of mid
               if(nums[lo]<=target && target<=nums[mid]){
                     hi = mid-1;
               }
               else{//tar li in rght part,so elimi left part& go to rgt part of mid
                lo = mid+1;
               }
            }
            else{//rgt part is sorted
            //tar lie in rgt part,so elim left part of mid & go to rgt part
                if(nums[mid]<= target && target<=nums[hi]){
                      lo = mid+1;
                }
                else{//tar lie in left part,so go to left part of mid & elim rtpart
                      hi = mid-1;
                }
            }
            

            
        }
        return -1;
        
    }
}