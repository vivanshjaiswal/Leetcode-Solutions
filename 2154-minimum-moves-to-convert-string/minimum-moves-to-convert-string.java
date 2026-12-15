//Brute FOrce SOlution


class Solution {
    public int minimumMoves(String s) {

        char[] arr = s.toCharArray();

        int count = 0;

        while (true) {

            int i = 0;

            while (i < arr.length && arr[i] == 'O') {
                i++;
            }

            if (i == arr.length) {
                break;
            }

            for (int j = i; j < i + 3 && j < arr.length; j++) {
                arr[j] = 'O';
            }

            count++;
        }

        return count;
    }
}
