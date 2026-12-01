import java.math.BigInteger;

class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a, b), ac = lcm(a, c), bc = lcm(b, c), abc = lcm(ab, c);
        LongUnaryOperator count = x -> x / a + x / b + x / c - x / ab - x / bc - x / ac + x / abc;  // ugly numbers up to x

        long x = BigInteger.valueOf(n).multiply(BigInteger.valueOf(abc))  // n * abc does not fit in long
                .divide(BigInteger.valueOf(count.applyAsLong(abc))).longValue();  // every abc numbers hold count(abc) ugly ones, evenly enough
        x = Math.max(x / a * a, Math.max(x / b * b, x / c * c));  // the last ugly number up to x
        long have = count.applyAsLong(x);
        while (have < n) {  // too few: step to the next ugly number
            x = Math.min(x - x % a + a, Math.min(x - x % b + b, x - x % c + c));
            have++;
        }
        while (have > n) {  // too many: step back to the previous one
            x--;
            x = Math.max(x / a * a, Math.max(x / b * b, x / c * c));
            have--;
        }
        return (int) x;
    }

    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
}