
class Solution {
    public List<String> letterCombinations(String digits) {
        int n = digits.length();
        List<String> l = new ArrayList<>();
        if (n == 0) {
            return l;
        }
        String[] arr = {"abc", "def","ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        fun(digits, 0, "", arr, l);
        return l;
    }
    void fun(String digits, int i, String temp, String[] arr, List<String> l) {
        if (i == digits.length()) {
            l.add(temp);
            return;
        }
        int ch = digits.charAt(i)-'0';
        String s = arr[ch-2];
        for (int j = 0; j < s.length(); j++) {
            fun(digits, i + 1, temp + s.charAt(j), arr, l);
        }
    }
}
