package defpackage;

import java.io.EOFException;
import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class npe implements nnr {
    private static final int[] a = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] b = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private static final byte[] c = mgb.af("#!AMR\n");
    private static final byte[] d = mgb.af("#!AMR-WB\n");
    private final byte[] e;
    private final nox f;
    private boolean g;
    private long h;
    private int i;
    private int j;
    private int k;
    private int l;
    private long m;
    private nnu n;
    private nox o;
    private nox p;
    private noq q;
    private long r;
    private boolean s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public npe(byte[] bArr) {
        this.e = new byte[1];
        this.k = -1;
        nno nnoVar = new nno();
        this.f = nnoVar;
        this.p = nnoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035 A[Catch: EOFException -> 0x0096, TryCatch #0 {EOFException -> 0x0096, blocks: (B:5:0x0008, B:7:0x0017, B:21:0x0035, B:23:0x003e, B:22:0x003a, B:40:0x007c, B:41:0x0089, B:42:0x008a, B:43:0x0095), top: B:45:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003a A[Catch: EOFException -> 0x0096, TryCatch #0 {EOFException -> 0x0096, blocks: (B:5:0x0008, B:7:0x0017, B:21:0x0035, B:23:0x003e, B:22:0x003a, B:40:0x007c, B:41:0x0089, B:42:0x008a, B:43:0x0095), top: B:45:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int h(nns nnsVar) throws mby {
        int i;
        int i2 = this.j;
        if (i2 == 0) {
            try {
                nnsVar.k();
                byte[] bArr = this.e;
                nnsVar.i(bArr, 0, 1);
                byte b2 = bArr[0];
                if ((b2 & 131) > 0) {
                    throw new mby(a.g(b2, "Invalid padding bits for frame header "), null, true, 1);
                }
                boolean z = this.g;
                int i3 = (b2 >> 3) & 15;
                if (!z) {
                    if (!z) {
                        if (i3 >= 12 && i3 <= 14) {
                        }
                        i2 = !z ? b[i3] : a[i3];
                        this.i = i2;
                        this.j = i2;
                        i = this.k;
                        if (i == -1) {
                            this.k = i2;
                            i = i2;
                        }
                        if (i == i2) {
                            this.l++;
                        }
                    }
                    throw new mby(a.B(i3, true != z ? "NB" : "WB", "Illegal AMR ", " frame type "), null, true, 1);
                }
                if (i3 >= 10 && i3 <= 13) {
                }
                if (!z) {
                }
                this.i = i2;
                this.j = i2;
                i = this.k;
                if (i == -1) {
                }
                if (i == i2) {
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iE = this.p.e(nnsVar, i2, true);
        if (iE == -1) {
            return -1;
        }
        int i4 = this.j - iE;
        this.j = i4;
        if (i4 > 0) {
            return 0;
        }
        this.p.o(this.h, 1, this.i, 0, null);
        this.h += 20000;
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean i(nns nnsVar, byte[] bArr) {
        nnsVar.k();
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        nnsVar.i(bArr2, 0, length);
        return Arrays.equals(bArr2, bArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean j(nns nnsVar) {
        byte[] bArr = c;
        if (i(nnsVar, bArr)) {
            this.g = false;
            nnsVar.l(bArr.length);
            return true;
        }
        byte[] bArr2 = d;
        if (!i(nnsVar, bArr2)) {
            return false;
        }
        this.g = true;
        nnsVar.l(bArr2.length);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final int a(nns nnsVar, non nonVar) throws mby {
        mee.g(this.o);
        String str = mgb.a;
        if (((nni) nnsVar).b == 0 && !j(nnsVar)) {
            throw new mby("Could not find AMR header.", null, true, 1);
        }
        if (!this.s) {
            this.s = true;
            boolean z = this.g;
            String str2 = true != z ? "audio/amr" : "audio/amr-wb";
            String str3 = true != z ? "audio/3gpp" : "audio/amr-wb";
            int i = true != z ? 8000 : 16000;
            int i2 = z ? b[8] : a[7];
            nox noxVar = this.o;
            mat matVar = new mat();
            matVar.a(str2);
            matVar.c(str3);
            matVar.n = i2;
            matVar.E = 1;
            matVar.F = i;
            noxVar.i(new mau(matVar));
        }
        int iH = h(nnsVar);
        if (this.q == null) {
            nop nopVar = new nop(-9223372036854775807L);
            this.q = nopVar;
            this.n.w(nopVar);
        }
        return iH == -1 ? -1 : 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void c(nnu nnuVar) {
        this.n = nnuVar;
        nox noxVarP = nnuVar.p(0, 1);
        this.o = noxVarP;
        this.p = noxVarP;
        nnuVar.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void e(long j, long j2) {
        this.h = 0L;
        this.i = 0;
        this.j = 0;
        this.r = j2;
        this.m = 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final boolean f(nns nnsVar) {
        return j(nnsVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final /* synthetic */ List x() {
        int i = ekgb.d;
        return ekoe.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public npe() {
        this(null);
    }

    @Override // defpackage.nnr
    public final void d() {
    }

    @Override // defpackage.nnr
    public final /* synthetic */ void g() {
    }
}
