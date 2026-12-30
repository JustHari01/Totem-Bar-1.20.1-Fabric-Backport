package io.github.yxmna.totembar;

public class HudTest {
    static int assertions;
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("Failure after " + assertions);
        assertions++;
    }
    public static void main(String[] args) {
        for (int inv=0; inv<=37; inv++) for (int held=0; held<=Math.min(2,inv); held++) {
            for (boolean stock : new boolean[]{true,false}) {
                int n = HudLayout.count(inv,held,stock);
                check(n == Math.min(10,stock ? inv-held : inv));
                int filled=0;
                for (int i=0; i<n; i++) {
                    int x = HudLayout.x(251,n,i);
                    check(x >= 170 && x+9 <= 251);
                    if (i==n-1) check(x+9==251);
                    if (HudLayout.full(i,n,held,stock)) filled++;
                }
                check(filled==(stock ? n : held));
            }
        }
        check(HudLayout.offset(0,10,false,0,false,true)==0);
        check(HudLayout.offset(3,10,true,20,true,true)==25);
        check(HudLayout.offset(-2,10,true,41,false,true)==38);
        check(HudLayout.offset(0,10,false,40,false,false)==10);
        System.out.println("HUD assertions passed: " + assertions);
    }
}
