package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmue {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015 A[PHI: r14
      0x0015: PHI (r14v1 int) = (r14v0 int), (r14v3 int) binds: [B:3:0x0007, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(hml hmlVar, final int i) {
        hml hmlVarC = hmlVar.c(2096887977);
        if (i == 0) {
            i = 0;
            if (hmlVarC.I()) {
                hmlVarC.s();
            } else {
                final Context context = (Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b);
                final String strB = jqu.b(R.string.settings_button_text, hmlVarC);
                ics icsVarA = dkl.a(ics.e, glz.a(hmlVarC).a, evn.a);
                hmlVarC.v(5004770);
                boolean zD = hmlVarC.D(strB);
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                if (zD || objS == hmk.a) {
                    objS = new fdap() { // from class: dmub
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            jto jtoVar = (jto) obj;
                            jtoVar.getClass();
                            jtk.k(jtoVar, strB);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                }
                hmwVar.ab();
                ics icsVarB = jsh.b(icsVarA, (fdap) objS);
                hmlVarC.v(5004770);
                boolean zF = hmlVarC.F(context);
                Object objS2 = hmwVar.S();
                if (zF || objS2 == hmk.a) {
                    objS2 = new fdae() { // from class: dmuc
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            Context context2 = context;
                            context2.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context2.getPackageName(), null)));
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS2);
                }
                hmwVar.ab();
                dtdi.a((fdae) objS2, icsVarB, false, null, null, null, null, null, dmtz.a, hmlVarC, 805306368, 508);
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dmud
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dmue.a((hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(Context context, String str) {
        context.getClass();
        return kxj.c(context, str) == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final ics icsVar, final int i, hml hmlVar, final int i2) {
        int i3;
        String strB;
        hml hmlVarC = hmlVar.c(-1758067918);
        if ((i2 & 6) == 0) {
            i3 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != hmlVarC.B(i + (-1)) ? 16 : 32;
        }
        if ((i3 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            int i4 = i - 1;
            ics icsVarD = egq.d(efy.i(icsVar, 50.0f, 0.0f, 2), 1.0f);
            ixm ixmVarA = edl.a(ecr.e, ibw.k, hmlVarC, 54);
            long jB = hmg.b(hmlVarC);
            long j = (jB >>> 32) ^ jB;
            hmw hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarD);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            int i5 = (int) j;
            hsk.b(hmlVarC, ixmVarA, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdat fdatVar = jbb.f;
            if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i5))) {
                Integer numValueOf = Integer.valueOf(i5);
                hmwVar.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar);
            }
            hsk.b(hmlVarC, icsVarB, jbb.c);
            if (i4 != 0) {
                hmlVarC.v(-1959000456);
                strB = jqu.b(R.string.enable_gallery_permission_rationale, hmlVarC);
                hmwVar.ab();
            } else {
                hmlVarC.v(-1959003049);
                strB = jqu.b(R.string.enable_camera_permission_rationale, hmlVarC);
                hmwVar.ab();
            }
            gyj.c(strB, null, glz.a(hmlVarC).q, 0L, null, null, 0L, new khk(3), 0L, 0, false, 0, 0, null, glz.d(hmlVarC).g, hmlVarC, 0, 0, 130042);
            egt.a(egq.e(ics.e, 24.0f), hmlVarC);
            a(hmlVarC, 0);
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dmua
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ics icsVar2 = icsVar;
                    int i6 = i2;
                    dmue.c(icsVar2, i, (hml) obj, hpy.a(i6 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
