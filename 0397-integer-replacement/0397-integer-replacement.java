class Solution {
    public int integerReplacement(int n) {
        return helper(0,n);
    }
    public int helper(int count,long n){
        if(n==1)
        return count;
        while(n!=1){
        if(n%2==0)
        return helper(count+1,n/2);
        else
        return Math.min(helper(count+1,n+1),helper(count+1,n-1));
    }
    return count;
        }
}