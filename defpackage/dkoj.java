package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkoj {
    public static final /* synthetic */ int a = 0;
    private static final hpt b = new hsg(new fdae() { // from class: dkoe
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            int i = dkoj.a;
            return new LinkedHashSet();
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v10, resolved type: dkod */
    /* JADX DEBUG: Multi-variable search result rejected for r7v11, resolved type: dkod */
    /* JADX DEBUG: Multi-variable search result rejected for r7v25, resolved type: dkob */
    /* JADX DEBUG: Multi-variable search result rejected for r7v26, resolved type: dkod */
    /* JADX DEBUG: Multi-variable search result rejected for r7v8, resolved type: dkob */
    /* JADX DEBUG: Multi-variable search result rejected for r7v9, resolved type: dkob */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final dkol dkolVar, String str, boolean z, hml hmlVar, final int i, final int i2) {
        int i3;
        String str2;
        int i4;
        boolean z2;
        String str3;
        char c;
        hmw hmwVar;
        ico icoVar;
        int i5;
        fdat fdatVar;
        hmw hmwVar2;
        String str4;
        ics icsVar;
        dkob dkobVar;
        dkod dkodVar;
        final String str5;
        ddp ddpVar;
        dkod dkodVar2;
        hpx hpxVarL;
        boolean z3 = z;
        int i6 = i2 & 1;
        hml hmlVarC = hmlVar.c(84571212);
        if (i6 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dkolVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                str2 = str;
                i3 |= true != hmlVarC.D(str2) ? 16 : 32;
            }
            i4 = i2 & 4;
            z2 = i4 != 0;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.E(z3) ? 128 : 256;
            }
            if ((i3 & 147) == 146 || !hmlVarC.I()) {
                String str6 = i7 == 0 ? "0" : str2;
                z3 &= z2;
                str3 = (dkolVar != null || (dkodVar2 = dkolVar.a) == null) ? null : dkodVar2.a;
                hmlVarC.v(-331436754);
                if (str3 == null) {
                    hpt hptVar = b;
                    boolean zContains = ((Set) hmlVarC.e(hptVar)).contains(str3);
                    hmlVarC.v(1849434622);
                    hmw hmwVar3 = (hmw) hmlVarC;
                    c = ' ';
                    Object objS = hmwVar3.S();
                    Object obj = hmk.a;
                    if (objS == obj) {
                        objS = ddq.a((!dkolVar.d || zContains) ? 0.0f : 1.0f);
                        hmwVar3.af(objS);
                    }
                    ddp ddpVar2 = (ddp) objS;
                    hmwVar3.ab();
                    if (!dkolVar.d) {
                        ddpVar = ddpVar2;
                        hmlVarC.v(-331413333);
                        ((Set) hmlVarC.e(hptVar)).add(str3);
                        hmwVar3.ab();
                    } else if (zContains) {
                        hmlVarC.v(-1684329779);
                        dljn dljnVarD = dljt.d(hmlVarC);
                        Set set = (Set) hmlVarC.e(hptVar);
                        fctx fctxVar = fctx.a;
                        hmlVarC.v(-1224400529);
                        boolean zF = hmlVarC.F(ddpVar2) | hmlVarC.D(dljnVarD) | hmlVarC.F(set) | hmlVarC.D(str3);
                        Object objS2 = hmwVar3.S();
                        if (zF || objS2 == obj) {
                            ddpVar = ddpVar2;
                            objS2 = new dkoi(ddpVar, dljnVarD, set, str3, null);
                            hmwVar3.af(objS2);
                        } else {
                            ddpVar = ddpVar2;
                        }
                        hmwVar3.ab();
                        hob.g(fctxVar, (fdat) objS2, hmlVarC);
                        hmwVar3.ab();
                    } else {
                        ddpVar = ddpVar2;
                        hmlVarC.v(-1683818186);
                        hmwVar3.ab();
                    }
                    fFloatValue = ((Number) ddpVar.d()).floatValue();
                } else {
                    c = ' ';
                }
                hmwVar = (hmw) hmlVarC;
                hmwVar.ab();
                icoVar = ics.e;
                ics icsVarA = ien.a(icoVar, fFloatValue);
                ixm ixmVarA = edl.a(ecr.c, ibw.j, hmlVarC, 0);
                long jB = hmg.b(hmlVarC);
                long j = jB ^ (jB >>> c);
                hxi hxiVarAk = hmwVar.ak();
                ics icsVarB = icj.b(hmlVarC, icsVarA);
                fdae fdaeVar = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                i5 = (int) j;
                hsk.b(hmlVarC, ixmVarA, jbb.e);
                hsk.b(hmlVarC, hxiVarAk, jbb.d);
                fdatVar = jbb.f;
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i5))) {
                    Integer numValueOf = Integer.valueOf(i5);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar);
                }
                hsk.b(hmlVarC, icsVarB, jbb.c);
                hmlVarC.v(742889041);
                if (dkolVar != null && c(dkolVar)) {
                    egt.a(egq.e(icoVar, 8.0f), hmlVarC);
                    if (dkolVar.a != null || dkolVar.b != null) {
                        egt.a(egq.e(icoVar, 8.0f), hmlVarC);
                    }
                }
                hmwVar.ab();
                if (dkolVar == null) {
                    hmlVarC.v(1555003909);
                    String str7 = str6;
                    dkoc dkocVar = dkolVar.b;
                    diih diihVar = dkocVar != null ? dkocVar.a : null;
                    dap dapVar = dap.a;
                    dljl dljlVar = dljt.d(hmlVarC).q;
                    dar darVarM = dae.m(dea.c(100, 0, dljt.d(hmlVarC).r.d, 2), 2);
                    icc iccVar = ibw.n;
                    dljl dljlVar2 = dljt.d(hmlVarC).q;
                    dljl dljlVar3 = dljt.d(hmlVarC).q;
                    hmwVar2 = hmwVar;
                    str4 = str7;
                    icsVar = null;
                    diig.a(dkocVar, diihVar, dapVar, darVarM.a(dae.q(new dia(100, 50, dljt.d(hmlVarC).r.d), iccVar, 12)), null, dkoa.a, hmlVarC, 196608, 16);
                    hmwVar2.ab();
                } else {
                    hmwVar2 = hmwVar;
                    str4 = str6;
                    icsVar = null;
                    hmlVarC.v(1555867972);
                    hmwVar2.ab();
                }
                dkobVar = dkolVar == null ? dkolVar.c : icsVar;
                hmlVarC.v(742928580);
                if (dkobVar != 0) {
                    dihz.c(dkobVar.a, icsVar, hmlVarC, 0);
                }
                hmwVar2.ab();
                dkodVar = dkolVar == null ? dkolVar.a : icsVar;
                hmlVarC.v(742930254);
                if (dkodVar != 0) {
                    b(dkodVar, str4, z3, hmlVarC, i3 & 1008);
                }
                hmwVar2.ab();
                hmlVarC.v(742932977);
                if (dkolVar != null && c(dkolVar)) {
                    egt.a(egq.e(icoVar, 8.0f), hmlVarC);
                    if (dkolVar.a == null) {
                        egt.a(egq.e(icoVar, 8.0f), hmlVarC);
                    }
                }
                hmwVar2.ab();
                hmlVarC.n();
                str5 = str4;
            } else {
                hmlVarC.s();
                str5 = str2;
            }
            final boolean z4 = z3;
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dkog
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj2, Object obj3) {
                        hml hmlVar2 = (hml) obj2;
                        ((Integer) obj3).intValue();
                        dkol dkolVar2 = dkolVar;
                        int i8 = i;
                        dkoj.a(dkolVar2, str5, z4, hmlVar2, hpy.a(i8 | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 48;
        str2 = str;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        if ((i3 & 147) == 146) {
            if (i7 == 0) {
            }
            z3 &= z2;
            if (dkolVar != null) {
                hmlVarC.v(-331436754);
                if (str3 == null) {
                }
                hmwVar = (hmw) hmlVarC;
                hmwVar.ab();
                icoVar = ics.e;
                ics icsVarA2 = ien.a(icoVar, fFloatValue);
                ixm ixmVarA2 = edl.a(ecr.c, ibw.j, hmlVarC, 0);
                long jB2 = hmg.b(hmlVarC);
                long j2 = jB2 ^ (jB2 >>> c);
                hxi hxiVarAk2 = hmwVar.ak();
                ics icsVarB2 = icj.b(hmlVarC, icsVarA2);
                fdae fdaeVar2 = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                }
                i5 = (int) j2;
                hsk.b(hmlVarC, ixmVarA2, jbb.e);
                hsk.b(hmlVarC, hxiVarAk2, jbb.d);
                fdatVar = jbb.f;
                if (!hmwVar.z) {
                    Integer numValueOf2 = Integer.valueOf(i5);
                    hmwVar.af(numValueOf2);
                    hmlVarC.h(numValueOf2, fdatVar);
                    hsk.b(hmlVarC, icsVarB2, jbb.c);
                    hmlVarC.v(742889041);
                    if (dkolVar != null) {
                        egt.a(egq.e(icoVar, 8.0f), hmlVarC);
                        if (dkolVar.a != null) {
                            egt.a(egq.e(icoVar, 8.0f), hmlVarC);
                        }
                    }
                    hmwVar.ab();
                    if (dkolVar == null) {
                    }
                    if (dkolVar == null) {
                    }
                    hmlVarC.v(742928580);
                    if (dkobVar != 0) {
                    }
                    hmwVar2.ab();
                    if (dkolVar == null) {
                    }
                    hmlVarC.v(742930254);
                    if (dkodVar != 0) {
                    }
                    hmwVar2.ab();
                    hmlVarC.v(742932977);
                    if (dkolVar != null) {
                        egt.a(egq.e(icoVar, 8.0f), hmlVarC);
                        if (dkolVar.a == null) {
                        }
                    }
                    hmwVar2.ab();
                    hmlVarC.n();
                    str5 = str4;
                }
            }
        }
        final boolean z42 = z3;
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(final dkod dkodVar, final String str, final boolean z, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-358282337);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(dkodVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(str) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            dlkx dlkxVar = new dlkx(str, new dlkv(dkodVar.a, null, null, 30));
            ics icsVarC = ics.e;
            if (!z) {
                icsVarC = dihi.c(icsVarC);
            }
            dlku.c(dlkxVar, icsVarC, false, hmlVarC, 384);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dkof
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    dkod dkodVar2 = dkodVar;
                    int i4 = i;
                    String str2 = str;
                    int iA = hpy.a(i4 | 1);
                    dkoj.b(dkodVar2, str2, z, (hml) obj, iA);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean c(dkol dkolVar) {
        return (dkolVar.a == null && dkolVar.b == null && dkolVar.c == null) ? false : true;
    }
}
