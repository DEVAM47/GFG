class Solution {
    public int sum(int[] arr,int i,int sum){
        if(i==arr.length) return sum;
        return sum(arr,i+1,sum+arr[i]);
    }
    public int arraySum(int arr[]) {
        // code here
        return sum(arr,0,0);
    }
}
