package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import androidx.media3.exoplayer.image.ImageOutput;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nbo extends mpc {
    private nbn A;
    private int B;
    private boolean C;
    private final nbh j;
    private final mix k;
    private final ArrayDeque l;
    private boolean m;
    private boolean n;
    private nbm o;
    private long p;
    private long q;
    private int r;
    private int s;
    private mau t;
    private nbi u;
    private mix v;
    private ImageOutput w;
    private Bitmap x;
    private boolean y;
    private nbn z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nbo(nbh nbhVar) {
        super(4);
        this.j = nbhVar;
        this.w = W(null);
        this.k = new mix(0);
        this.o = nbm.a;
        this.l = new ArrayDeque();
        this.q = -9223372036854775807L;
        this.p = -9223372036854775807L;
        this.r = 0;
        this.s = 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ImageOutput W(ImageOutput imageOutput) {
        return imageOutput == null ? ImageOutput.a : imageOutput;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void X() {
        this.v = null;
        this.r = 0;
        this.q = -9223372036854775807L;
        nbi nbiVar = this.u;
        if (nbiVar != null) {
            nbiVar.e();
            this.u = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void Y() {
        this.s = Math.min(this.s, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void Z() throws mpn {
        if (this.C) {
            mau mauVar = this.t;
            mee.f(mauVar);
            int iA = this.j.a(mauVar);
            if (iA != mti.a(4) && iA != mti.a(3)) {
                throw h(new nbj(), this.t, 4005);
            }
            nbi nbiVar = this.u;
            if (nbiVar != null) {
                nbiVar.e();
            }
            this.u = new nbg();
            this.C = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // defpackage.mpc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void B(mau[] mauVarArr, long j, long j2, nen nenVar) {
        if (this.o.c != -9223372036854775807L) {
            ArrayDeque arrayDeque = this.l;
            if (arrayDeque.isEmpty()) {
                long j3 = this.q;
                if (j3 != -9223372036854775807L) {
                    long j4 = this.p;
                    if (j4 != -9223372036854775807L) {
                    }
                }
            }
            arrayDeque.add(new nbm(this.q, j2));
            return;
        }
        this.o = new nbm(-9223372036854775807L, j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mth, defpackage.mtk
    public final String R() {
        return "ImageRenderer";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01ab A[Catch: nbj -> 0x0239, TryCatch #0 {nbj -> 0x0239, blocks: (B:17:0x0040, B:18:0x0045, B:20:0x004c, B:65:0x011f, B:67:0x0123, B:133:0x0235, B:70:0x0129, B:72:0x0131, B:74:0x0135, B:76:0x0139, B:78:0x013d, B:80:0x0147, B:82:0x014b, B:83:0x0163, B:87:0x016e, B:89:0x0179, B:98:0x0191, B:99:0x01a0, B:101:0x01ab, B:121:0x01f5, B:123:0x0200, B:124:0x0205, B:126:0x0216, B:128:0x0221, B:127:0x0219, B:102:0x01ae, B:104:0x01c0, B:106:0x01c9, B:110:0x01d2, B:112:0x01d6, B:117:0x01e1, B:120:0x01ef, B:93:0x0182, B:131:0x0226, B:23:0x0052, B:25:0x0056, B:28:0x005c, B:30:0x0069, B:32:0x006f, B:34:0x0073, B:35:0x0080, B:37:0x008b, B:38:0x008f, B:39:0x009d, B:41:0x00a1, B:43:0x00a5, B:45:0x00a9, B:47:0x00b8, B:48:0x00bf, B:53:0x00d7, B:54:0x00dc, B:58:0x00e3, B:59:0x00f6, B:61:0x00fe, B:63:0x010a, B:64:0x0113), top: B:138:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01ae A[Catch: nbj -> 0x0239, TryCatch #0 {nbj -> 0x0239, blocks: (B:17:0x0040, B:18:0x0045, B:20:0x004c, B:65:0x011f, B:67:0x0123, B:133:0x0235, B:70:0x0129, B:72:0x0131, B:74:0x0135, B:76:0x0139, B:78:0x013d, B:80:0x0147, B:82:0x014b, B:83:0x0163, B:87:0x016e, B:89:0x0179, B:98:0x0191, B:99:0x01a0, B:101:0x01ab, B:121:0x01f5, B:123:0x0200, B:124:0x0205, B:126:0x0216, B:128:0x0221, B:127:0x0219, B:102:0x01ae, B:104:0x01c0, B:106:0x01c9, B:110:0x01d2, B:112:0x01d6, B:117:0x01e1, B:120:0x01ef, B:93:0x0182, B:131:0x0226, B:23:0x0052, B:25:0x0056, B:28:0x005c, B:30:0x0069, B:32:0x006f, B:34:0x0073, B:35:0x0080, B:37:0x008b, B:38:0x008f, B:39:0x009d, B:41:0x00a1, B:43:0x00a5, B:45:0x00a9, B:47:0x00b8, B:48:0x00bf, B:53:0x00d7, B:54:0x00dc, B:58:0x00e3, B:59:0x00f6, B:61:0x00fe, B:63:0x010a, B:64:0x0113), top: B:138:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0205 A[Catch: nbj -> 0x0239, TryCatch #0 {nbj -> 0x0239, blocks: (B:17:0x0040, B:18:0x0045, B:20:0x004c, B:65:0x011f, B:67:0x0123, B:133:0x0235, B:70:0x0129, B:72:0x0131, B:74:0x0135, B:76:0x0139, B:78:0x013d, B:80:0x0147, B:82:0x014b, B:83:0x0163, B:87:0x016e, B:89:0x0179, B:98:0x0191, B:99:0x01a0, B:101:0x01ab, B:121:0x01f5, B:123:0x0200, B:124:0x0205, B:126:0x0216, B:128:0x0221, B:127:0x0219, B:102:0x01ae, B:104:0x01c0, B:106:0x01c9, B:110:0x01d2, B:112:0x01d6, B:117:0x01e1, B:120:0x01ef, B:93:0x0182, B:131:0x0226, B:23:0x0052, B:25:0x0056, B:28:0x005c, B:30:0x0069, B:32:0x006f, B:34:0x0073, B:35:0x0080, B:37:0x008b, B:38:0x008f, B:39:0x009d, B:41:0x00a1, B:43:0x00a5, B:45:0x00a9, B:47:0x00b8, B:48:0x00bf, B:53:0x00d7, B:54:0x00dc, B:58:0x00e3, B:59:0x00f6, B:61:0x00fe, B:63:0x010a, B:64:0x0113), top: B:138:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x011f A[EDGE_INSN: B:147:0x011f->B:161:? BREAK  A[LOOP:0: B:18:0x0045->B:64:0x0113], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0200 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0147 A[Catch: nbj -> 0x0239, PHI: r11
      0x0147: PHI (r11v4 mix) = (r11v3 mix), (r11v14 mix) binds: [B:77:0x013b, B:79:0x0145] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {nbj -> 0x0239, blocks: (B:17:0x0040, B:18:0x0045, B:20:0x004c, B:65:0x011f, B:67:0x0123, B:133:0x0235, B:70:0x0129, B:72:0x0131, B:74:0x0135, B:76:0x0139, B:78:0x013d, B:80:0x0147, B:82:0x014b, B:83:0x0163, B:87:0x016e, B:89:0x0179, B:98:0x0191, B:99:0x01a0, B:101:0x01ab, B:121:0x01f5, B:123:0x0200, B:124:0x0205, B:126:0x0216, B:128:0x0221, B:127:0x0219, B:102:0x01ae, B:104:0x01c0, B:106:0x01c9, B:110:0x01d2, B:112:0x01d6, B:117:0x01e1, B:120:0x01ef, B:93:0x0182, B:131:0x0226, B:23:0x0052, B:25:0x0056, B:28:0x005c, B:30:0x0069, B:32:0x006f, B:34:0x0073, B:35:0x0080, B:37:0x008b, B:38:0x008f, B:39:0x009d, B:41:0x00a1, B:43:0x00a5, B:45:0x00a9, B:47:0x00b8, B:48:0x00bf, B:53:0x00d7, B:54:0x00dc, B:58:0x00e3, B:59:0x00f6, B:61:0x00fe, B:63:0x010a, B:64:0x0113), top: B:138:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0191 A[Catch: nbj -> 0x0239, TryCatch #0 {nbj -> 0x0239, blocks: (B:17:0x0040, B:18:0x0045, B:20:0x004c, B:65:0x011f, B:67:0x0123, B:133:0x0235, B:70:0x0129, B:72:0x0131, B:74:0x0135, B:76:0x0139, B:78:0x013d, B:80:0x0147, B:82:0x014b, B:83:0x0163, B:87:0x016e, B:89:0x0179, B:98:0x0191, B:99:0x01a0, B:101:0x01ab, B:121:0x01f5, B:123:0x0200, B:124:0x0205, B:126:0x0216, B:128:0x0221, B:127:0x0219, B:102:0x01ae, B:104:0x01c0, B:106:0x01c9, B:110:0x01d2, B:112:0x01d6, B:117:0x01e1, B:120:0x01ef, B:93:0x0182, B:131:0x0226, B:23:0x0052, B:25:0x0056, B:28:0x005c, B:30:0x0069, B:32:0x006f, B:34:0x0073, B:35:0x0080, B:37:0x008b, B:38:0x008f, B:39:0x009d, B:41:0x00a1, B:43:0x00a5, B:45:0x00a9, B:47:0x00b8, B:48:0x00bf, B:53:0x00d7, B:54:0x00dc, B:58:0x00e3, B:59:0x00f6, B:61:0x00fe, B:63:0x010a, B:64:0x0113), top: B:138:0x0040 }] */
    @Override // defpackage.mth
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(long j, long j2) throws mpn {
        ArrayDeque arrayDeque;
        boolean z;
        mix mixVar;
        mix mixVar2;
        if (this.n) {
            return;
        }
        int i = -4;
        int i2 = -5;
        if (this.t == null) {
            msa msaVarJ = j();
            mix mixVar3 = this.k;
            mixVar3.eP();
            int iC = c(msaVarJ, mixVar3, 2);
            if (iC != -5) {
                if (iC == -4) {
                    mee.c(this.k.eS());
                    this.m = true;
                    this.n = true;
                    return;
                }
                return;
            }
            mau mauVar = msaVarJ.b;
            mee.g(mauVar);
            this.t = mauVar;
            this.C = true;
        }
        if (this.u == null) {
            Z();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (true) {
                Bitmap bitmap = this.x;
                if ((bitmap != null && this.z == null) || (this.s == 0 && this.c != 2)) {
                    break;
                }
                if (bitmap != null) {
                    if (!this.y) {
                        break;
                    } else {
                        break;
                    }
                }
                mee.g(this.u);
                nbl nblVarP = this.u.p();
                if (nblVarP == null) {
                    break;
                }
                if (!nblVarP.eS()) {
                    mee.h(nblVarP.f, "Non-EOS buffer came back from the decoder without bitmap.");
                    this.x = nblVarP.f;
                    nblVarP.h();
                    if (!this.y || this.x == null || this.z == null) {
                        break;
                    }
                    mee.g(this.t);
                    int i3 = this.t.N;
                    nbn nbnVar = this.z;
                    if (nbnVar.b == null) {
                        Bitmap bitmap2 = this.x;
                        mee.g(bitmap2);
                        nbnVar.b = bitmap2;
                    }
                    Bitmap bitmap3 = this.z.b;
                    mee.g(bitmap3);
                    long j3 = this.z.a;
                    long j4 = j3 - j;
                    int i4 = this.c;
                    int i5 = this.s;
                    if (i5 != 0) {
                        if (i5 != 1) {
                            if (i5 != 3) {
                                throw new IllegalStateException();
                            }
                            if (j4 >= 30000) {
                                break;
                            }
                        }
                        this.w.onImageAvailable(j3 - this.o.c, bitmap3);
                        nbn nbnVar2 = this.z;
                        mee.g(nbnVar2);
                        long j5 = nbnVar2.a;
                        this.p = j5;
                        while (true) {
                            arrayDeque = this.l;
                            if (!arrayDeque.isEmpty() || j5 < ((nbm) arrayDeque.peek()).b) {
                                break;
                            } else {
                                this.o = (nbm) arrayDeque.removeFirst();
                            }
                        }
                        this.s = 3;
                        this.x = null;
                        this.z = this.A;
                        this.A = null;
                    } else {
                        if (i4 != 2) {
                            if (j4 >= 30000) {
                            }
                        }
                        this.w.onImageAvailable(j3 - this.o.c, bitmap3);
                        nbn nbnVar22 = this.z;
                        mee.g(nbnVar22);
                        long j52 = nbnVar22.a;
                        this.p = j52;
                        while (true) {
                            arrayDeque = this.l;
                            if (arrayDeque.isEmpty()) {
                            }
                            this.o = (nbm) arrayDeque.removeFirst();
                        }
                        this.s = 3;
                        this.x = null;
                        this.z = this.A;
                        this.A = null;
                    }
                } else if (this.r == 3) {
                    X();
                    mee.g(this.t);
                    Z();
                } else {
                    nblVarP.h();
                    if (this.l.isEmpty()) {
                        this.n = true;
                    }
                }
            }
            while (true) {
                if (this.y && this.z != null) {
                    break;
                }
                msa msaVarJ2 = j();
                miu miuVar = this.u;
                if (miuVar == null || this.r == 3 || this.m) {
                    break;
                }
                mix mixVarA = this.v;
                if (mixVarA == null) {
                    mixVarA = ((mja) miuVar).a();
                    this.v = mixVarA;
                    if (mixVarA == null) {
                        break;
                    }
                    if (this.r == 2) {
                        mee.g(mixVarA);
                        this.v.a = 4;
                        nbi nbiVar = this.u;
                        mee.g(nbiVar);
                        nbiVar.m(this.v);
                        this.v = null;
                        this.r = 3;
                        break;
                    }
                    boolean z2 = false;
                    int iC2 = c(msaVarJ2, mixVarA, 0);
                    if (iC2 == i2) {
                        mau mauVar2 = msaVarJ2.b;
                        mee.g(mauVar2);
                        this.t = mauVar2;
                        this.C = true;
                        this.r = 2;
                    } else {
                        if (iC2 != i) {
                            break;
                        }
                        this.v.i();
                        ByteBuffer byteBuffer = this.v.d;
                        if (byteBuffer != null) {
                            if (byteBuffer.remaining() <= 0) {
                            }
                            z = true;
                            if (z) {
                                nbi nbiVar2 = this.u;
                                mee.g(nbiVar2);
                                mix mixVar4 = this.v;
                                mee.g(mixVar4);
                                nbiVar2.m(mixVar4);
                                this.B = 0;
                            }
                            mixVar = this.v;
                            mee.g(mixVar);
                            if (mixVar.eS()) {
                                this.y = true;
                            } else {
                                int i6 = this.B;
                                nbn nbnVar3 = new nbn(mixVar.f);
                                this.A = nbnVar3;
                                this.B = i6 + 1;
                                if (!this.y) {
                                    long j6 = nbnVar3.a;
                                    boolean z3 = (-30000) + j6 <= j && j <= j6 + 30000;
                                    nbn nbnVar4 = this.z;
                                    if (nbnVar4 != null && nbnVar4.a <= j && j < j6) {
                                        z2 = true;
                                    }
                                    mee.g(nbnVar3);
                                    mee.g(this.t);
                                    this.y = true;
                                    if (!z2 || z3) {
                                    }
                                }
                                this.z = this.A;
                                this.A = null;
                            }
                            mixVar2 = this.v;
                            mee.g(mixVar2);
                            if (!mixVar2.eS()) {
                                long j7 = this.q;
                                mix mixVar5 = this.v;
                                mee.g(mixVar5);
                                this.q = Math.max(j7, mixVar5.f);
                                if (z) {
                                    this.v = null;
                                } else {
                                    mix mixVar6 = this.v;
                                    mee.g(mixVar6);
                                    mixVar6.eP();
                                }
                                if (this.y) {
                                    break;
                                }
                            } else {
                                this.m = true;
                                this.v = null;
                                break;
                            }
                        }
                        mix mixVar7 = this.v;
                        mee.g(mixVar7);
                        if (mixVar7.eS()) {
                            z = true;
                            if (z) {
                            }
                            mixVar = this.v;
                            mee.g(mixVar);
                            if (mixVar.eS()) {
                            }
                            mixVar2 = this.v;
                            mee.g(mixVar2);
                            if (!mixVar2.eS()) {
                            }
                        } else {
                            z = false;
                            if (z) {
                            }
                            mixVar = this.v;
                            mee.g(mixVar);
                            if (mixVar.eS()) {
                            }
                            mixVar2 = this.v;
                            mee.g(mixVar2);
                            if (!mixVar2.eS()) {
                            }
                        }
                    }
                    i = -4;
                    i2 = -5;
                }
            }
            Trace.endSection();
        } catch (nbj e) {
            throw h(e, null, 4003);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mth
    public final boolean T() {
        return this.n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mth
    public final boolean U() {
        int i = this.s;
        if (i != 3) {
            return i == 0 && this.y;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mtk
    public final int V(mau mauVar) {
        return this.j.a(mauVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc, defpackage.mtd
    public final void r(int i, Object obj) {
        if (i != 15) {
            return;
        }
        this.w = W(obj instanceof ImageOutput ? (ImageOutput) obj : null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected final void u() {
        this.t = null;
        this.o = nbm.a;
        this.l.clear();
        X();
        this.w.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected final void v(boolean z, boolean z2) {
        this.s = z2 ? 1 : 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected final void w(long j, boolean z) {
        Y();
        this.n = false;
        this.m = false;
        this.x = null;
        this.z = null;
        this.A = null;
        this.y = false;
        this.v = null;
        nbi nbiVar = this.u;
        if (nbiVar != null) {
            nbiVar.c();
        }
        this.l.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected final void x() {
        X();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mpc
    protected final void y() {
        X();
        Y();
    }
}
