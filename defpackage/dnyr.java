package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnyr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(hml hmlVar, int i) {
        int i2;
        hml hmlVar2;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(946677983);
        final int i3 = 0;
        if (i != 0) {
            i2 = i;
        } else {
            if (hmlVarC.I()) {
                hmlVarC.s();
                hmlVar2 = hmlVarC;
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                    hpxVarL.d = new fdat() { // from class: dnyq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            dnyr.a((hml) obj, hpy.a(i3 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i2 = 0;
        }
        ijp ijpVarB = jqm.b(R.drawable.emotify_zero_state_illustration, hmlVarC);
        ico icoVar = ics.e;
        ixm ixmVarA = ecz.a(ibw.a, false);
        long jB = hmg.b(hmlVarC);
        long j = jB ^ (jB >>> 32);
        hmw hmwVar = (hmw) hmlVarC;
        hxi hxiVarAk = hmwVar.ak();
        ics icsVarB = icj.b(hmlVarC, icoVar);
        fdae fdaeVar = jbb.a;
        hmlVarC.x();
        if (hmwVar.z) {
            hmlVarC.j(fdaeVar);
        } else {
            hmlVarC.z();
        }
        int i4 = (int) j;
        hsk.b(hmlVarC, ixmVarA, jbb.e);
        hsk.b(hmlVarC, hxiVarAk, jbb.d);
        fdat fdatVar = jbb.f;
        if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i4))) {
            Integer numValueOf = Integer.valueOf(i4);
            hmwVar.af(numValueOf);
            hmlVarC.h(numValueOf, fdatVar);
        }
        hsk.b(hmlVarC, icsVarB, jbb.c);
        hmlVar2 = hmlVarC;
        gyj.c(jqu.b(R.string.zero_state_text, hmlVarC), efy.j(idb.a(edf.a.a(icoVar, ibw.e), 2.0f), 0.0f, 16.0f, 0.0f, 0.0f, 13), glz.a(hmlVarC).q, 0L, null, null, 0L, new khk(3), 0L, 0, false, 0, 0, null, jyq.y(glz.d(hmlVarC).g, 0L, 0L, null, null, null, null, 0L, new iko(glz.a(hmlVarC).p, (4294967295L & Float.floatToRawIntBits(4.0f)) | (Float.floatToRawIntBits(4.0f) << 32), 8.0f), 0, 0, 0L, null, null, 0, 16769023), hmlVar2, 0, 0, 130040);
        dnc.b(ijpVarB, null, egq.c(icoVar, 1.0f), new icd(0.0f, -0.5f), iuz.a, hmlVar2, 25008, 224);
        hmlVar2.n();
        i3 = i2;
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }
}
