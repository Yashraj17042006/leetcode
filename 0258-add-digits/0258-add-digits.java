class Solution {
    public int addDigits(int num) {
        return helper(num,0);
    }
    public int helper(int num,int sum){
        if(num==0){
            if(sum<10)
            return sum;
        return helper(sum,0);
        }
    return helper(num/10,sum+(num%10));
}
}