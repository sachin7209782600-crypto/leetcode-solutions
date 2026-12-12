
class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        StringBuilder wow = new StringBuilder(brokenLetters);
        int a = 0, c = 0, b = 0;

        for(int i = 0; i < text.length(); i++) {

            if(wow.indexOf(String.valueOf(text.charAt(i))) != -1) {
                c = 1;
            }

            if(text.charAt(i) == ' ') {
                b = 1;
            }

            if(b == 1 && c == 1) {
                b = 0;
                c = 0;
            }

            if(b == 1 && c == 0) {
                a++;
                b = 0;
                c = 0;
            }
        }

        if(c == 0) {
            a++;
        }

        return a;
    }
}
