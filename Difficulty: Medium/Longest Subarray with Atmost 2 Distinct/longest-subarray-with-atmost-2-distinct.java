class Solution {
    public int totalElements(int[] arr) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        int l=0,max=0;
        for(int r=0;r<arr.length;r++){
            hm.put(arr[r],hm.getOrDefault(arr[r],0)+1);
            while(hm.size()>2){
                int ch=arr[l];
                hm.put(ch,hm.get(ch)-1);
                if(hm.get(ch)==0) hm.remove(ch);
                l++;
            }
            max=Math.max(max,r-l+1);
        }
        return max;
    }
}