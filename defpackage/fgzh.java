package defpackage;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fgzh implements Cloneable, Comparable, Serializable {
    private static final DecimalFormat a;
    public static final /* synthetic */ int j = 0;
    private static final long serialVersionUID = 2694906050116005466L;
    public fgyu f;
    protected int g;
    protected int h;
    protected long i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        a = decimalFormat;
        decimalFormat.setMinimumIntegerDigits(3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected fgzh() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static String h(byte[] bArr, boolean z) {
        StringBuffer stringBuffer = new StringBuffer();
        if (z) {
            stringBuffer.append('\"');
        }
        for (byte b : bArr) {
            int i = b & 255;
            if (i < 32 || i >= 127) {
                stringBuffer.append('\\');
                stringBuffer.append(a.format(i));
            } else if (i == 34 || i == 92) {
                stringBuffer.append('\\');
                stringBuffer.append((char) i);
            } else {
                stringBuffer.append((char) i);
            }
        }
        if (z) {
            stringBuffer.append('\"');
        }
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static String i(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer("\\# ");
        stringBuffer.append(bArr.length);
        stringBuffer.append(" ");
        stringBuffer.append(fhau.a(bArr));
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fgzh k(fgyu fgyuVar, int i, int i2, long j2, boolean z) {
        fgzh fgxiVar;
        if (z) {
            fhaf fhafVar = fhag.a;
            fhag.b(i);
            fgzh fgzhVar = (fgzh) fhafVar.f.get(fhaf.b(i));
            fgxiVar = fgzhVar != null ? fgzhVar.b() : new fhal();
        } else {
            fgxiVar = new fgxi();
        }
        fgxiVar.f = fgyuVar;
        fgxiVar.g = i;
        fgxiVar.h = i2;
        fgxiVar.i = j2;
        return fgxiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static fgzh l(fgyu fgyuVar, int i, int i2) {
        return m(fgyuVar, i, i2, 0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static fgzh m(fgyu fgyuVar, int i, int i2, long j2) {
        if (!fgyuVar.j()) {
            throw new fgzi(fgyuVar);
        }
        fhag.b(i);
        fgwy.b(i2);
        fhab.a(j2);
        return k(fgyuVar, i, i2, j2, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void p(fgyu fgyuVar) {
        if (!fgyuVar.j()) {
            throw new fgzi(fgyuVar);
        }
    }

    public abstract String a();

    public abstract fgzh b();

    public abstract void c(fgxc fgxcVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
    
        return r2 - r5.length;
     */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compareTo(Object obj) {
        fgzh fgzhVar = (fgzh) obj;
        int i = 0;
        if (this == fgzhVar) {
            return 0;
        }
        int iCompareTo = this.f.compareTo(fgzhVar.f);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int i2 = this.h - fgzhVar.h;
        if (i2 != 0) {
            return i2;
        }
        int i3 = this.g - fgzhVar.g;
        if (i3 != 0) {
            return i3;
        }
        byte[] bArrO = o();
        byte[] bArrO2 = fgzhVar.o();
        while (true) {
            int length = bArrO.length;
            if (i >= length || i >= bArrO2.length) {
                break;
            }
            int i4 = (bArrO[i] & 255) - (bArrO2[i] & 255);
            if (i4 != 0) {
                return i4;
            }
            i++;
        }
    }

    public abstract void d(fgxe fgxeVar, fgww fgwwVar, boolean z);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof fgzh)) {
            return false;
        }
        fgzh fgzhVar = (fgzh) obj;
        if (this.g == fgzhVar.g && this.h == fgzhVar.h && this.f.equals(fgzhVar.f)) {
            return Arrays.equals(o(), fgzhVar.o());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int g() {
        int i = this.g;
        return i == 46 ? ((fgzd) this).a : i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgyu hU() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        fgxe fgxeVar = new fgxe();
        this.f.i(fgxeVar);
        fgxeVar.d(this.g);
        fgxeVar.d(this.h);
        fgxeVar.f(0L);
        int i = fgxeVar.a;
        fgxeVar.d(0);
        d(fgxeVar, null, true);
        fgxeVar.e((fgxeVar.a - i) - 2, i);
        int i2 = 0;
        for (byte b : fgxeVar.h()) {
            i2 += (i2 << 3) + (b & 255);
        }
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final fgzh j() {
        try {
            return (fgzh) clone();
        } catch (CloneNotSupportedException unused) {
            throw new IllegalStateException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void n(fgxe fgxeVar, int i, fgww fgwwVar) {
        this.f.g(fgxeVar, fgwwVar);
        fgxeVar.d(this.g);
        fgxeVar.d(this.h);
        if (i == 0) {
            return;
        }
        fgxeVar.f(this.i);
        int i2 = fgxeVar.a;
        fgxeVar.d(0);
        d(fgxeVar, fgwwVar, false);
        fgxeVar.e((fgxeVar.a - i2) - 2, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final byte[] o() {
        fgxe fgxeVar = new fgxe();
        d(fgxeVar, null, true);
        return fgxeVar.h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f);
        if (stringBuffer.length() < 8) {
            stringBuffer.append("\t");
        }
        if (stringBuffer.length() < 16) {
            stringBuffer.append("\t");
        }
        stringBuffer.append("\t");
        if (fgyz.a("BINDTTL")) {
            long j2 = this.i;
            fhab.a(j2);
            StringBuffer stringBuffer2 = new StringBuffer();
            long j3 = j2 % 60;
            long j4 = j2 / 60;
            long j5 = j4 / 60;
            long j6 = j5 / 24;
            long j7 = j6 / 7;
            if (j7 > 0) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(j7);
                stringBuffer3.append("W");
                stringBuffer2.append(stringBuffer3.toString());
            }
            long j8 = j6 % 7;
            if (j8 > 0) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(j8);
                stringBuffer4.append("D");
                stringBuffer2.append(stringBuffer4.toString());
            }
            long j9 = j5 % 24;
            if (j9 > 0) {
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append(j9);
                stringBuffer5.append("H");
                stringBuffer2.append(stringBuffer5.toString());
            }
            long j10 = j4 % 60;
            if (j10 > 0) {
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append(j10);
                stringBuffer6.append("M");
                stringBuffer2.append(stringBuffer6.toString());
            }
            if (j3 > 0 || (j7 == 0 && j8 == 0 && j9 == 0 && j10 == 0)) {
                StringBuffer stringBuffer7 = new StringBuffer();
                stringBuffer7.append(j3);
                stringBuffer7.append("S");
                stringBuffer2.append(stringBuffer7.toString());
            }
            stringBuffer.append(stringBuffer2.toString());
        } else {
            stringBuffer.append(this.i);
        }
        stringBuffer.append("\t");
        if (this.h != 1 || !fgyz.a("noPrintIN")) {
            stringBuffer.append(fgwy.a(this.h));
            stringBuffer.append("\t");
        }
        stringBuffer.append(fhag.a(this.g));
        String strA = a();
        if (!strA.equals("")) {
            stringBuffer.append("\t");
            stringBuffer.append(strA);
        }
        return stringBuffer.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public fgzh(fgyu fgyuVar, int i) {
        if (!fgyuVar.j()) {
            throw new fgzi(fgyuVar);
        }
        fhag.b(6);
        fgwy.b(i);
        fhab.a(0L);
        this.f = fgyuVar;
        this.g = 6;
        this.h = i;
        this.i = 0L;
    }
}
