package defpackage;

import android.net.Uri;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djvc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(hml hmlVar, int i) {
        int i2;
        hml hmlVar2;
        final int i3;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(273838333);
        if (i == 0) {
            i3 = 0;
            if (hmlVarC.I()) {
                hmlVarC.s();
                hmlVar2 = hmlVarC;
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                    hpxVarL.d = new fdat() { // from class: djux
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            djvc.a((hml) obj, hpy.a(i3 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i2 = 0;
        } else {
            i2 = i;
        }
        ics icsVarE = egq.e(egq.d(ics.e, 1.0f), 88.0f);
        ixm ixmVarA = edl.a(ecr.e, ibw.k, hmlVarC, 54);
        int iA = djut.a(hmg.b(hmlVarC));
        hmw hmwVar = (hmw) hmlVarC;
        hxi hxiVarAk = hmwVar.ak();
        ics icsVarB = icj.b(hmlVarC, icsVarE);
        fdae fdaeVar = jbb.a;
        hmlVarC.x();
        if (hmwVar.z) {
            hmlVarC.j(fdaeVar);
        } else {
            hmlVarC.z();
        }
        hsk.b(hmlVarC, ixmVarA, jbb.e);
        hsk.b(hmlVarC, hxiVarAk, jbb.d);
        fdat fdatVar = jbb.f;
        if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
            Integer numValueOf = Integer.valueOf(iA);
            hmwVar.af(numValueOf);
            hmlVarC.h(numValueOf, fdatVar);
        }
        hsk.b(hmlVarC, icsVarB, jbb.c);
        hmlVar2 = hmlVarC;
        dthx.b(jqu.b(R.string.link_preview_error_text, hmlVarC), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, glz.d(hmlVarC).i, hmlVar2, 0, 0, 65534);
        hmlVar2.n();
        i3 = i2;
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(djvh djvhVar, hml hmlVar, final int i) {
        int i2;
        ico icoVar;
        fdat fdatVar;
        fdat fdatVar2;
        hmw hmwVar;
        fdat fdatVar3;
        fdae fdaeVar;
        fdat fdatVar4;
        hml hmlVar2;
        ibx ibxVar;
        hmw hmwVar2;
        hml hmlVar3;
        final djvh djvhVar2 = djvhVar;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-701199013);
        if (i3 == 0) {
            i2 = i | (true != hmlVarC.D(djvhVar2) ? 2 : 4);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && hmlVarC.I()) {
            hmlVarC.s();
            hmlVar3 = hmlVarC;
        } else {
            djvg djvgVar = djvhVar2.h;
            ico icoVar2 = ics.e;
            boolean z = djvgVar.a;
            ics icsVarX = egq.x(icoVar2, 0.0f, dkkg.c(0.0f, z, false, hmlVarC, 5), 1);
            ecq ecqVar = ecr.c;
            ibx ibxVar2 = ibw.j;
            ixm ixmVarA = edl.a(ecqVar, ibxVar2, hmlVarC, 0);
            int iA = djut.a(hmg.b(hmlVarC));
            hmw hmwVar3 = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar3.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarX);
            fdae fdaeVar2 = jbb.a;
            hmlVarC.x();
            if (hmwVar3.z) {
                hmlVarC.j(fdaeVar2);
            } else {
                hmlVarC.z();
            }
            fdat fdatVar5 = jbb.e;
            hsk.b(hmlVarC, ixmVarA, fdatVar5);
            fdat fdatVar6 = jbb.d;
            hsk.b(hmlVarC, hxiVarAk, fdatVar6);
            fdat fdatVar7 = jbb.f;
            if (hmwVar3.z || !fdbq.f(hmwVar3.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar3.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar7);
            }
            fdat fdatVar8 = jbb.c;
            hsk.b(hmlVarC, icsVarB, fdatVar8);
            hmlVarC.v(79731301);
            Uri uri = djvhVar2.d;
            if (fdbq.f(uri, Uri.EMPTY)) {
                icoVar = icoVar2;
                fdatVar = fdatVar8;
                fdatVar2 = fdatVar6;
                hmwVar = hmwVar3;
                fdatVar3 = fdatVar7;
                fdaeVar = fdaeVar2;
                fdatVar4 = fdatVar5;
                hmlVar2 = hmlVarC;
                ibxVar = ibxVar2;
            } else {
                ics icsVarE = egq.e(egq.o(icoVar2, dkkg.c(0.0f, z, false, hmlVarC, 5)), 135.0f);
                ixm ixmVarA2 = ecz.a(ibw.a, false);
                int iA2 = djut.a(hmg.b(hmlVarC));
                hxi hxiVarAk2 = hmwVar3.ak();
                ics icsVarB2 = icj.b(hmlVarC, icsVarE);
                hmlVarC.x();
                if (hmwVar3.z) {
                    hmlVarC.j(fdaeVar2);
                } else {
                    hmlVarC.z();
                }
                hsk.b(hmlVarC, ixmVarA2, fdatVar5);
                hsk.b(hmlVarC, hxiVarAk2, fdatVar6);
                if (hmwVar3.z || !fdbq.f(hmwVar3.S(), Integer.valueOf(iA2))) {
                    Integer numValueOf2 = Integer.valueOf(iA2);
                    hmwVar3.af(numValueOf2);
                    hmlVarC.h(numValueOf2, fdatVar7);
                }
                hsk.b(hmlVarC, icsVarB2, fdatVar8);
                String str = djvhVar2.e;
                ics icsVarB3 = edf.a.b(icoVar2);
                djse djseVar = djvhVar2.g;
                fdatVar = fdatVar8;
                hmwVar = hmwVar3;
                fdaeVar = fdaeVar2;
                fdatVar4 = fdatVar5;
                fdatVar2 = fdatVar6;
                fdatVar3 = fdatVar7;
                icoVar = icoVar2;
                ibxVar = ibxVar2;
                djrv.a(uri, str, icsVarB3, null, null, null, iuz.d, null, 0.0f, null, null, null, null, null, djseVar, null, hmlVarC, 12582912, 0, 393080);
                hmlVar2 = hmlVarC;
                hmlVar2.v(850496695);
                hmwVar.ab();
                hmlVar2.n();
            }
            hmwVar.ab();
            ics icsVarD = egq.d(efy.e(icoVar, 16.0f, 12.0f), 1.0f);
            ixm ixmVarA3 = edl.a(ecr.g(8.0f), ibxVar, hmlVar2, 6);
            int iA3 = djut.a(hmg.b(hmlVar2));
            hxi hxiVarAk3 = hmwVar.ak();
            ics icsVarB4 = icj.b(hmlVar2, icsVarD);
            hmlVar2.x();
            hmw hmwVar4 = hmwVar;
            if (hmwVar4.z) {
                hmlVar2.j(fdaeVar);
            } else {
                hmlVar2.z();
            }
            hsk.b(hmlVar2, ixmVarA3, fdatVar4);
            hsk.b(hmlVar2, hxiVarAk3, fdatVar2);
            if (hmwVar4.z || !fdbq.f(hmwVar4.S(), Integer.valueOf(iA3))) {
                Integer numValueOf3 = Integer.valueOf(iA3);
                hmwVar4.af(numValueOf3);
                hmlVar2.h(numValueOf3, fdatVar3);
            }
            hsk.b(hmlVar2, icsVarB4, fdatVar);
            hmlVar2.v(2055674631);
            djvhVar2 = djvhVar;
            hml hmlVar4 = hmlVar2;
            String str2 = djvhVar2.a;
            if (fdgn.H(str2)) {
                hmwVar2 = hmwVar4;
            } else {
                hmwVar2 = hmwVar4;
                dthx.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, glz.d(hmlVar4).m, hmlVar4, 0, 3120, 55294);
            }
            hmwVar2.ab();
            hmlVar4.v(2055681812);
            String str3 = djvhVar2.b;
            if (!fdgn.H(str3)) {
                dthx.b(str3, null, 0L, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, glz.d(hmlVar4).l, hmlVar4, 0, 3120, 55294);
            }
            hmwVar2.ab();
            hmlVar4.v(2055689386);
            hmlVar3 = hmlVar4;
            String str4 = djvhVar2.c;
            if (!fdgn.H(str4)) {
                dthx.b(str4, null, 0L, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, glz.d(hmlVar3).l, hmlVar3, 0, 3120, 55294);
            }
            hmwVar2.ab();
            hmlVar3.n();
            hmlVar3.n();
        }
        hpx hpxVarL = hmlVar3.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djuw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    djvc.b(djvhVar2, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016 A[PHI: r13
      0x0016: PHI (r13v1 int) = (r13v0 int), (r13v3 int) binds: [B:3:0x0007, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(hml hmlVar, final int i) {
        hml hmlVarC = hmlVar.c(1992016201);
        if (i == 0) {
            i = 0;
            if (hmlVarC.I()) {
                hmlVarC.s();
            } else {
                ico icoVar = ics.e;
                ics icsVarE = egq.e(egq.d(icoVar, 1.0f), 88.0f);
                ixm ixmVarA = edl.a(ecr.e, ibw.k, hmlVarC, 54);
                int iA = djut.a(hmg.b(hmlVarC));
                hmw hmwVar = (hmw) hmlVarC;
                hxi hxiVarAk = hmwVar.ak();
                ics icsVarB = icj.b(hmlVarC, icsVarE);
                fdae fdaeVar = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.j(fdaeVar);
                } else {
                    hmlVarC.z();
                }
                hsk.b(hmlVarC, ixmVarA, jbb.e);
                hsk.b(hmlVarC, hxiVarAk, jbb.d);
                fdat fdatVar = jbb.f;
                if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar);
                }
                hsk.b(hmlVarC, icsVarB, jbb.c);
                dtgm.a(dihi.a(egq.k(icoVar, 36.0f), jqu.b(R.string.link_preview_loading_content_description, hmlVarC), true), 0L, 0.0f, 0L, 0, 0.0f, hmlVarC, 0, 62);
                hmlVarC.n();
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djuu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    djvc.c((hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(hml hmlVar, int i) {
        int i2;
        hml hmlVar2;
        final int i3;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(1800848897);
        if (i == 0) {
            i3 = 0;
            if (hmlVarC.I()) {
                hmlVarC.s();
                hmlVar2 = hmlVarC;
                hpxVarL = hmlVar2.L();
                if (hpxVarL == null) {
                    hpxVarL.d = new fdat() { // from class: djuy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            djvc.d((hml) obj, hpy.a(i3 | 1));
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i2 = 0;
        } else {
            i2 = i;
        }
        ico icoVar = ics.e;
        ics icsVarA = dme.a(efy.i(egq.e(egq.d(icoVar, 1.0f), 88.0f), 16.0f, 0.0f, 2), true, null);
        ixm ixmVarA = edl.a(ecr.e, ibw.k, hmlVarC, 54);
        int iA = djut.a(hmg.b(hmlVarC));
        hmw hmwVar = (hmw) hmlVarC;
        hxi hxiVarAk = hmwVar.ak();
        ics icsVarB = icj.b(hmlVarC, icsVarA);
        fdae fdaeVar = jbb.a;
        hmlVarC.x();
        if (hmwVar.z) {
            hmlVarC.j(fdaeVar);
        } else {
            hmlVarC.z();
        }
        hsk.b(hmlVarC, ixmVarA, jbb.e);
        hsk.b(hmlVarC, hxiVarAk, jbb.d);
        fdat fdatVar = jbb.f;
        if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
            Integer numValueOf = Integer.valueOf(iA);
            hmwVar.af(numValueOf);
            hmlVarC.h(numValueOf, fdatVar);
        }
        hsk.b(hmlVarC, icsVarB, jbb.c);
        dtfn.a(djrs.b(djrr.dn, hmlVarC), null, efy.j(egq.k(icoVar, 24.0f), 0.0f, 0.0f, 0.0f, 4.0f, 7), 0L, hmlVarC, 432, 8);
        hmlVar2 = hmlVarC;
        dthx.b(jqu.b(R.string.link_preview_tap_to_load_label_text, hmlVarC), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, glz.d(hmlVarC).i, hmlVar2, 0, 0, 65534);
        hmlVar2.n();
        i3 = i2;
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final djvm djvmVar, final ics icsVar, final ikp ikpVar, hml hmlVar, final int i) {
        int i2;
        djvmVar.getClass();
        hml hmlVarC = hmlVar.c(-1275159904);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.D(djvmVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= true != hmlVarC.D(ikpVar) ? 128 : 256;
        }
        if ((i3 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            icsVar = ics.e;
            ics icsVarA = joj.a(icsVar, "LinkPreviewContent");
            fctx fctxVar = fctx.a;
            hmlVarC.v(5004770);
            int i4 = i3 & 14;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (i4 == 4 || objS == hmk.a) {
                objS = new djva(djvmVar);
                hmwVar.af(objS);
            }
            hmwVar.ab();
            ics icsVarA2 = itf.a(icsVarA, fctxVar, (PointerInputEventHandler) objS);
            hmlVarC.v(-1362977632);
            dky dkyVarA = dljt.h(hmlVarC) ? null : dkz.a(1.0f, glz.a(hmlVarC).B);
            hmwVar.ab();
            gvk.c(icsVarA2, ikpVar, 0L, 0L, 0.0f, 0.0f, dkyVarA, hxe.d(-1790592005, new djvb(djvmVar), hmlVarC), hmlVarC, 60);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djuv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    djvm djvmVar2 = djvmVar;
                    ics icsVar2 = icsVar;
                    int i5 = i;
                    djvc.e(djvmVar2, icsVar2, ikpVar, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
