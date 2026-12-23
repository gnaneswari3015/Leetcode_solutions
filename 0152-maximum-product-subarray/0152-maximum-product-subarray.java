class Solution {
    public int maxProduct(int[] nums) {
        int max=nums[0],prod=nums[0],minprod=nums[0];
        for(int i=1;i<nums.length;i++){
             int a=nums[i];
             int b = prod * nums[i];
            int c = minprod * nums[i];

            prod = Math.max(a, Math.max(b, c));
            minprod = Math.min(a, Math.min(b, c));
            if(prod>max){
                max=prod;
            }
        }
        return max;
       /* int max=nums[0];
       for(int i=0;i<nums.length;i++){
           int  prod=1;
            for(int j=i;j<nums.length;j++){
                prod*=nums[j];
                if(prod>max){
                    max=prod;
                }
            }
        }
        return max;*/
    }
}