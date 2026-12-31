class Solution {

    String[] mp = {
        "", "", "abc", "def", "ghi", "jkl",
        "mno", "pqrs", "tuv", "wxyz"
    };

    public void helper(List<String> ans, StringBuilder t,
                       int i, String digits, int n) {

        if (t.length() == n) {
            ans.add(t.toString());
            return;
        }

        int num = digits.charAt(i) - '0';

        for (int j = 0; j < mp[num].length(); j++) {

            t.append(mp[num].charAt(j));

            helper(ans, t, i + 1, digits, n);

            t.deleteCharAt(t.length() - 1);
        }
    }

    public List<String> letterCombinations(String digits) {

        int n = digits.length();

        List<String> ans = new ArrayList<>();

        if (n == 0) return ans;

        StringBuilder t = new StringBuilder();

        helper(ans, t, 0, digits, n);

        return ans;
    }
}



































// class Solution {
//         private static final String[] keypad={
//             "","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"
//         };
//     public List<String> letterCombinations(String digits) {
//         List<String>result=new ArrayList<>();
//         if(digits==null || digits.isEmpty()){
//             return result;
//         }
//         backtrack(result,new StringBuilder(),digits,0);
//         return result;
//     }
//     private void backtrack(List<String>result,StringBuilder current,String digits,int index){
//         if(index=digits.length()){
//             result.add(current.toString());
//             return;0
//         }
//         String letters=keypad[digits.charAt(index)-'0'];

//     }
// }