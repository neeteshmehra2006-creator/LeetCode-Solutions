class Solution {
    public boolean isPalindrome(String s) {
    s = s.toLowerCase();
    s = s.replaceAll("[^a-z0-9]", "");
    char ch[] = s.toCharArray();
    int low = 0;
    int high = ch.length-1;
    while(low<high){
        char temp = ch[low];
        ch[low] = ch[high];
        ch[high] = temp;
        high--;
        low++;
    }
     String reverse = new String(ch);

    return s.equals(reverse);
    }
}