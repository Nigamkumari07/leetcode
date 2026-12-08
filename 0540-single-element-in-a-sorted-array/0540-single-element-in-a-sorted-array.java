class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];
        if(nums[0]!= nums[1]) return nums[0];//1st elem hi single elem ho
        if(nums[n-1]!=nums[n-2]) return nums[n-1];//last elem hi single elem ho
        int lo = 0,hi = n-1;
        int mid=0;
        while(lo<=hi){
             mid = lo +(hi-lo)/2;
            if(nums[mid-1]!=nums[mid] && nums[mid]!=nums[mid+1]){//mid elem hi  single elem ho
             return nums[mid];}
             int f = mid, s = mid;
          if(nums[mid-1]==nums[mid]) {f = mid-1;}
          else//nums[mid+1]=nums[mid]
          s = mid+1;
          int leftcount = f-lo;
          int rightcount = hi-s;
          if(leftcount%2==0){//left m even no of elem h to mid k hm rigt m jayenge
            lo = s+1;}
            else{//rigt m even no of elem h to hm mid k left m jayenge
            hi = f-1;}
            
        }
       return nums[lo];
        
    }
}