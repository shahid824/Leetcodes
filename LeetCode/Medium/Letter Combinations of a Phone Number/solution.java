import java.util.*;

class Solution {

    public List<String> letterCombinations(String digits) {

        List<String> result = new ArrayList<>();

        if (digits.length() == 0) {
            return result;
        }

        String[] mapping = {
            "", "", "abc", "def",
            "ghi", "jkl", "mno",
            "pqrs", "tuv", "wxyz"
        };

        backtrack(result, digits, mapping, 0, "");

        return result;
    }

    public void backtrack(List<String> result, String digits,
                          String[] mapping, int index, String current) {

        if (index == digits.length()) {
            result.add(current);
            return;
        }

        String letters = mapping[digits.charAt(index) - '0'];

        for (int i = 0; i < letters.length(); i++) {

            backtrack(result, digits, mapping,
                      index + 1, current + letters.charAt(i));
        }
    }
}