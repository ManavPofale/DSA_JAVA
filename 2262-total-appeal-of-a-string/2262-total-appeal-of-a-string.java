class Solution {
    public long appealSum(String s) {
        int n=s.length();
        int[] lp = new int[26];
        for(int i=0;i<26;i++){
            lp[i]=-1;
        }
        long total=0;
        long current=0;
        for(int i=0;i<n;i++){
            int c=s.charAt(i)-'a';
            current+=i-lp[c];
            lp[c]=i;
            total+=current;
        }
        return total;
    }
}