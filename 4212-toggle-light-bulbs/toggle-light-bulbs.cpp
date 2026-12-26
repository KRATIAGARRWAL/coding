class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulbs) {
        vector<int> ans;
        int arr[101]={0};
        for(int i=0;i<bulbs.size();i++){
            if(arr[bulbs[i]]==0){
                arr[bulbs[i]]=1;
            }
            else if(arr[bulbs[i]]==1){
                arr[bulbs[i]]=0;
            }
        }

        for(int i=0;i<=100;i++){
            if(arr[i]==1){
                ans.push_back(i);
            }
        }

        return ans;
        
    }
};