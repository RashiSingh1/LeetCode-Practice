class Solution {
    public long[] sumOfThree(long num) {
        if (num % 3 != 0) {
            return new long[0];
        }
        long first = (num - 3) / 3, second = first + 1, third = first + 2;
        long[] result = new long[3];
        result[0] = first;
        result[1] = second;
        result[2] = third;
        return result;
    }
}
