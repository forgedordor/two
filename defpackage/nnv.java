package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nnv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a A[LOOP:0: B:3:0x0001->B:14:0x003a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c A[EDGE_INSN: B:17:0x003c->B:15:0x003c BREAK  A[LOOP:0: B:3:0x0001->B:14:0x003a], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(nns nnsVar, byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        int iMin;
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i + i3;
            int i5 = i2 - i3;
            nni nniVar = (nni) nnsVar;
            nniVar.h(i5);
            int i6 = nniVar.e;
            int i7 = nniVar.d;
            int i8 = i6 - i7;
            if (i8 == 0) {
                iMin = nniVar.b(nniVar.c, i7, i5, 0, true);
                if (iMin == -1) {
                    iMin = -1;
                    if (iMin != -1) {
                        break;
                    }
                    i3 += iMin;
                } else {
                    nniVar.e += iMin;
                }
            } else {
                iMin = Math.min(i5, i8);
            }
            System.arraycopy(nniVar.c, nniVar.d, bArr, i4, iMin);
            nniVar.d += iMin;
            if (iMin != -1) {
            }
        }
        return i3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(boolean z, String str) throws mby {
        if (!z) {
            throw new mby(str, null, true, 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(nns nnsVar, byte[] bArr, int i, int i2) {
        try {
            nnsVar.j(bArr, i, i2);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean d(nns nnsVar, int i) {
        try {
            nnsVar.l(i);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean e(nns nnsVar, byte[] bArr, int i, boolean z) throws EOFException {
        try {
            return nnsVar.n(bArr, 0, i, z);
        } catch (EOFException e) {
            if (z) {
                return false;
            }
            throw e;
        }
    }
}
