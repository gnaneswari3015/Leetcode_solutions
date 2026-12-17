class Solution {
    public void sortColors(int[] nums) {
        /* for(int i=0;i<nums.length-1;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]>nums[j]){
                   int temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp;
                }
            }
         }
         for(int i=0;i<nums.length;i++){
            System.out.print(nums[i]);
         }*/
         int low=0,mid=0;
         int high=nums.length-1;
         while(mid<=high){
            if(nums[mid]==0){
                int temp=nums[mid];
                nums[mid]=nums[low];
                nums[low]=temp;
                low++;
                mid++;
            }
            else if(nums[mid]==1){
                mid++;
            }
            else if(nums[mid]==2){
                int temp=nums[mid];
                nums[mid]=nums[high];
                nums[high]=temp;
                high--;
            }
            
                     }
                     for(int i=0;i<nums.length;i++){
                        System.out.print(nums[i]+" ");
                     }
    }
}