package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nvf implements nnr {
    private final nvn c;
    private nox f;
    private int g;
    private byte[] e = mgb.b;
    private final mfr d = new mfr();
    public final List a = new ArrayList();
    private int h = 0;
    private long[] i = mgb.c;
    public long b = -9223372036854775807L;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nvf(nvn nvnVar) {
        this.c = nvnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x007a A[EXC_TOP_SPLITTER, PHI: r15
      0x007a: PHI (r15v3 long) = (r15v4 long), (r15v5 long) binds: [B:31:0x0077, B:28:0x006f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // defpackage.nnr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(nns nnsVar, non nonVar) throws mby {
        long j;
        int i = this.h;
        mee.c((i == 0 || i == 5) ? false : true);
        int i2 = this.h;
        if (i2 != 1) {
            if (i2 != 2) {
                j = -9223372036854775807L;
            }
            if (this.h == 3) {
                long j2 = ((nni) nnsVar).a;
                if (nnsVar.c(j2 != -1 ? eonc.a(j2) : 1024) == -1) {
                    long j3 = this.b;
                    int iAl = j3 == j ? 0 : mgb.al(this.i, j3, true);
                    while (true) {
                        List list = this.a;
                        if (iAl >= list.size()) {
                            break;
                        }
                        h((nve) list.get(iAl));
                        iAl++;
                    }
                    this.h = 4;
                }
            }
            return this.h == 4 ? -1 : 0;
        }
        long j4 = ((nni) nnsVar).a;
        int iA = j4 != -1 ? eonc.a(j4) : 1024;
        if (iA > this.e.length) {
            this.e = new byte[iA];
        }
        this.g = 0;
        this.h = 2;
        byte[] bArr = this.e;
        int length = bArr.length;
        if (length == this.g) {
            this.e = Arrays.copyOf(bArr, length + 1024);
        }
        byte[] bArr2 = this.e;
        int i3 = this.g;
        int iA2 = nnsVar.a(bArr2, i3, bArr2.length - i3);
        if (iA2 != -1) {
            this.g += iA2;
        }
        long j5 = ((nni) nnsVar).a;
        if (j5 != -1) {
            j = -9223372036854775807L;
            if (this.g == j5) {
                try {
                    long j6 = this.b;
                    this.c.b(this.e, 0, this.g, j6 != j ? new nvm(j6, true) : nvm.a, new meo() { // from class: nvd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.meo
                        public final void a(Object obj) {
                            nut nutVar = (nut) obj;
                            nve nveVar = new nve(nutVar.b, nus.a(nutVar.a, nutVar.c));
                            nvf nvfVar = this.a;
                            nvfVar.a.add(nveVar);
                            long j7 = nvfVar.b;
                            if (j7 == -9223372036854775807L || nutVar.d >= j7) {
                                nvfVar.h(nveVar);
                            }
                        }
                    });
                    List list2 = this.a;
                    Collections.sort(list2);
                    this.i = new long[list2.size()];
                    for (int i4 = 0; i4 < list2.size(); i4++) {
                        this.i[i4] = ((nve) list2.get(i4)).a;
                    }
                    this.e = mgb.b;
                    this.h = 4;
                } catch (RuntimeException e) {
                    throw new mby("SubtitleParser failed.", e, true, 1);
                }
            }
            if (this.h == 3) {
            }
            if (this.h == 4) {
            }
        } else {
            j = -9223372036854775807L;
        }
        if (iA2 == -1) {
        }
        if (this.h == 3) {
        }
        if (this.h == 4) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void c(nnu nnuVar) {
        mee.c(this.h == 0);
        this.f = nnuVar.p(0, 3);
        this.h = 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void d() {
        if (this.h == 5) {
            return;
        }
        this.c.c();
        this.h = 5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final void e(long j, long j2) {
        int i = this.h;
        boolean z = false;
        if (i != 0 && i != 5) {
            z = true;
        }
        mee.c(z);
        this.b = j2;
        int i2 = this.h;
        if (i2 == 2) {
            this.h = 1;
        } else if (i2 == 4) {
            this.h = 3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final boolean f(nns nnsVar) {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(nve nveVar) {
        mee.g(this.f);
        byte[] bArr = nveVar.b;
        int length = bArr.length;
        mfr mfrVar = this.d;
        mfrVar.H(bArr);
        this.f.m(mfrVar, length);
        this.f.o(nveVar.a, 1, length, 0, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nnr
    public final /* synthetic */ List x() {
        int i = ekgb.d;
        return ekoe.a;
    }

    @Override // defpackage.nnr
    public final /* synthetic */ void g() {
    }
}
