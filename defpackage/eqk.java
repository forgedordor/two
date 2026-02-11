package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
final class eqk implements hyk, hyb {
    public final cva a;
    private final hyk b;
    private final hyb c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eqk(final hyk hykVar, Map map, hyb hybVar) {
        fdap fdapVar = new fdap() { // from class: eqg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                hyk hykVar2 = hykVar;
                return Boolean.valueOf(hykVar2 != null ? hykVar2.d(obj) : true);
            }
        };
        hpt hptVar = hyo.a;
        this.b = new hym(map, fdapVar);
        this.c = hybVar;
        int i = cvs.a;
        this.a = new cva((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hyk
    public final Object a(String str) {
        return this.b.a(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    @Override // defpackage.hyk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Map b() {
        int i;
        cva cvaVar = this.a;
        Object[] objArr = cvaVar.b;
        long[] jArr = cvaVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = i2 - length;
                    int i4 = 0;
                    while (true) {
                        i = 8 - ((~i3) >>> 31);
                        if (i4 >= i) {
                            break;
                        }
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i2 << 3) + i4];
                            hyi hyiVar = (hyi) this.c;
                            if (hyiVar.c.b(obj) == null) {
                                hyiVar.b.remove(obj);
                            }
                        }
                        j >>= 8;
                        i4++;
                    }
                    if (i != 8) {
                        break;
                    }
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return this.b.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hyb
    public final void c(final Object obj, final fdat fdatVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-858296452);
        if (i3 == 0) {
            i2 = (true != hmlVarC.F(obj) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(this) ? 128 : 256;
        }
        if (hmlVarC.J((i2 & 147) != 146, i2 & 1)) {
            this.c.c(obj, fdatVar, hmlVarC, i2 & 126);
            boolean zF = hmlVarC.F(this) | hmlVarC.F(obj);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (zF || objS == hmk.a) {
                objS = new fdap() { // from class: eqe
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        eqk eqkVar = this.a;
                        cva cvaVar = eqkVar.a;
                        Object obj3 = obj;
                        cvaVar.b(obj3);
                        return new eqj(eqkVar, obj3);
                    }
                };
                hmwVar.af(objS);
            }
            hob.c(obj, (fdap) objS, hmlVarC);
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: eqf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    eqk eqkVar = this.a;
                    Object obj4 = obj;
                    int i4 = i;
                    eqkVar.c(obj4, fdatVar, (hml) obj2, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hyk
    public final boolean d(Object obj) {
        return this.b.d(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hyk
    public final hyl e(String str, fdae fdaeVar) {
        return this.b.e(str, fdaeVar);
    }
}
