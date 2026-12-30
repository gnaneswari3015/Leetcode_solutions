class Solution {
    public List<String> generateParenthesis(int n) {
        ArrayList<String> res=new ArrayList<String>();
        gs(n,"",0,0,res);
        return res;
    }
    void gs(int n,String str,int open,int close,ArrayList<String> res){
        if(str.length()==2*n){
            res.add(str);
            return;
        }
        if(open<n){
            gs(n,str+"(",open+1,close,res);
        }
        if(close<open){
            gs(n,str+")",open,close+1,res);
        }
    }
}