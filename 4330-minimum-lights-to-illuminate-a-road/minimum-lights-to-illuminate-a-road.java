class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
  

        int curr[]=new int[n];

        for(int i=0;i<n;i++){
            int k=lights[i];
            if(k==0) continue;

            int l=Math.max(0,i-k);
            int r=Math.min(n-1,i+k);

            curr[l]+=1;
            if(r+1<n) curr[r+1]-=1;
        }

        for(int i=1;i<n;i++){
            curr[i]+=curr[i-1];
        }

        int ans=0;

        for(int i=0;i<n;i++){
            if(curr[i]==0){
                ans++;
                i+=2;
            }
        }

        return ans;
    }
}