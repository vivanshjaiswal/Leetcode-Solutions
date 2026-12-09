class Solution {

    public boolean canPlaceFlowers(int[] flowerbed, int n) {

        if (n == 0) {
            return true;
        }

        for (int i = 0; i < flowerbed.length; i++) {

            if (flowerbed[i] == 0 && isValid(flowerbed, i)) {

                flowerbed[i] = 1;
                n--;

                if (n == 0) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean isValid(int[] flowerbed, int i) {

        if (flowerbed.length == 1) {
            return true;
        }

        if (i == 0) {
            return flowerbed[i + 1] == 0;
        }

        if (i == flowerbed.length - 1) {
            return flowerbed[i - 1] == 0;
        }

        return flowerbed[i - 1] == 0 &&
               flowerbed[i + 1] == 0;
    }
}