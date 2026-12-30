interface Calculate{
    int Add(int a,int b);
}
class Solution {
    public Add helperFunction() {
        // code here
        Add sum=(a,b)->a+b;
        return sum;
    }
}
