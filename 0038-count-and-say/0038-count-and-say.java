class Solution {
    public String countAndSay(int n) {
        return helper(n);
    }
    public String helper(int n){
        if(n==1)
        return "1";
    
     String prev = helper(n - 1);
        StringBuilder result = new StringBuilder();
        int count = 1;
        for (int i = 0; i < prev.length(); i++) {
            if (i + 1 < prev.length() && prev.charAt(i) == prev.charAt(i + 1)) {
                count++;
            } else {
                result.append(count).append(prev.charAt(i));
                count = 1;
            }
        }
        
        return result.toString();

}
}