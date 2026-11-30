class Solution {
public:
    vector<int> partitionLabels(string s) {
        unordered_map<char,int> lastind;
        for(int i=0;i<s.size();i++){
            lastind[s[i]]=i;
        }
        int partitionStart=0;
        int partitionEnd=-1;
        vector<int> ans;
        for(int i=0;i<s.size();i++){
            if(lastind[s[i]] > partitionEnd){
                partitionEnd=lastind[s[i]];
            }
            if(i == partitionEnd){
                int data=(partitionEnd-partitionStart)+1;
                ans.push_back(data);
                partitionStart=i+1;
                partitionEnd=-1;
            }
        }
        return ans;
    }
};
