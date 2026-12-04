class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length-1;
        while(low<high){
            int mid = low + (high-low)/2;

            if(nums[mid]>nums[high]){
                low = mid +1;
            }else{
                high = mid;
            }
        }

        return binarySearch(nums,0,low-1,target) + binarySearch(nums,low,nums.length-1,target) + 1;
    }
    public int binarySearch(int[] arr,int start,int end,int target){
        int low = start;
        int high = end;
        while(low<=high){
            int mid = low + (high-low)/2;

            if(arr[mid]==target){
                return mid;
            }else if(arr[mid]<target){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        return -1;
    }
}
