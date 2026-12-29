
class Solution {
    int bs(int arr[],int target,int s,int e){
    if(s>e){
    return -1;
    }
    int mid=(s+e)/2;
    if(arr[mid]==target)
        return mid;
     if(arr[mid]<target)
        return bs(arr,target,mid+1,e);
    else
    return bs(arr,target,s,mid-1);
    }
    public int search(int[] nums, int target) {
        /*int low=0;
        int high=nums.length-1;
        while(low<=high){
            int mid=(low+high)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]<target){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return -1;*/
        return bs(nums,target,0,nums.length-1);
    }
}
 