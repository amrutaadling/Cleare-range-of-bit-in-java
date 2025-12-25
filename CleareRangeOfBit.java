public class CleareRangeOfBit {
    public static int CleareRange (int n, int i, int j) {
        int a = (~0<<(j+1));
        int b = ~(~0<<i);
        int bitMask = a | b;
        return bitMask & n;
    }
    public static void main(String[] args) {
        int n = 10;
        int i = 2;
        int j = 4;
        System.out.println(CleareRange(n, i, j));
    }
}
