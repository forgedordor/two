package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlcq {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final dlcr dlcrVar, ics icsVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        final ics icsVar3;
        hml hmlVar2;
        hpx hpxVarL;
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1188894782);
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dlcrVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i3 & 19) == 18 || !hmlVarC.I()) {
                icsVar3 = i5 == 0 ? ics.e : icsVar2;
                hmlVarC.v(-2063409815);
                hmlVar2 = hmlVarC;
                djrv.a(dlcrVar.a, null, egq.k(icsVar3, 24.0f), null, null, null, null, null, 0.0f, null, null, null, "sim_icon", null, null, null, hmlVar2, 0, 196608, 491512);
                ((hmw) hmlVar2).ab();
            } else {
                hmlVarC.s();
                hmlVar2 = hmlVarC;
                icsVar3 = icsVar2;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dlcp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        dlcr dlcrVar2 = dlcrVar;
                        int i6 = i;
                        dlcq.a(dlcrVar2, icsVar3, (hml) obj, hpy.a(i6 | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        icsVar2 = icsVar;
        if ((i3 & 19) == 18) {
            if (i5 == 0) {
            }
            hmlVarC.v(-2063409815);
            hmlVar2 = hmlVarC;
            djrv.a(dlcrVar.a, null, egq.k(icsVar3, 24.0f), null, null, null, null, null, 0.0f, null, null, null, "sim_icon", null, null, null, hmlVar2, 0, 196608, 491512);
            ((hmw) hmlVar2).ab();
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }
}
