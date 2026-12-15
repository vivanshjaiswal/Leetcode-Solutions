
class Solution {
    public int minTimeToType(String word) {

        int current = 0;
        int totalTime = 0;

        for (int i = 0; i < word.length(); i++) {

            int target = word.charAt(i) - 'a';

            int clockwise = 0;
            int anticlockwise = 0;

            int temp = current;

            while (temp != target) {
                temp = (temp + 1) % 26;
                clockwise++;
            }

            temp = current;

            while (temp != target) {
                temp = (temp - 1 + 26) % 26;
                anticlockwise++;
            }

            totalTime += Math.min(clockwise, anticlockwise);

            totalTime++; // Type the character

            current = target;
        }

        return totalTime;
    }
}

