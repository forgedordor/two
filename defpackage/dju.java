package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final /* synthetic */ class dju extends fdbo implements fdap {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dju(Object obj) {
        super(1, obj, dkd.class, "onFocusChange", "onFocusChange(Z)V", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    @Override // defpackage.fdap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        dkd dkdVar = (dkd) this.g;
        if (zBooleanValue) {
            dkdVar.j();
        } else {
            if (dkdVar.i != null) {
                cun cunVar = dkdVar.h;
                Object[] objArr = cunVar.c;
                long[] jArr = cunVar.a;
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
                                    fdil.d(dkdVar.E(), null, null, new djx(dkdVar, (ebm) objArr[(i2 << 3) + i4], null), 3);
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
            }
            dkdVar.h.e();
            dkdVar.k();
        }
        return fctx.a;
    }
}
