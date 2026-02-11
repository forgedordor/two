package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class feyn implements Iterable, fdcn {
    private final String[] a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public feyn(String[] strArr) {
        this.a = strArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return this.a.length >> 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String b(String str) {
        String[] strArr = this.a;
        int length = strArr.length - 2;
        int iA = fczg.a(length, 0, -2);
        if (iA <= length) {
            while (!fdgn.j(str, strArr[length], true)) {
                if (length != iA) {
                    length -= 2;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String c(int i) {
        return this.a[i + i];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String d(int i) {
        return this.a[i + i + 1];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final feyl e() {
        feyl feylVar = new feyl();
        fcva.z(feylVar.a, this.a);
        return feylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof feyn) && Arrays.equals(this.a, ((feyn) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Iterable
    public final Iterator<fcti<String, String>> iterator() {
        int iA = a();
        fcti[] fctiVarArr = new fcti[iA];
        for (int i = 0; i < iA; i++) {
            fctiVarArr[i] = new fcti(c(i), d(i));
        }
        return fdbd.a(fctiVarArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int iA = a();
        for (int i = 0; i < iA; i++) {
            String strC = c(i);
            String strD = d(i);
            sb.append(strC);
            sb.append(": ");
            if (true == fezr.x(strC)) {
                strD = "██";
            }
            sb.append(strD);
            sb.append("\n");
        }
        return sb.toString();
    }
}
