class Solution {

    public boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' ||
               ch == 'o' || ch == 'u' || ch == 'A' ||
               ch == 'E' || ch == 'I' || ch == 'O' ||
               ch == 'U';
    }

    public String reverseVowels(String s) {

        char[] arr = s.toCharArray();

        int n = arr.length;
        int i = 0;
        int j = n - 1;

        while (i < j) {

            if (!isVowel(arr[i])) {
                i++;
            }
            else if (!isVowel(arr[j])) {
                j--;
            }
            else {
                // Both characters are vowels, so swap
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++;
                j--;
            }
        }

        return new String(arr);
    }
}