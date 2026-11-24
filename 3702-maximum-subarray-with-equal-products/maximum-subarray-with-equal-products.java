class Solution {
    public int maxLength(int[] nums) {
        int n= nums.length;
        int arr[]=nums;
        int ans=0;
        for(int i=0;i<n;i++){
            int lcm=arr[i];
            int gcd=arr[i];
            int prod=1;
            for(int j=i;j<n;j++){
                prod=prod*arr[j];
                for(int k=lcm; k<=lcm*arr[j];k++){
                    if(k%lcm==0 && k%arr[j]==0){
                        lcm=k;
                        break;
                    }
                }
                for(int k= gcd; k>=1;k--){
                    if(gcd%k==0 && arr[j]%k==0){
                        gcd=k;
                        break;
                    }
                }
                System.out.println(i+" i "+j+" j "+lcm+" lcm "+gcd+" gcd "+prod);
                if(prod== lcm*gcd){
                    ans=Math.max(ans, j-i+1);
                }
            }
        }

        return ans;
    }
}