class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        String[] arr = {s,t};
        
        int n = s.length();
        int m = t.length();

        int[] pre = new int[n+1];
        int[] suf = new int[n+1];
        int j=0;
        for(int i=0; i<n; i++){
            while(j<m && s.charAt(i) != t.charAt(j)) j++;
            if(j == m){
                while(i < n) pre[++i] = m+1;
                break;
            }
            pre[i+1] = ++j;
        }
        j=m-1;
        suf[n]=m;
        for(int i=n-1; i>=0; i--){
            while(j >= 0 && s.charAt(i) != t.charAt(j)) j--;
            if(j<0){
                while(i >= 0) suf[i--] = -1;
                break;
            }
            suf[i] = j--;
        }
        if(pre[n] <= m) return true;
        for(int i=0; i<n; i++){
            if(pre[i] <= suf[i+1] -1) return true;
        }
        return false;
            
    }
}
