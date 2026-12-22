class Solution {
    public int smallestSubstring(String s) {
        int[] freq=new int[3];
        int l=0,min=Integer.MAX_VALUE,count=0;
        for(int r=0;r<s.length();r++){
            int ch=s.charAt(r)-'0';
            if(freq[ch]++==0) count++;
            while(count==3){
                min=Math.min(min,r-l+1);
                int left=s.charAt(l)-'0';
                freq[left]--;
                if(freq[left]==0) count--;
                l++;
            }
        }
        return min==Integer.MAX_VALUE?-1:min;
    }
}