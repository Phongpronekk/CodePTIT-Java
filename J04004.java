package codeptit;
import java.math.BigInteger;
import java.util.Scanner;

class PS {
    private BigInteger tu, mau;

    public PS(BigInteger tu, BigInteger mau) {
        this.tu = tu;
        this.mau = mau;
    }

    public void rutGon() {
        BigInteger gcd = tu.gcd(mau);
        tu = tu.divide(gcd);
        mau = mau.divide(gcd);
    }

    public PS cong(PS other) {
        BigInteger tuMoi = this.tu.multiply(other.mau).add(this.mau.multiply(other.tu));
        BigInteger mauMoi = this.mau.multiply(other.mau);
        PS tong = new PS(tuMoi, mauMoi);
        tong.rutGon();
        return tong;
    }

    @Override
    public String toString() {
        return tu + "/" + mau;
    }
}

public class J04004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BigInteger x1 = sc.nextBigInteger();
        BigInteger y1 = sc.nextBigInteger();
        BigInteger x2 = sc.nextBigInteger();
        BigInteger y2 = sc.nextBigInteger();

        PS p1 = new PS(x1, y1);
        PS p2 = new PS(x2, y2);

        PS tong = p1.cong(p2);
        System.out.println(tong);
    }
}