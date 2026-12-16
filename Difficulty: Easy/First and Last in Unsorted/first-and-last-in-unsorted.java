class Solution {
    public int start(int[] arr,int key,int i){
        if(i==arr.length) return -1;
        if(arr[i]==key) return i;
        return start(arr,key,i+1);
    }
    
    public int end(int[] arr,int key,int i){
        if(i==-1) return -1;
        if(arr[i]==key) return i;
        return end(arr,key,i-1);
    }
    public ArrayList<Integer> findIndex(int[] arr, int key) {
        int first=start(arr,key,0);
        ArrayList<Integer> ans=new ArrayList<>();
        
        int last=end(arr,key,arr.length-1);
        ans.add(first);
        ans.add(last);
        return ans;
        
        
    }
}; 