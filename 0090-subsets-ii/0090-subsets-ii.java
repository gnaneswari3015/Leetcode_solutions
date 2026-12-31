class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        ss(nums,0,new ArrayList<>(),res);
        return res;
    }
   void ss(int nums[],int idx,ArrayList<Integer> curr,List<List<Integer>> res){
        if(idx==nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[idx]);
        ss(nums,idx+1,curr,res);
        curr.remove(curr.size()-1);
        while(idx<nums.length-1 && nums[idx]==nums[idx+1])
        idx++;
        ss(nums,idx+1,curr,res);
    }
}