class Solution {
    public static int square(int n) {
        // code here
        Square sqr = (x -> x*x);
        return sqr.calculateSqr(n);
    }
}
@FunctionalInterface
interface Square{
    int calculateSqr(int x);
}