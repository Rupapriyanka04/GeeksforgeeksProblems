class Solution {
    public int longestKSubstr(String s,int k) {
        int[] freq=new int[26];
        int l=0,max=-1,d=0;
        for(int r=0;r<s.length();r++){
            int ch=s.charAt(r)-'a';
            if(freq[ch]++==0) 
                d++;
            while(d>k){
                int left=s.charAt(l)-'a';
                freq[left]--;
                if(freq[left]==0) 
                    d--;
                l++;
            }
            if(d==k) 
               max=Math.max(max,r-l+1);
        }
        return max;
    }
}