
class CountVowels {
    public int maxVowels(String s, int k) {

        int count = 0;
        int max = 0;

        for(int i = 0; i < k; i++) {
            char ch = s.charAt(i);

            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
                count++;
            }
        }

        max = count;

        for(int i = k; i < s.length(); i++) {

            char left = s.charAt(i-k);
            char right = s.charAt(i);

            if(left=='a'||left=='e'||left=='i'||left=='o'||left=='u') {
                count--;
            }

            if(right=='a'||right=='e'||right=='i'||right=='o'||right=='u') {
                count++;
            }

            max = Math.max(max, count);
        }

        return max;
    }
}
