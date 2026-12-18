class Solution {
    public int maxArea(int[] height) {
        /*int max=0,area;
        for(int i=0;i<height.length;i++){
            for(int j=i+1;j<height.length;j++){
                if(height[i]<height[j])
                area=(j-i)*(height[i]);
                else
                area=(j-i)*(height[j]);
                if(area>max)
                    max=area;
            }
        }
        return max;*/
        int i=0,j=height.length-1,area,max=0;
        while(i<j){
            if(height[i]<height[j]){
                area=(j-i)*height[i];
                i++;
            }
            else{
                area=(j-i)*height[j];
                j--;
            }
            if(area>max)
                    max=area;
        }
        return max;
 }
}