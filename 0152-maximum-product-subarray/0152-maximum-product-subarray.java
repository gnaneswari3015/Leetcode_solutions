class Solution {
    public int maxProduct(int[] nums) {
        int max=nums[0];
        /*for(int i=1;i<nums.length;i++){
            prod*=nums[i];
            if(prod<nums[i]){
                prod=nums[i];
            }
            if(prod>max){
                max=prod;
            }
        }
        return max;*/
        for(int i=0;i<nums.length;i++){
           int  prod=1;
            for(int j=i;j<nums.length;j++){
                prod*=nums[j];
                if(prod>max){
                    max=prod;
                }
            }
        }
        return max;
    }
}