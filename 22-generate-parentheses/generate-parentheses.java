class Solution {
    public void solve(int n , List<String> ans , String s , int open, int close){
        if(s.length() == 2*n){
            ans.add(s);
            return;
        }
        if(open<n)
        solve(n,ans,s+"(" ,open+1,close);
        if(close<open)
        solve(n,ans,s+")" , open,close+1);
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        solve(n , ans , "",0,0);
        return ans;
    }
}