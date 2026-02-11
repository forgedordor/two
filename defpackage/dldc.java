package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dldc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final dldf dldfVar, ics icsVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        final ics icsVar3;
        hpx hpxVarL;
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(1986367642);
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dldfVar) ? 2 : 4) | i;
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
                fdae fdaeVar = dldfVar.c;
                ics icsVarB = dihi.b(egq.x(egq.e(icsVar3, 48.0f), 64.0f, 0.0f, 2));
                eve eveVar = glz.c(hmlVarC).b;
                dky dkyVarA = dkz.a(1.0f, glz.a(hmlVarC).B);
                egc egcVar = dtdc.a;
                ije ijeVar = (ije) hmlVarC.e(dldw.a);
                hmlVarC.v(1933837733);
                long j = ijeVar != null ? glz.a(hmlVarC).p : ijeVar.i;
                ((hmw) hmlVarC).ab();
                dtdi.d(fdaeVar, icsVarB, false, eveVar, dtdc.e(j, 0L, hmlVarC, 14), dkyVarA, new egd(4.0f, 4.0f, 4.0f, 4.0f), hxe.d(-33071000, new dldb(dldfVar), hmlVarC), hmlVarC, 817889280, 292);
            } else {
                hmlVarC.s();
                icsVar3 = icsVar2;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dlda
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        dldf dldfVar2 = dldfVar;
                        int i6 = i;
                        dldc.a(dldfVar2, icsVar3, (hml) obj, hpy.a(i6 | 1), i2);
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
            fdae fdaeVar2 = dldfVar.c;
            ics icsVarB2 = dihi.b(egq.x(egq.e(icsVar3, 48.0f), 64.0f, 0.0f, 2));
            eve eveVar2 = glz.c(hmlVarC).b;
            dky dkyVarA2 = dkz.a(1.0f, glz.a(hmlVarC).B);
            egc egcVar2 = dtdc.a;
            ije ijeVar2 = (ije) hmlVarC.e(dldw.a);
            hmlVarC.v(1933837733);
            if (ijeVar2 != null) {
            }
            ((hmw) hmlVarC).ab();
            dtdi.d(fdaeVar2, icsVarB2, false, eveVar2, dtdc.e(j, 0L, hmlVarC, 14), dkyVarA2, new egd(4.0f, 4.0f, 4.0f, 4.0f), hxe.d(-33071000, new dldb(dldfVar), hmlVarC), hmlVarC, 817889280, 292);
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }
}
