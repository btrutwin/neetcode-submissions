class Solution {
    List<String> result = new ArrayList<>();
    Map<Character, String> map = Map.of(
    '2', "abc",
    '3', "def",
    '4', "ghi",
    '5', "jkl",
    '6', "mno",
    '7', "pqrs",
    '8', "tuv",
    '9', "wxyz"
);
    public List<String> letterCombinations(String digits) {
        if(digits.isEmpty()){
            return result; 
        }
        backtrack(digits, "", 0);
        return result; 
    }

    private void backtrack(String digits, String current, int index) {
        // base case: have a string that's as long as digits. has to be unique, so add to result
        if (index == digits.length()) {
            result.add(current);
            return;
        }

        // for each char, we need to explore all possibilities in map
        char num = digits.charAt(index);
        String letters = map.get(num); // letters are the chars the digit could map to

        for (int i = 0; i < letters.length(); i++) {
            char next = letters.charAt(i); // next letter to add to substring
            current += next;
            backtrack(digits, current, index + 1); // explore all possibilities from here
            current =
                current.substring(0, current.length() - 1); // remove last decision and continue loop
        }
    }
}
