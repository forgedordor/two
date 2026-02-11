package defpackage;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djmd {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(ics icsVar, final fdae fdaeVar, final String str, boolean z, hml hmlVar, final int i, final int i2) {
        ics icsVar2;
        int i3;
        fdae fdaeVar2;
        int i4;
        boolean z2;
        final ics icsVar3;
        final boolean z3;
        hpx hpxVarL;
        fdaeVar.getClass();
        str.getClass();
        int i5 = i2 & 1;
        hml hmlVarC = hmlVar.c(-535680474);
        if (i5 != 0) {
            i3 = i | 6;
            icsVar2 = icsVar;
        } else if ((i & 6) == 0) {
            icsVar2 = icsVar;
            i3 = (true != hmlVarC.D(icsVar2) ? 2 : 4) | i;
        } else {
            icsVar2 = icsVar;
            i3 = i;
        }
        if ((i2 & 2) == 0) {
            if ((i & 48) == 0) {
                fdaeVar2 = fdaeVar;
                i3 |= true != hmlVarC.F(fdaeVar2) ? 16 : 32;
            }
            if ((i2 & 4) == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.D(str) ? 128 : 256;
            }
            i4 = i2 & 8;
            z2 = i4 != 0;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                i3 |= true != hmlVarC.E(z) ? 1024 : 2048;
            }
            if ((i3 & 1171) == 1170 || !hmlVarC.I()) {
                icsVar3 = i5 == 0 ? ics.e : icsVar2;
                boolean z4 = (true ^ z2) | z;
                int i6 = i3 >> 3;
                int i7 = (i3 << 3) & 112;
                dtdi.e(fdaeVar2, icsVar3, z4, null, null, null, hxe.d(-1880376669, new djly(str), hmlVarC), hmlVarC, i7 | (i6 & 14) | 805306368 | (i6 & 896), 504);
                z3 = z4;
            } else {
                hmlVarC.s();
                icsVar3 = icsVar2;
                z3 = z;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: djlp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        ics icsVar4 = icsVar3;
                        fdae fdaeVar3 = fdaeVar;
                        String str2 = str;
                        djmd.a(icsVar4, fdaeVar3, str2, z3, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        fdaeVar2 = fdaeVar;
        if ((i2 & 4) == 0) {
        }
        i4 = i2 & 8;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i3 & 1171) == 1170) {
            if (i5 == 0) {
            }
            boolean z42 = (true ^ z2) | z;
            int i62 = i3 >> 3;
            int i72 = (i3 << 3) & 112;
            dtdi.e(fdaeVar2, icsVar3, z42, null, null, null, hxe.d(-1880376669, new djly(str), hmlVarC), hmlVarC, i72 | (i62 & 14) | 805306368 | (i62 & 896), 504);
            z3 = z42;
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final dktq dktqVar, final dktq dktqVar2, hml hmlVar, final int i) {
        int i2;
        hmw hmwVar;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-746255723);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dktqVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dktqVar2) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            ico icoVar = ics.e;
            ics icsVarJ = efy.j(icoVar, 24.0f, 24.0f, 24.0f, 0.0f, 8);
            ixm ixmVarA = egk.a(ecr.b, ibw.m, hmlVarC, 6);
            long jB = hmg.b(hmlVarC);
            long j = jB ^ (jB >>> 32);
            hmw hmwVar2 = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar2.ak();
            ics icsVarB = icj.b(hmlVarC, icsVarJ);
            fdae fdaeVar = jbb.a;
            hmlVarC.x();
            if (hmwVar2.z) {
                hmlVarC.j(fdaeVar);
            } else {
                hmlVarC.z();
            }
            int i4 = (int) j;
            hsk.b(hmlVarC, ixmVarA, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdat fdatVar = jbb.f;
            if (hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(i4))) {
                Integer numValueOf = Integer.valueOf(i4);
                hmwVar2.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar);
            }
            hsk.b(hmlVarC, icsVarB, jbb.c);
            egt.a(egp.a.a(icoVar, 1.0f, true), hmlVarC);
            hmlVarC.v(-2117559163);
            if (dktqVar2 != null) {
                a(null, dktqVar2.c, dktqVar2.a, dktqVar2.b, hmlVarC, 0, 1);
            }
            hmwVar2.ab();
            hmlVarC.v(-2117554727);
            if (dktqVar != null) {
                hmwVar = hmwVar2;
                a(efy.j(icoVar, 8.0f, 0.0f, 0.0f, 0.0f, 14), dktqVar.c, dktqVar.a, dktqVar.b, hmlVarC, 6, 0);
            } else {
                hmwVar = hmwVar2;
            }
            hmwVar.ab();
            hmlVarC.n();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djlt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dktq dktqVar3 = dktqVar;
                    int i5 = i;
                    djmd.b(dktqVar3, dktqVar2, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final djrr djrrVar, final ije ijeVar, hml hmlVar, final int i, final int i2) {
        int i3;
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(2134529896);
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.B(djrrVar.ordinal()) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.D(ijeVar) ? 16 : 32;
        }
        if ((i3 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            if (i5 != 0) {
                ijeVar = null;
            }
            inz inzVarB = djrs.b(djrrVar, hmlVarC);
            hmlVarC.v(-1711133367);
            long j = ijeVar == null ? ((ije) hmlVarC.e(gea.a)).i : ijeVar.i;
            ((hmw) hmlVarC).ab();
            dtfn.a(inzVarB, null, null, j, hmlVarC, 0, 4);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djls
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    djrr djrrVar2 = djrrVar;
                    int i6 = i;
                    djmd.c(djrrVar2, ijeVar, (hml) obj, hpy.a(i6 | 1), i2);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final ics icsVar, boolean z, final fdae fdaeVar, knl knlVar, final fdau fdauVar, hml hmlVar, final int i, final int i2) {
        int i3;
        knl knlVar2;
        final knl knlVar3;
        hpx hpxVarL;
        icsVar.getClass();
        fdauVar.getClass();
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(-5142472);
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        boolean z2 = i5 == 0;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= true != hmlVarC.F(fdaeVar) ? 128 : 256;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                knlVar2 = knlVar;
                i3 |= true != hmlVarC.D(knlVar2) ? 1024 : 2048;
            }
            if ((i & 24576) == 0) {
                i3 |= true != hmlVarC.F(fdauVar) ? 8192 : 16384;
            }
            if ((i3 & 9363) == 9362 || !hmlVarC.I()) {
                z &= z2;
                knl knlVar4 = i6 == 0 ? new knl(false, 7) : knlVar2;
                int i7 = i3 >> 6;
                kme.a(fdaeVar, knlVar4, hxe.d(-1593463167, new djmc(z, icsVar, fdauVar), hmlVarC), hmlVarC, (i7 & 14) | 384 | (i7 & 112), 0);
                knlVar3 = knlVar4;
            } else {
                hmlVarC.s();
                knlVar3 = knlVar2;
            }
            final boolean z3 = z;
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: djlu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        ics icsVar2 = icsVar;
                        boolean z4 = z3;
                        fdae fdaeVar2 = fdaeVar;
                        knl knlVar5 = knlVar3;
                        djmd.d(icsVar2, z4, fdaeVar2, knlVar5, fdauVar, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 3072;
        knlVar2 = knlVar;
        if ((i & 24576) == 0) {
        }
        if ((i3 & 9363) == 9362) {
            z &= z2;
            if (i6 == 0) {
            }
            int i72 = i3 >> 6;
            kme.a(fdaeVar, knlVar4, hxe.d(-1593463167, new djmc(z, icsVar, fdauVar), hmlVarC), hmlVarC, (i72 & 14) | 384 | (i72 & 112), 0);
            knlVar3 = knlVar4;
        }
        final boolean z32 = z;
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final ics icsVar, final List list, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(978261951);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(list) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
            hmlVar2 = hmlVarC;
        } else {
            ejy ejyVarA = ekb.a(0, hmlVarC, 3);
            ics icsVarF = egq.f(efy.j(icsVar, true != ((Boolean) dljt.b(hmlVarC).k.invoke()).booleanValue() ? 8.0f : 0.0f, 24.0f, true == ((Boolean) dljt.b(hmlVarC).k.invoke()).booleanValue() ? 0.0f : 8.0f, 0.0f, 8), 84.0f, 252.0f);
            hmlVarC.v(5004770);
            boolean zF = hmlVarC.F(list);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (zF || objS == hmk.a) {
                objS = new fdap() { // from class: djlq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        eio eioVar = (eio) obj;
                        eioVar.getClass();
                        List list2 = list;
                        eioVar.a(list2.size(), null, new djlz(list2), new hxd(802480018, true, new djma(list2)));
                        return fctx.a;
                    }
                };
                hmwVar.af(objS);
            }
            hmwVar.ab();
            hmlVar2 = hmlVarC;
            eig.a(icsVarF, ejyVarA, null, false, null, null, null, false, null, (fdap) objS, hmlVar2, 0, 508);
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djlr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ics icsVar2 = icsVar;
                    int i4 = i;
                    djmd.e(icsVar2, list, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f(final String str, final boolean z, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-651317604);
        if (i3 == 0) {
            i2 = i | (true != hmlVarC.D(str) ? 2 : 4);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.E(z) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
            hmlVar2 = hmlVarC;
        } else {
            int i4 = i2;
            hmlVar2 = hmlVarC;
            dthx.b(str, efy.i(egq.d(ics.e, 1.0f), 24.0f, 0.0f, 2), dtcj.e(hmlVar2), 0L, null, null, 0L, z ? new khk(3) : null, 0L, 0, false, 0, 0, null, glz.d(hmlVar2).f, hmlVar2, (i4 & 14) | 48, 0, 65016);
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djlx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    String str2 = str;
                    int i5 = i;
                    djmd.f(str2, z, (hml) obj, hpy.a(i5 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float g(hml hmlVar) {
        hmlVar.v(-851504799);
        float f = ((Configuration) hmlVar.e(AndroidCompositionLocals_androidKt.a)).screenWidthDp;
        hmlVar.o();
        return f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(final String str, final List list, ics icsVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        hml hmlVar2;
        final ics icsVar3;
        hpx hpxVarL;
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(-2117342138);
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(str) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.F(list) ? 16 : 32;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 128 : 256;
            }
            if (((i3 | 3072) & 1171) == 1170 || !hmlVarC.I()) {
                ics icsVar4 = i5 == 0 ? ics.e : icsVar2;
                hmlVar2 = hmlVarC;
                dijr.f(new diju(str, list, (String) null), null, dpc.c(icsVar4, dpc.a(0, hmlVarC, 0, 1), false & ((14 & 8) == 0), (14 & 2) != 0, true), dtcj.d(hmlVarC), jyq.y(glz.d(hmlVarC).k, 0L, 0L, null, null, null, null, 0L, null, Integer.MIN_VALUE, 0, 0L, null, null, 0, 16744447), null, 0L, null, false, null, null, null, null, hmlVar2, 0, 0, 8162);
                icsVar3 = icsVar4;
            } else {
                hmlVarC.s();
                hmlVar2 = hmlVarC;
                icsVar3 = icsVar2;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: djlv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        String str2 = str;
                        List list2 = list;
                        djmd.h(str2, list2, icsVar3, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 384;
        icsVar2 = icsVar;
        if (((i3 | 3072) & 1171) == 1170) {
            if (i5 == 0) {
            }
            hmlVar2 = hmlVarC;
            dijr.f(new diju(str, list, (String) null), null, dpc.c(icsVar4, dpc.a(0, hmlVarC, 0, 1), false & ((14 & 8) == 0), (14 & 2) != 0, true), dtcj.d(hmlVarC), jyq.y(glz.d(hmlVarC).k, 0L, 0L, null, null, null, null, 0L, null, Integer.MIN_VALUE, 0, 0L, null, null, 0, 16744447), null, 0L, null, false, null, null, null, null, hmlVar2, 0, 0, 8162);
            icsVar3 = icsVar4;
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void i(final dktq dktqVar, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        hml hmlVarC = hmlVar.c(1231953501);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.D(dktqVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i3 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            ico icoVar = ics.e;
            a(icoVar, dktqVar.c, dktqVar.a, dktqVar.b, hmlVarC, (i3 >> 3) & 14, 0);
            icsVar = icoVar;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djlw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dktq dktqVar2 = dktqVar;
                    int i4 = i;
                    djmd.i(dktqVar2, icsVar, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
