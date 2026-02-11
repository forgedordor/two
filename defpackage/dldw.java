package defpackage;

import android.content.Context;
import android.graphics.BitmapShader;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dldw {
    public static final hpt a = new hnz(hsi.a, dldu.a);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final dlfr dlfrVar, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        long j;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-578400234);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dlfrVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            hmlVarC.v(1849434622);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (objS == hmk.a) {
                hpl hplVar = new hpl(null, hsi.a);
                hmwVar.af(hplVar);
                objS = hplVar;
            }
            hox hoxVar = (hox) objS;
            hmwVar.ab();
            if (dlfrVar.b().b()) {
                hmlVarC.v(287676985);
                j = glz.a(hmlVarC).a;
                hmwVar.ab();
            } else {
                hmlVarC.v(287733746);
                j = glz.a(hmlVarC).B;
                hmwVar.ab();
            }
            dky dkyVarA = dkz.a(1.0f, j);
            egd egdVar = new egd(16.0f, 12.0f, 16.0f, 12.0f);
            fdae fdaeVarA = dlfrVar.a();
            hmlVarC.v(-1791818436);
            ics icsVarX = egq.x(icsVar, h(dlfrVar, hmlVarC), 0.0f, 2);
            if (hoxVar.a() != null) {
                icsVarX = icsVarX.a(efy.i(ics.e, 0.0f, Math.max(Math.min(fdcu.b((((int) (((jyi) r8).c & 4294967295L)) / (((Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b)).getResources().getDisplayMetrics().ydpi / 160.0f)) + 24.0f), 48) - 40, 0) / 2, 1));
            }
            hmwVar.ab();
            ics icsVarA = dihi.a(icsVarX, dlfrVar.d(), true);
            evm evmVarB = evn.b(dlfrVar.b().a());
            egc egcVar = dtdc.a;
            dtdi.d(fdaeVarA, icsVarA, false, evmVarB, dtdc.e(g(hmlVarC), 0L, hmlVarC, 14), dkyVarA, egdVar, hxe.d(392751496, new dlds(dlfrVar, hoxVar), hmlVarC), hmlVarC, 817889280, 292);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dldl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    dlfr dlfrVar2 = dlfrVar;
                    int iA = hpy.a(i4 | 1);
                    dldw.a(dlfrVar2, icsVar, (hml) obj, iA);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final dlfr dlfrVar, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1787602499);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dlfrVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            dky dkyVar = new dky(1.0f, new iiz(new BitmapShader(iig.a(jqm.b(R.drawable.chipbg, hmlVarC)), iiq.a(0), iiq.a(0))));
            egd egdVar = new egd(12.0f, 4.0f, 12.0f, 4.0f);
            fdae fdaeVarA = dlfrVar.a();
            ics icsVarA = dihi.a(egq.x(icsVar, h(dlfrVar, hmlVarC), 0.0f, 2), dlfrVar.d(), true);
            evm evmVarB = evn.b(dlfrVar.b().a());
            egc egcVar = dtdc.a;
            dtdi.d(fdaeVarA, icsVarA, false, evmVarB, dtdc.e(g(hmlVarC), 0L, hmlVarC, 14), dkyVar, egdVar, hxe.d(119619723, new dldt(dlfrVar), hmlVarC), hmlVarC, 817889280, 292);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dldo
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    dlfr dlfrVar2 = dlfrVar;
                    int iA = hpy.a(i4 | 1);
                    dldw.b(dlfrVar2, icsVar, (hml) obj, iA);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final ego egoVar, final dlfr dlfrVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1110296460);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(egoVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dlfrVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            ics icsVarB = egoVar.b(egq.k(ics.e, 18.0f), ibw.n);
            if (dlfrVar instanceof dlfq) {
                hmlVarC.v(-1298450911);
                dlfq dlfqVar = (dlfq) dlfrVar;
                dlfp dlfpVar = dlfqVar.a;
                if (dlfpVar instanceof dlfn) {
                    hmlVarC.v(-1298344736);
                    dtfn.a(jqq.a(((dlfn) dlfpVar).a, hmlVarC, 0), null, icsVarB, i(dlfqVar.b, hmlVarC), hmlVarC, 0, 0);
                    ((hmw) hmlVarC).ab();
                } else {
                    if (!(dlfpVar instanceof dlfo)) {
                        hmlVarC.v(-1843000589);
                        ((hmw) hmlVarC).ab();
                        throw new fctg();
                    }
                    hmlVarC.v(-1298040037);
                    djrv.a(((dlfo) dlfpVar).a, null, icsVarB, null, null, null, null, null, 0.0f, null, null, null, "ResourceUri", null, null, null, hmlVarC, 0, 196608, 491512);
                    hmlVarC = hmlVarC;
                    ((hmw) hmlVarC).ab();
                }
                ((hmw) hmlVarC).ab();
            } else {
                if (!(dlfrVar instanceof dlfk)) {
                    hmlVarC.v(-1843002338);
                    ((hmw) hmlVarC).ab();
                    throw new fctg();
                }
                hmlVarC.v(-1297777963);
                dlfk dlfkVar = (dlfk) dlfrVar;
                djrr djrrVar = dlfkVar.a;
                hmlVarC.v(-1842978691);
                inz inzVarB = djrrVar == null ? null : djrs.b(djrrVar, hmlVarC);
                hmw hmwVar = (hmw) hmlVarC;
                hmwVar.ab();
                if (inzVarB != null) {
                    dtfn.a(inzVarB, null, icsVarB, i(dlfkVar.b, hmlVarC), hmlVarC, 0, 0);
                }
                hmwVar.ab();
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dldr
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    ego egoVar2 = egoVar;
                    int iA = hpy.a(i4 | 1);
                    dldw.c(egoVar2, dlfrVar, (hml) obj, iA);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(final dlfr dlfrVar, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        long j;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1110554840);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dlfrVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            dlen dlenVarB = dlfrVar.b();
            boolean z = dlenVarB instanceof dlek;
            dlek dlekVar = z ? (dlek) dlenVarB : null;
            fdat fdatVar = dlekVar != null ? dlekVar.a : null;
            if (z) {
            }
            if (fdatVar != null) {
                hmlVarC.v(-405801005);
                j = ((ije) fdatVar.a(hmlVarC, 0)).i;
                ((hmw) hmlVarC).ab();
            } else if (dlenVarB.b()) {
                hmlVarC.v(-405655801);
                j = glz.a(hmlVarC).a;
                ((hmw) hmlVarC).ab();
            } else {
                hmlVarC.v(-405599040);
                j = glz.a(hmlVarC).B;
                ((hmw) hmlVarC).ab();
            }
            dky dkyVarA = dkz.a(1.0f, j);
            egd egdVar = new egd(12.0f, 4.0f, 12.0f, 4.0f);
            evm evmVarB = evn.b(dlfrVar.b().a());
            fdae fdaeVarA = dlfrVar.a();
            ics icsVarA = dihi.a(egq.x(icsVar, h(dlfrVar, hmlVarC), 0.0f, 2), dlfrVar.d(), true);
            egc egcVar = dtdc.a;
            dtdi.d(fdaeVarA, icsVarA, false, evmVarB, dtdc.e(g(hmlVarC), 0L, hmlVarC, 14), dkyVarA, egdVar, hxe.d(-1459431526, new dldv(dlfrVar), hmlVarC), hmlVarC, 817889280, 292);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dldm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    dlfr dlfrVar2 = dlfrVar;
                    int iA = hpy.a(i4 | 1);
                    dldw.d(dlfrVar2, icsVar, (hml) obj, iA);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final dlfr dlfrVar, final ics icsVar, hml hmlVar, final int i, final int i2) {
        int i3;
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(596044650);
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dlfrVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i3 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            int i6 = i3 & 112;
            if (i5 != 0) {
                icsVar = ics.e;
            }
            dlfk dlfkVar = dlfrVar instanceof dlfk ? (dlfk) dlfrVar : null;
            dlen dlenVar = dlfkVar != null ? dlfkVar.b : null;
            if (dlenVar instanceof dlej) {
                hmlVarC.v(1568264371);
                b(dlfrVar, icsVar, hmlVarC, i6);
                ((hmw) hmlVarC).ab();
            } else if (dlenVar instanceof dlei) {
                hmlVarC.v(1568266890);
                a(dlfrVar, icsVar, hmlVarC, i6);
                ((hmw) hmlVarC).ab();
            } else {
                hmlVarC.v(1568268334);
                d(dlfrVar, icsVar, hmlVarC, i3 & 126);
                ((hmw) hmlVarC).ab();
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dldn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i7 = i;
                    dlfr dlfrVar2 = dlfrVar;
                    int iA = hpy.a(i7 | 1);
                    dldw.e(dlfrVar2, icsVar, (hml) obj, iA, i2);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final dlfr dlfrVar, hox hoxVar, hml hmlVar, final int i, final int i2) {
        int i3;
        final hox hoxVar2;
        hmw hmwVar;
        int i4;
        fdat fdatVar;
        jyq jyqVarY;
        String strC;
        long j;
        hox hoxVar3;
        hmw hmwVar2;
        hml hmlVar2;
        hpx hpxVarL;
        hml hmlVarC = hmlVar.c(1886043818);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dlfrVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                hoxVar2 = hoxVar;
                i3 |= true != hmlVarC.D(hoxVar2) ? 16 : 32;
            }
            if ((i3 & 19) == 18 || !hmlVarC.I()) {
                final hox hoxVar4 = i5 == 0 ? null : hoxVar2;
                ecj ecjVarG = ecr.g(8.0f);
                ico icoVar = ics.e;
                ixm ixmVarA = egk.a(ecjVarG, ibw.m, hmlVarC, 6);
                long jB = hmg.b(hmlVarC);
                long j2 = jB ^ (jB >>> 32);
                hmwVar = (hmw) hmlVarC;
                hxi hxiVarAk = hmwVar.ak();
                ics icsVarB = icj.b(hmlVarC, icoVar);
                fdae fdaeVar = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                i4 = (int) j2;
                hsk.b(hmlVarC, ixmVarA, jbb.e);
                hsk.b(hmlVarC, hxiVarAk, jbb.d);
                fdatVar = jbb.f;
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i4))) {
                    Integer numValueOf = Integer.valueOf(i4);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar);
                }
                hsk.b(hmlVarC, icsVarB, jbb.c);
                egp egpVar = egp.a;
                c(egpVar, dlfrVar, hmlVarC, ((i3 << 3) & 112) | 6);
                if ((dlfrVar instanceof dlfk) || !((dlfk) dlfrVar).c) {
                    hmlVarC.v(-405435617);
                    jyqVarY = glz.d(hmlVarC).m;
                    hmwVar.ab();
                } else {
                    hmlVarC.v(-405533546);
                    jyqVarY = jyq.y(glz.d(hmlVarC).m, 0L, kjm.c(20), null, null, null, null, 0L, null, 0, 0, 0L, null, null, 0, 16777213);
                    hmwVar.ab();
                }
                jyq jyqVar = jyqVarY;
                dlen dlenVarB = dlfrVar.b();
                int i6 = i3;
                strC = dlfrVar.c();
                hmlVarC.v(-705810990);
                if (strC != null) {
                    hmlVar2 = hmlVarC;
                    hoxVar3 = hoxVar4;
                    hmwVar2 = hmwVar;
                } else {
                    if (dlenVarB instanceof dlek) {
                    }
                    if (dlenVarB.b()) {
                        hmlVarC.v(-1721097413);
                        j = glz.a(hmlVarC).a;
                        hmwVar.ab();
                    } else {
                        hmlVarC.v(-1721036622);
                        j = glz.a(hmlVarC).s;
                        hmwVar.ab();
                    }
                    ics icsVarB2 = egpVar.b(icoVar, ibw.n);
                    hmlVarC.v(5004770);
                    int i7 = i6 & 112;
                    Object objS = hmwVar.S();
                    if (i7 == 32 || objS == hmk.a) {
                        objS = new fdap() { // from class: dldp
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                jyi jyiVar = (jyi) obj;
                                hpt hptVar = dldw.a;
                                jyiVar.getClass();
                                hox hoxVar5 = hoxVar4;
                                if (hoxVar5 != null) {
                                    hoxVar5.b(jyiVar);
                                }
                                return fctx.a;
                            }
                        };
                        hmwVar.af(objS);
                    }
                    hmwVar.ab();
                    hoxVar3 = hoxVar4;
                    hmwVar2 = hmwVar;
                    dthx.b(strC, icsVarB2, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, (fdap) objS, jyqVar, hmlVarC, 0, 0, 32760);
                    hmlVar2 = hmlVarC;
                }
                hmwVar2.ab();
                hmlVar2.v(-705792276);
                hmwVar2.ab();
                hmlVar2.n();
                hoxVar2 = hoxVar3;
            } else {
                hmlVarC.s();
                hmlVar2 = hmlVarC;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dldq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        int i8 = i;
                        dlfr dlfrVar2 = dlfrVar;
                        int iA = hpy.a(i8 | 1);
                        dldw.f(dlfrVar2, hoxVar2, (hml) obj, iA, i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        hoxVar2 = hoxVar;
        if ((i3 & 19) == 18) {
            if (i5 == 0) {
            }
            ecj ecjVarG2 = ecr.g(8.0f);
            ico icoVar2 = ics.e;
            ixm ixmVarA2 = egk.a(ecjVarG2, ibw.m, hmlVarC, 6);
            long jB2 = hmg.b(hmlVarC);
            long j22 = jB2 ^ (jB2 >>> 32);
            hmwVar = (hmw) hmlVarC;
            hxi hxiVarAk2 = hmwVar.ak();
            ics icsVarB3 = icj.b(hmlVarC, icoVar2);
            fdae fdaeVar2 = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
            }
            i4 = (int) j22;
            hsk.b(hmlVarC, ixmVarA2, jbb.e);
            hsk.b(hmlVarC, hxiVarAk2, jbb.d);
            fdatVar = jbb.f;
            if (!hmwVar.z) {
                Integer numValueOf2 = Integer.valueOf(i4);
                hmwVar.af(numValueOf2);
                hmlVarC.h(numValueOf2, fdatVar);
                hsk.b(hmlVarC, icsVarB3, jbb.c);
                egp egpVar2 = egp.a;
                c(egpVar2, dlfrVar, hmlVarC, ((i3 << 3) & 112) | 6);
                if (dlfrVar instanceof dlfk) {
                    hmlVarC.v(-405435617);
                    jyqVarY = glz.d(hmlVarC).m;
                    hmwVar.ab();
                    jyq jyqVar2 = jyqVarY;
                    dlen dlenVarB2 = dlfrVar.b();
                    int i62 = i3;
                    strC = dlfrVar.c();
                    hmlVarC.v(-705810990);
                    if (strC != null) {
                    }
                    hmwVar2.ab();
                    hmlVar2.v(-705792276);
                    hmwVar2.ab();
                    hmlVar2.n();
                    hoxVar2 = hoxVar3;
                }
            }
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final long g(hml hmlVar) {
        hmlVar.v(-918311533);
        ije ijeVar = (ije) hmlVar.e(a);
        long j = ijeVar == null ? glz.a(hmlVar).p : ijeVar.i;
        ((hmw) hmlVar).ab();
        return j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final float h(dlfr dlfrVar, hml hmlVar) {
        hmlVar.v(-434164891);
        String strC = dlfrVar.c();
        ((hmw) hmlVar).ab();
        return strC != null ? 64.0f : 48.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final long i(dlen dlenVar, hml hmlVar) {
        long j;
        hmlVar.v(-1098809980);
        if (dlenVar instanceof dlel) {
            hmlVar.v(1592767028);
            j = glz.a(hmlVar).a;
            ((hmw) hmlVar).ab();
        } else if (dlenVar instanceof dlem) {
            hmlVar.v(605572687);
            ((hmw) hmlVar).ab();
            j = ije.h;
        } else {
            hmlVar.v(605574283);
            j = glz.a(hmlVar).a;
            ((hmw) hmlVar).ab();
        }
        ((hmw) hmlVar).ab();
        return j;
    }
}
