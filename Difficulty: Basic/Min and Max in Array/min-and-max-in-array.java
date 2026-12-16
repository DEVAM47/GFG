class Solution {
    public int maxi(int i,int[] arr,int max){
        if(i==arr.length) return max;
        return maxi(i+1,arr,Math.max(arr[i],max));
    }
    
    public int minimum(int i,int[] arr,int min){
        if(i==arr.length) return min;
        return minimum(i+1,arr,Math.min(arr[i],min));
    }
    public ArrayList<Integer> getMinMax(int[] arr) {
        // code Here
        ArrayList<Integer> ans=new ArrayList<>();
        int min=minimum(0,arr,Integer.MAX_VALUE);
        int max=maxi(0,arr,Integer.MIN_VALUE);
        ans.add(min);
        ans.add(max);
        return ans;
    }
}
