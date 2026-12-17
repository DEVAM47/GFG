class Solution {
    public void helper(int i,StringBuilder str,String s,ArrayList<String> ans){
        if(i>=s.length()){
            ans.add(new String(str.toString()));
            return;
            
        }
        str.append(s.charAt(i));
        helper(i+1,str,s,ans);
        str.deleteCharAt(str.length()-1);
        helper(i+1,str,s,ans);
    }
    public List<String> powerSet(String s) {
        // Code here
        ArrayList<String> ans=new ArrayList<>();
        StringBuilder str=new StringBuilder();
        helper(0,str,s,ans);
        Collections.sort(ans);
        return ans;
    }
}