package defpackage;

import android.view.KeyEvent;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dlu extends dkd implements jbd {
    public fdae j;
    public boolean k;
    private final cun l;
    private final cun m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlu(fdae fdaeVar, fdae fdaeVar2, ebk ebkVar, dnk dnkVar, boolean z, boolean z2, jrw jrwVar) {
        super(ebkVar, dnkVar, z, z2, null, jrwVar, fdaeVar);
        this.j = fdaeVar2;
        this.k = true;
        int i = ctv.a;
        this.l = new cun((byte[]) null);
        this.m = new cun((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void C() {
        long j;
        long j2;
        cun cunVar = this.l;
        Object[] objArr = cunVar.c;
        long[] jArr = cunVar.a;
        int length = jArr.length - 2;
        char c = 7;
        long j3 = -9187201950435737472L;
        if (length >= 0) {
            int i = 0;
            j = 128;
            while (true) {
                long j4 = jArr[i];
                j2 = 255;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((j4 & 255) < 128) {
                            ((fdlr) objArr[(i << 3) + i3]).t(null);
                        }
                        j4 >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    } else if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        } else {
            j = 128;
            j2 = 255;
        }
        cunVar.e();
        cun cunVar2 = this.m;
        Object[] objArr2 = cunVar2.c;
        long[] jArr2 = cunVar2.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i4 = 0;
            while (true) {
                long j5 = jArr2[i4];
                char c2 = c;
                long j6 = j3;
                if ((((~j5) << c2) & j5 & j6) != j6) {
                    int i5 = 8 - ((~(i4 - length2)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((j5 & j2) < j) {
                            throw null;
                        }
                        j5 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    }
                    if (i4 == length2) {
                        break;
                    }
                    i4++;
                    c = c2;
                    j3 = j6;
                }
            }
        }
        cunVar2.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dkd
    protected final void B(KeyEvent keyEvent) {
        cun cunVar = this.l;
        long jB = iqj.b(keyEvent);
        if (cunVar.a(jB) != null) {
            fdlr fdlrVar = (fdlr) cunVar.a(jB);
            boolean z = false;
            if (fdlrVar != null) {
                if (fdlrVar.v()) {
                    fdlrVar.t(null);
                } else {
                    z = true;
                }
            }
            cunVar.d(jB);
            if (z) {
                return;
            }
        }
        ((dkd) this).c.invoke();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dkd
    public final Object b(isn isnVar, fcxy fcxyVar) {
        Object objD = dzm.d(isnVar, null, (!((dkd) this).b || this.j == null) ? null : new fdap() { // from class: dlo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dlu dluVar = this.a;
                fdae fdaeVar = dluVar.j;
                if (fdaeVar != null) {
                    fdaeVar.invoke();
                }
                if (dluVar.k) {
                    ((iqa) jbe.a(dluVar, jmh.h)).a(0);
                }
                return fctx.a;
            }
        }, new dls(this, null), new fdap() { // from class: dlp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dlu dluVar = this.a;
                if (((dkd) dluVar).b) {
                    ((dkd) dluVar).c.invoke();
                }
                return fctx.a;
            }
        }, fcxyVar);
        return objD == fcyl.a ? objD : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void dT() {
        C();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dkd
    public final void g(jto jtoVar) {
        if (this.j != null) {
            jtk.i(jtoVar, null, new fdae() { // from class: dlq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    fdae fdaeVar = this.a.j;
                    if (fdaeVar != null) {
                        fdaeVar.invoke();
                    }
                    return true;
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dkd
    protected final void k() {
        C();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dkd
    protected final boolean v(KeyEvent keyEvent) {
        long jB = iqj.b(keyEvent);
        boolean z = false;
        if (this.j != null) {
            cun cunVar = this.l;
            if (cunVar.a(jB) == null) {
                cunVar.f(jB, fdil.d(E(), null, null, new dlt(this, null), 3));
                z = true;
            }
        }
        if (((dlr) this.m.a(jB)) == null) {
            return z;
        }
        throw null;
    }
}
