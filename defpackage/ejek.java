package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejek {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final hsf hsfVar, final int i, hml hmlVar, final int i2) {
        int i3;
        String str;
        hml hmlVar2;
        String strB;
        hpx hpxVarL;
        hsfVar.getClass();
        int i4 = i2 & 6;
        hml hmlVarC = hmlVar.c(244115317);
        if (i4 == 0) {
            i3 = (true != hmlVarC.D(hsfVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != hmlVarC.B(i) ? 16 : 32;
        }
        if ((i3 & 19) != 18 || !hmlVarC.I()) {
            ejfe ejfeVar = (ejfe) hsfVar.a();
            hmlVarC.v(-1628378628);
            if (ejfeVar == ejfe.b) {
                if (i > 1) {
                    hmlVarC.v(1059955429);
                    strB = jqu.b(R.string.select_outline_multi_subjects, hmlVarC);
                    ((hmw) hmlVarC).ab();
                } else {
                    hmlVarC.v(1060032340);
                    strB = jqu.b(R.string.select_outline, hmlVarC);
                    ((hmw) hmlVarC).ab();
                }
                str = strB;
            } else {
                if (ejfeVar != ejfe.a && ejfeVar != ejfe.c) {
                    throw new fctg();
                }
                str = null;
            }
            ((hmw) hmlVarC).ab();
            if (str != null) {
                long j = ejfu.a;
                hmlVar2 = hmlVarC;
                gyj.c(str, egq.d(efy.e(ics.e, 40.0f, 32.0f), 1.0f), ejfu.a, 0L, null, null, 0L, new khk(3), 0L, 0, false, 0, 0, null, glz.d(hmlVarC).g, hmlVar2, 0, 0, 130040);
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: ejej
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        hsf hsfVar2 = hsfVar;
                        int i5 = i2;
                        ejek.a(hsfVar2, i, (hml) obj, hpy.a(i5 | 1));
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        hmlVarC.s();
        hmlVar2 = hmlVarC;
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }
}
