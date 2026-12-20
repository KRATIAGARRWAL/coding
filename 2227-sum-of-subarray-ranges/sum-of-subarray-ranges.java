class Solution {
    public long subArrayRanges(int[] arr) {
        int n=arr.length;
        long sum=0;
        for(int i=0;i<n;i++){
            int min=arr[i];
            int max=arr[i];
            for(int j=i+1;j<n;j++){
                if(arr[j]<min)
                min=arr[j];
                if(arr[j]>max)
                max=arr[j];
                sum=((long)sum+max-min);
            }
        }
        return sum;
    }
}