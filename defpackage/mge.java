package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mge implements mbs {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mge(String str, byte[] bArr, int i, int i2) {
        char c;
        byte b;
        switch (str.hashCode()) {
            case -1949883051:
                if (!str.equals("com.android.capture.fps")) {
                    c = 65535;
                    break;
                } else {
                    c = 0;
                    break;
                }
            case -269399509:
                if (str.equals("auxiliary.tracks.interleaved")) {
                    c = 4;
                    break;
                }
                break;
            case 1011693540:
                if (str.equals("auxiliary.tracks.length")) {
                    c = 2;
                    break;
                }
                break;
            case 1098277265:
                if (str.equals("auxiliary.tracks.offset")) {
                    c = 1;
                    break;
                }
                break;
            case 2002123038:
                if (str.equals("auxiliary.tracks.map")) {
                    c = 3;
                    break;
                }
                break;
        }
        if (c != 0) {
            if (c == 1 || c == 2) {
                if (i2 != 78) {
                    z = false;
                    mee.a(z);
                } else if (bArr.length == 8) {
                    i2 = 78;
                    mee.a(z);
                } else {
                    i2 = 78;
                    z = false;
                    mee.a(z);
                }
            } else if (c == 3) {
                mee.a(i2 == 0);
            } else if (c == 4) {
                if (i2 != 75) {
                    z = false;
                    mee.a(z);
                } else if (bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    i2 = 75;
                    mee.a(z);
                } else {
                    i2 = 75;
                    z = false;
                    mee.a(z);
                }
            }
        } else if (i2 != 23) {
            z = false;
            mee.a(z);
        } else if (bArr.length == 4) {
            i2 = 23;
            mee.a(z);
        } else {
            i2 = 23;
            z = false;
            mee.a(z);
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mbs
    public final /* synthetic */ mau a() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mbs
    public final /* synthetic */ byte[] c() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List d() {
        mee.d(this.a.equals("auxiliary.tracks.map"), "Metadata is not an auxiliary tracks map");
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i++) {
            arrayList.add(Integer.valueOf(bArr[i + 2]));
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            mge mgeVar = (mge) obj;
            if (this.a.equals(mgeVar.a) && Arrays.equals(this.b, mgeVar.b) && this.c == mgeVar.c && this.d == mgeVar.d) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((this.a.hashCode() + 527) * 31) + Arrays.hashCode(this.b)) * 31) + this.c) * 31) + this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String string;
        int i = this.d;
        if (i != 0) {
            if (i == 1) {
                string = mgb.J(this.b);
            } else if (i == 23) {
                string = String.valueOf(Float.intBitsToFloat(eonc.b(this.b)));
            } else if (i == 67) {
                string = String.valueOf(eonc.b(this.b));
            } else if (i == 75) {
                string = String.valueOf(this.b[0] & 255);
            } else if (i != 78) {
                byte[] bArr = this.b;
                String str = mgb.a;
                int length = bArr.length;
                StringBuilder sb = new StringBuilder(length + length);
                for (int i2 = 0; i2 < bArr.length; i2++) {
                    sb.append(Character.forDigit((bArr[i2] >> 4) & 15, 16));
                    sb.append(Character.forDigit(bArr[i2] & 15, 16));
                }
                string = sb.toString();
            } else {
                string = String.valueOf(new mfr(this.b).s());
            }
        } else if (this.a.equals("auxiliary.tracks.map")) {
            List listD = d();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("track types = ");
            ejwc.d(',').i(sb2, listD);
            string = sb2.toString();
        }
        return "mdta: key=" + this.a + ", value=" + string;
    }

    @Override // defpackage.mbs
    public final /* synthetic */ void b(mbq mbqVar) {
    }
}
