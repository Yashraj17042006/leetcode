class Solution {
        int sum=0;
        int mul=1;
    int helper(int n){
        if(n==0) return mul-sum;
        int rem=n%10;
        mul*=rem;
        sum+=rem;
        return helper(n/10);
    }
    public int subtractProductAndSum(int n) {
        return helper(n);}
}