class Solution {
    List<List<String>> result = new ArrayList<>();
    public List<List<String>> partition(String s) {
        backtrack(s, new ArrayList<>(), 0, 0);
        return result;
    }

    private void backtrack(String s, List<String> subs, int start, int end) {
        // once we're at last char in s, char if last substring is palindrome. If it is, add to list
        if (start == s.length()) {
            result.add(new ArrayList<>(subs));
            return;
        }

        if (end == s.length()) { // at the end, but last isn't a current palindrome
            return;
        }
        String current = s.substring(start, end + 1);

        // decision 1: see if we're at a current palindrome. If yes, end substring and go to next
        if (isPalindrome(current)) {
            // end substring here, and start new one at the next index
            subs.add(current);
            backtrack(s, subs, end + 1, end + 1);
            subs.remove(subs.size() - 1); // remove the decision we just made to continue
        }

        // decision 2: add to current substring
        backtrack(s, subs, start, end + 1);
    }

    private boolean isPalindrome(String substring) {
        int left = 0;
        int right = substring.length() - 1;
        while (left < right) {
            if (substring.charAt(left) != substring.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

/* Need to build this from start of the word. Can decide to end the substring and continue
exploring, or add onto the substring. We should never end the substring if it's not currently a
palindrome. To add the list, we only need to check if the last substring is a palindrome, since we
should never allow a non palindromic substring to be created before it.

*/