
class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {

        int total = 0;

        for (int i = 0; i < arr.length; i++) {
            total += arr[i];
        }

        if (total % 3 != 0) {
            return false;
        }

        int target = total / 3;

        for (int i = 0; i < arr.length - 2; i++) {

            int sum1 = 0;

            for (int a = 0; a <= i; a++) {
                sum1 += arr[a];
            }

            if (sum1 != target) {
                continue;
            }

            for (int j = i + 1; j < arr.length - 1; j++) {

                int sum2 = 0;

                for (int b = i + 1; b <= j; b++) {
                    sum2 += arr[b];
                }

                int sum3 = 0;

                for (int c = j + 1; c < arr.length; c++) {
                    sum3 += arr[c];
                }

                if (sum1 == target && sum2 == target && sum3 == target) {
                    return true;
                }
            }
        }

        return false;
    }
}
