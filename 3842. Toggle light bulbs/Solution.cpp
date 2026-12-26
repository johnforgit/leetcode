class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulbs) {
        vector<bool> on(101, false);
        vector<int> ans;
        for (const int& bulb : bulbs) {
            on[bulb] = !on[bulb];
        }
        for (int i = 1; i <= 100; ++i) {
            if (on[i]) {
                ans.push_back(i);
            }
        }
        return ans;
    }
};



// runtime - 0ms
class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulbs) {
        int arr[100]={0};
        vector<int> ans;
        int n=bulbs.size();
        for(int i=0;i<n;i++){
            arr[bulbs[i]-1]++;
        }
        for(int i=0;i<100;i++){
            if(arr[i]%2!=0)
                ans.push_back(i+1);
        }
        sort(ans.begin(),ans.end());
        return ans;
    }
};


// runtime - 1ms
class Solution {
public:
    vector<int> toggleLightBulbs(vector<int>& bulb) {
        int n = bulb.size();
        set<int>st;
        vector<int>ans;
        vector<bool>check (100, false);
        for(int i =0;i<n;i++){
            if(check[bulb[i]]==false ){
                check[bulb[i]]= true;
            }else if(check[bulb[i]]==true){
                check[bulb[i]]=false;
            }
        }
         for( int i =0;i<n;i++){
            if(check[bulb[i]]==true){
                st.insert(bulb[i]);

            }
         }
         for(auto it :st){
            ans.push_back(it);
         }
          sort( ans.begin(),ans.end());
         return ans;
        
    }
};