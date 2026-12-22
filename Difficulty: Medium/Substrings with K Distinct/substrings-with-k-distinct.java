class Solution {
    int countSubstr(String s,int k) {
        return m(s,k)-m(s,k-1);
    }

    int m(String s,int k) {
        int[] freq=new int[26];
        int l=0,count=0,d=0;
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
            count+=r-l+1;
        }
        return count;
    }
}