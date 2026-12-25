class Solution {

    public boolean isPrefix(String ch, String s) {

        if (ch.length() > s.length())
            return false;

        for (int i = 0; i < ch.length(); i++) {
            if (ch.charAt(i) != s.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public int isPrefixOfWord(String sentence, String searchWord) {
        String[] words = sentence.split(" ");

        for (int i = 0; i < words.length; i++) {

            if (isPrefix(searchWord, words[i])) {
                return i + 1;
            }
        }

        return -1;
    }
}

