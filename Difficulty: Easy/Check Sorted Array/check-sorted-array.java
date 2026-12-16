class Solution {
    public boolean check(int[] arr,int i,boolean flag){
        if(i==arr.length-1) return flag;
        if(!(arr[i+1]>=arr[i])) return false;
        return check(arr,i+1,flag);
    }
    public boolean isSorted(int[] arr) {
        // code here
        return check(arr,0,true);
    }
}