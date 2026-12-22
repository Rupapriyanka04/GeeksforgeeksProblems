class Solution {
    int search(String pat,String txt) {
        int[] f=new int[26];
        int[] w=new int[26];
        int k=pat.length(),count=0;
        for(int i=0;i<k;i++){
            f[pat.charAt(i)-'a']++;
            w[txt.charAt(i)-'a']++;
        }
        if(Arrays.equals(f,w)) 
            count++;
        for(int r=k;r<txt.length();r++){
            w[txt.charAt(r)-'a']++;
            w[txt.charAt(r-k)-'a']--;
            if(Arrays.equals(f,w)) 
                count++;
        }
        return count;
    }
}