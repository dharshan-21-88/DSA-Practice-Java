package bitwise;

public class RangeXOR {
    public static void main(String[] args) {
        //rangeXOR for a to b = XOR(b) ^ XOR(a-1)
        int a = 3;
        int b = 9;
        int ans = xor(b) ^ xor(a - 1);
        System.out.println(ans);
    }

    //This gives XOR till n
    static int xor(int n) {  //This is optimal for XOR from 0 to n refer XORofZerotoA
        if (n % 4 == 0) {
            return n;
        }
        else if (n % 4 == 1) {
            return 1;
        }
        else if (n % 4 == 2) {
            return n + 1;
        }
        return 0; //if (n % 4 == 3)
    }
}
