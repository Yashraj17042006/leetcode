class Solution {
    public int addDigits(int num) {
        return helper(num,0);
    }
    public int helper(int num,int sum){
        if(num==0)
        return (sum<10)? sum: helper(sum,0);
    return helper(num/10,sum+(num%10));
}
}