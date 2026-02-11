package defpackage;

import androidx.compose.ui.SensitiveNodeElement;
import com.android.vcard.VCardConfig;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlhh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final ics icsVar, final String str, final long j, final float f, final List list, fdae fdaeVar, final boolean z, final dlhm dlhmVar, hml hmlVar, final int i) {
        int i2;
        long j2;
        hml hmlVar2;
        hmw hmwVar;
        ico icoVar;
        fdce fdceVar;
        hml hmlVar3;
        final fdae fdaeVar2 = fdaeVar;
        int i3 = i & 48;
        hml hmlVarC = hmlVar.c(-1985380311);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(str) ? 16 : 32) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            j2 = j;
            i2 |= true != hmlVarC.C(j2) ? 128 : 256;
        } else {
            j2 = j;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.A(f) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i2 |= true != hmlVarC.F(list) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i2 |= true != hmlVarC.F(fdaeVar2) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i2 |= true != hmlVarC.E(z) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i2 |= true != hmlVarC.D(dlhmVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((4793489 & i2) == 4793488 && hmlVarC.I()) {
            hmlVarC.s();
            hmlVar2 = hmlVarC;
        } else {
            fdce fdceVar2 = new fdce();
            ico icoVar2 = ics.e;
            fdce fdceVar3 = fdceVar2;
            ixm ixmVarA = egk.a(ecr.a, ibw.m, hmlVarC, 0);
            int iA = dlgu.a(hmg.b(hmlVarC));
            hmw hmwVar2 = (hmw) hmlVarC;
            hxi hxiVarAk = hmwVar2.ak();
            int i4 = i2;
            ics icsVarB = icj.b(hmlVarC, icoVar2);
            fdae fdaeVar3 = jbb.a;
            hmlVarC.x();
            if (hmwVar2.z) {
                hmlVarC.j(fdaeVar3);
            } else {
                hmlVarC.z();
            }
            hsk.b(hmlVarC, ixmVarA, jbb.e);
            hsk.b(hmlVarC, hxiVarAk, jbb.d);
            fdat fdatVar = jbb.f;
            if (hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(iA))) {
                Integer numValueOf = Integer.valueOf(iA);
                hmwVar2.af(numValueOf);
                hmlVarC.h(numValueOf, fdatVar);
            }
            hsk.b(hmlVarC, icsVarB, jbb.c);
            egp egpVar = egp.a;
            hmlVarC.v(-54561377);
            Iterator it = list.iterator();
            int i5 = 0;
            while (it.hasNext()) {
                int i6 = i4 & 112;
                Object next = it.next();
                int i7 = i5 + 1;
                if (i5 < 0) {
                    fcva.m();
                }
                dlgt dlgtVar = (dlgt) next;
                String str2 = dlgtVar.b;
                Iterator it2 = it;
                if (str2 == null) {
                    hmlVarC.v(-890558057);
                    ics icsVarE = e(icoVar2, i5, ((fcww) list).c);
                    if (z) {
                        icsVarE = icsVarE.a(efy.i(icoVar2, 0.0f, 8.0f, 1));
                    }
                    hmlVarC.v(5004770);
                    Object objS = hmwVar2.S();
                    if (i6 == 32 || objS == hmk.a) {
                        objS = new fdap() { // from class: dlgw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                jto jtoVar = (jto) obj;
                                jtoVar.getClass();
                                String str3 = str;
                                if (str3 != null) {
                                    jtk.k(jtoVar, str3);
                                }
                                return fctx.a;
                            }
                        };
                        hmwVar2.af(objS);
                    }
                    hmwVar2.ab();
                    ics icsVarC = jsh.c(icsVarE, false, (fdap) objS);
                    String str3 = dlgtVar.a;
                    kjm.e(j2);
                    icoVar = icoVar2;
                    fdceVar = fdceVar3;
                    hml hmlVar4 = hmlVarC;
                    hmwVar = hmwVar2;
                    dthx.b(str3, icsVarC, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, new jyq(0L, kjm.d(kjl.b(j2), kjl.a(j2) * 0.85f), null, null, 0L, 0, 0L, 16777213), hmlVar4, 0, 0, 65532);
                    hmlVar3 = hmlVar4;
                    hmwVar.ab();
                } else {
                    hml hmlVar5 = hmlVarC;
                    hmwVar = hmwVar2;
                    icoVar = icoVar2;
                    fdceVar = fdceVar3;
                    hmlVar5.v(-889993981);
                    fdceVar.a = true;
                    boolean zBooleanValue = ((Boolean) hmlVar5.e(dkfh.a)).booleanValue();
                    djsq djsqVar = new djsq(str2, "animated_emoji");
                    ics icsVarE2 = e(icoVar, i5, ((fcww) list).c);
                    if (z) {
                        icsVarE2 = icsVarE2.a(efy.i(icoVar, 0.0f, 8.0f, 1));
                    }
                    ics icsVarB2 = egpVar.b(egq.k(icsVarE2, f), ibw.n);
                    hmlVar5.v(5004770);
                    Object objS2 = hmwVar.S();
                    if (i6 == 32 || objS2 == hmk.a) {
                        objS2 = new fdap() { // from class: dlgx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                jto jtoVar = (jto) obj;
                                jtoVar.getClass();
                                String str4 = str;
                                if (str4 != null) {
                                    jtk.k(jtoVar, str4);
                                }
                                return fctx.a;
                            }
                        };
                        hmwVar.af(objS2);
                    }
                    hmwVar.ab();
                    djsd.b(djsqVar, jsh.c(icsVarB2, false, (fdap) objS2), zBooleanValue ? new qrl() : null, hxe.d(-1798851884, new dlhb(f), hmlVar5), !zBooleanValue, 0, hmlVar5, 3072, 96);
                    hmlVar3 = hmlVar5;
                    if (i5 != r14.c - 1) {
                        egt.a(egq.k(icoVar, 2.0f), hmlVar3);
                    }
                    hmwVar.ab();
                }
                hmwVar2 = hmwVar;
                icoVar2 = icoVar;
                fdceVar3 = fdceVar;
                hmlVarC = hmlVar3;
                i5 = i7;
                it = it2;
                j2 = j;
            }
            hmlVar2 = hmlVarC;
            hmw hmwVar3 = hmwVar2;
            ico icoVar3 = icoVar2;
            fdce fdceVar4 = fdceVar3;
            hmwVar3.ab();
            dkpc dkpcVar = dlhmVar.o;
            hmlVar2.v(-54506479);
            if (dkpcVar != null) {
                hmlVar2.v(-54503300);
                boolean z2 = dlhmVar.k;
                if (z2) {
                    egt.a(egpVar.a(egq.e(icoVar3, 1.0f), 1.0f, true), hmlVar2);
                }
                hmwVar3.ab();
                ics icsVarH = egq.h(egpVar.b(icoVar3, ibw.o), 16.0f);
                if (z2) {
                    icsVarH = icsVarH.a(efs.b(icoVar3, -8.0f, -8.0f));
                }
                if (!z2) {
                    icsVarH = icsVarH.a(efs.c(icoVar3, -8.0f, 0.0f, 2));
                }
                if (diho.a(dlhmVar.i.d, hmlVar2)) {
                    icsVarH = icsVarH.a(dihi.c(icoVar3));
                }
                dkpa.e(dkpcVar, icsVarH, hmlVar2, 0);
            }
            hmwVar3.ab();
            hmlVar2.n();
            fdaeVar2 = fdaeVar;
            hob.g(Boolean.valueOf(fdceVar4.a), new dlhc(fdceVar4, fdaeVar2, null), hmlVar2);
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dlgy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ics icsVar2 = icsVar;
                    String str4 = str;
                    long j3 = j;
                    float f2 = f;
                    List list2 = list;
                    fdae fdaeVar4 = fdaeVar2;
                    boolean z3 = z;
                    dlhh.a(icsVar2, str4, j3, f2, list2, fdaeVar4, z3, dlhmVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final dlhm dlhmVar, ics icsVar, ikp ikpVar, fdat fdatVar, hml hmlVar, final int i, final int i2) {
        int i3;
        ics icsVar2;
        ikp ikpVar2;
        int i4;
        fdat fdatVar2;
        int i5;
        int i6;
        fdat fdatVar3;
        ikp ikpVar3;
        hmw hmwVar;
        Object objS;
        int i7;
        List listD;
        boolean zD;
        Object hplVar;
        int iA;
        fdat fdatVar4;
        evxt evxtVarA;
        List list;
        int i8;
        dlhm dlhmVar2;
        fdat fdatVar5;
        hml hmlVar2;
        final fdat fdatVar6;
        final ikp ikpVar4;
        fdat fdatVar7;
        evxh evxhVarA;
        hpx hpxVarL;
        int i9 = i2 & 1;
        hml hmlVarC = hmlVar.c(1695886559);
        if (i9 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dlhmVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i & 384) != 0) {
                int i11 = 128;
                if ((i2 & 4) == 0) {
                    ikpVar2 = ikpVar;
                    if (hmlVarC.D(ikpVar2)) {
                        i11 = 256;
                    }
                } else {
                    ikpVar2 = ikpVar;
                }
                i3 |= i11;
            } else {
                ikpVar2 = ikpVar;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    fdatVar2 = fdatVar;
                    i3 |= true != hmlVarC.F(fdatVar2) ? 1024 : 2048;
                }
                if ((i3 & 1171) == 1170 && hmlVarC.I()) {
                    hmlVarC.s();
                    ikpVar4 = ikpVar2;
                    hmlVar2 = hmlVarC;
                    fdatVar6 = fdatVar2;
                } else {
                    i5 = i2 & 4;
                    hmlVarC.t();
                    if ((i & 1) != 0 || hmlVarC.G()) {
                        ics icsVar3 = i10 == 0 ? ics.e : icsVar2;
                        if (i5 != 0) {
                            i3 &= -897;
                            ikpVar2 = glz.c(hmlVarC).f;
                        }
                        if (i4 == 0) {
                            i6 = i3;
                            fdatVar3 = dlgs.a;
                            ikpVar3 = ikpVar2;
                            icsVar2 = icsVar3;
                            hmlVarC.l();
                            hmlVarC.v(5004770);
                            hmwVar = (hmw) hmlVarC;
                            objS = hmwVar.S();
                            i7 = i6 & 14;
                            if (i7 != 4 || objS == hmk.a) {
                                objS = new dlhd(dlhmVar, null);
                                hmwVar.af(objS);
                            }
                            hmwVar.ab();
                            hob.g(dlhmVar, (fdat) objS, hmlVarC);
                            fdat fdatVar8 = fdatVar3;
                            dlhv dlhvVarI = dlig.i(dlhmVar, hmlVarC);
                            listD = dlig.d(dlhvVarI, dlhmVar.e, hmlVarC);
                            hmlVarC.v(5004770);
                            zD = hmlVarC.D(listD);
                            Object objS2 = hmwVar.S();
                            if (!zD || objS2 == hmk.a) {
                                hplVar = new hpl(listD.size() <= 1 ? iix.b(listD, 0L, 0L, 14) : new ikt(((ije) fcva.N(listD)).i), hsi.a);
                                hmwVar.af(hplVar);
                            } else {
                                hplVar = objS2;
                            }
                            hox hoxVar = (hox) hplVar;
                            hmwVar.ab();
                            dlhx dlhxVar = dlhmVar.i;
                            boolean z = dlhmVar.r;
                            boolean z2 = dlhxVar.a;
                            ics icsVarD = egq.d(egq.u(egq.x(icsVar2, 0.0f, dkkg.c(0.0f, z2, z, hmlVarC, 1), 1), 40.0f, 0.0f, 2), 1.0f);
                            if (dlhmVar.q) {
                                icsVarD = icsVarD.a(dkl.b(ics.e, (iiy) hoxVar.a(), ikpVar3, 0.0f, 4));
                            }
                            ixm ixmVarA = ecz.a(dlig.e(dlhmVar, dlhmVar.m, hmlVarC), false);
                            iA = dlgu.a(hmg.b(hmlVarC));
                            hxi hxiVarAk = hmwVar.ak();
                            ics icsVarB = icj.b(hmlVarC, icsVarD);
                            fdae fdaeVar = jbb.a;
                            hmlVarC.x();
                            if (hmwVar.z) {
                                hmlVarC.z();
                            } else {
                                hmlVarC.j(fdaeVar);
                            }
                            hsk.b(hmlVarC, ixmVarA, jbb.e);
                            hsk.b(hmlVarC, hxiVarAk, jbb.d);
                            fdatVar4 = jbb.f;
                            if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                                Integer numValueOf = Integer.valueOf(iA);
                                hmwVar.af(numValueOf);
                                hmlVarC.h(numValueOf, fdatVar4);
                            }
                            hsk.b(hmlVarC, icsVarB, jbb.c);
                            evxl evxlVar = dlhmVar.l;
                            edf edfVar = edf.a;
                            evxtVarA = (evxlVar != null || (evxhVarA = evxm.a(evxlVar)) == null) ? null : evxi.a(evxhVarA);
                            int i12 = i6 & 896;
                            hmlVarC.v(-1837666832);
                            if (evxtVarA != null) {
                                dlig.a(edfVar, evxtVarA, ikpVar3, hmlVarC, i12 | 6);
                            }
                            hmwVar.ab();
                            list = dlhmVar.h;
                            if (list == null) {
                                hmlVarC.v(-1132906137);
                                long jC = kjm.c(56);
                                float fEg = ((kio) hmlVarC.e(jmh.e)).eg(jC);
                                int i13 = ((fcww) list).c;
                                hmlVarC.v(-1496945509);
                                int i14 = i13 + i13;
                                float f = i13 * fEg;
                                float fC = dkkg.c(0.0f, z2, z, hmlVarC, 1);
                                hmwVar.ab();
                                if (i14 + 32 + f > fC) {
                                    hmlVarC.v(-1132496937);
                                    c(dlhmVar, dlhvVarI, new kjl(jC), fdatVar8, hmlVarC, i7 | 384 | (i6 & 7168), 0);
                                    fdatVar7 = fdatVar8;
                                    hmwVar.ab();
                                    i8 = i12;
                                } else {
                                    fdatVar7 = fdatVar8;
                                    hmlVarC.v(-1132411408);
                                    ics icsVar4 = icsVar2;
                                    i8 = i12;
                                    a(icsVar4, dlhmVar.d, jC, fEg, list, dlhmVar.j, dlhmVar.k, dlhmVar, hmlVarC, ((i6 >> 3) & 14) | 384 | ((i6 << 21) & 29360128));
                                    icsVar2 = icsVar4;
                                    hmlVarC = hmlVarC;
                                    hmwVar.ab();
                                }
                                hmwVar.ab();
                                dlhmVar2 = dlhmVar;
                                fdatVar5 = fdatVar7;
                            } else {
                                i8 = i12;
                                hmlVarC.v(-1132016034);
                                dlhmVar2 = dlhmVar;
                                fdatVar5 = fdatVar8;
                                c(dlhmVar2, dlhvVarI, null, fdatVar5, hmlVarC, i6 & 7182, 4);
                                hmwVar.ab();
                            }
                            dlig.b(edfVar, dlhmVar2, ikpVar3, hmlVarC, ((i6 << 3) & 112) | 6 | i8);
                            hmlVarC.n();
                            hmlVar2 = hmlVarC;
                            fdatVar6 = fdatVar5;
                            ikpVar4 = ikpVar3;
                        } else {
                            i6 = i3;
                            icsVar2 = icsVar3;
                        }
                    } else {
                        hmlVarC.s();
                        if (i5 != 0) {
                            i3 &= -897;
                        }
                        i6 = i3;
                    }
                    fdatVar3 = fdatVar2;
                    ikpVar3 = ikpVar2;
                    hmlVarC.l();
                    hmlVarC.v(5004770);
                    hmwVar = (hmw) hmlVarC;
                    objS = hmwVar.S();
                    i7 = i6 & 14;
                    if (i7 != 4) {
                        objS = new dlhd(dlhmVar, null);
                        hmwVar.af(objS);
                        hmwVar.ab();
                        hob.g(dlhmVar, (fdat) objS, hmlVarC);
                        fdat fdatVar82 = fdatVar3;
                        dlhv dlhvVarI2 = dlig.i(dlhmVar, hmlVarC);
                        listD = dlig.d(dlhvVarI2, dlhmVar.e, hmlVarC);
                        hmlVarC.v(5004770);
                        zD = hmlVarC.D(listD);
                        Object objS22 = hmwVar.S();
                        if (zD) {
                            hplVar = new hpl(listD.size() <= 1 ? iix.b(listD, 0L, 0L, 14) : new ikt(((ije) fcva.N(listD)).i), hsi.a);
                            hmwVar.af(hplVar);
                            hox hoxVar2 = (hox) hplVar;
                            hmwVar.ab();
                            dlhx dlhxVar2 = dlhmVar.i;
                            boolean z3 = dlhmVar.r;
                            boolean z22 = dlhxVar2.a;
                            ics icsVarD2 = egq.d(egq.u(egq.x(icsVar2, 0.0f, dkkg.c(0.0f, z22, z3, hmlVarC, 1), 1), 40.0f, 0.0f, 2), 1.0f);
                            if (dlhmVar.q) {
                            }
                            ixm ixmVarA2 = ecz.a(dlig.e(dlhmVar, dlhmVar.m, hmlVarC), false);
                            iA = dlgu.a(hmg.b(hmlVarC));
                            hxi hxiVarAk2 = hmwVar.ak();
                            ics icsVarB2 = icj.b(hmlVarC, icsVarD2);
                            fdae fdaeVar2 = jbb.a;
                            hmlVarC.x();
                            if (hmwVar.z) {
                            }
                            hsk.b(hmlVarC, ixmVarA2, jbb.e);
                            hsk.b(hmlVarC, hxiVarAk2, jbb.d);
                            fdatVar4 = jbb.f;
                            if (!hmwVar.z) {
                                Integer numValueOf2 = Integer.valueOf(iA);
                                hmwVar.af(numValueOf2);
                                hmlVarC.h(numValueOf2, fdatVar4);
                                hsk.b(hmlVarC, icsVarB2, jbb.c);
                                evxl evxlVar2 = dlhmVar.l;
                                edf edfVar2 = edf.a;
                                if (evxlVar2 != null) {
                                    int i122 = i6 & 896;
                                    hmlVarC.v(-1837666832);
                                    if (evxtVarA != null) {
                                    }
                                    hmwVar.ab();
                                    list = dlhmVar.h;
                                    if (list == null) {
                                    }
                                    dlig.b(edfVar2, dlhmVar2, ikpVar3, hmlVarC, ((i6 << 3) & 112) | 6 | i8);
                                    hmlVarC.n();
                                    hmlVar2 = hmlVarC;
                                    fdatVar6 = fdatVar5;
                                    ikpVar4 = ikpVar3;
                                }
                            }
                        }
                    }
                }
                final ics icsVar5 = icsVar2;
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dlha
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            dlhm dlhmVar3 = dlhmVar;
                            ics icsVar6 = icsVar5;
                            ikp ikpVar5 = ikpVar4;
                            dlhh.b(dlhmVar3, icsVar6, ikpVar5, fdatVar6, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 3072;
            fdatVar2 = fdatVar;
            if ((i3 & 1171) == 1170) {
                i5 = i2 & 4;
                hmlVarC.t();
                if ((i & 1) != 0) {
                    if (i10 == 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i4 == 0) {
                    }
                }
            }
            final ics icsVar52 = icsVar2;
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        if ((i & 384) != 0) {
        }
        i4 = i2 & 8;
        if (i4 != 0) {
        }
        fdatVar2 = fdatVar;
        if ((i3 & 1171) == 1170) {
        }
        final ics icsVar522 = icsVar2;
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0278  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(dlhm dlhmVar, final dlhv dlhvVar, kjl kjlVar, fdat fdatVar, hml hmlVar, final int i, final int i2) {
        int i3;
        final kjl kjlVar2;
        evxt evxtVarA;
        long jF;
        boolean zD;
        hmw hmwVar;
        Object objS;
        int iA;
        fdat fdatVar2;
        dkpc dkpcVar;
        kjl kjlVar3;
        long j;
        evxl evxlVar;
        ddp ddpVar;
        boolean z;
        boolean z2;
        fdat fdatVar3;
        evxt evxtVar;
        evxp evxpVarB;
        hpx hpxVarL;
        final dlhm dlhmVar2 = dlhmVar;
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(-215102078);
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(dlhmVar2) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.D(dlhvVar) ? 16 : 32;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                kjlVar2 = kjlVar;
                i3 |= true != hmlVarC.D(kjlVar2) ? 128 : 256;
            }
            if ((i & 3072) == 0) {
                i3 |= true != hmlVarC.F(fdatVar) ? 1024 : 2048;
            }
            if ((i3 & 1171) == 1170 || !hmlVarC.I()) {
                evxtVarA = null;
                kjl kjlVar4 = i5 == 0 ? null : kjlVar2;
                boolean z3 = dlhmVar2.e;
                jF = dlig.f(dlhvVar, z3, hmlVarC);
                evxl evxlVar2 = dlhmVar2.l;
                hmlVarC.v(-1633490746);
                zD = hmlVarC.D(evxlVar2) | hmlVarC.C(jF);
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                if (!zD || objS == hmk.a) {
                    objS = dcs.a(jF);
                    hmwVar.af(objS);
                }
                ddp ddpVar2 = (ddp) objS;
                hmwVar.ab();
                ico icoVar = ics.e;
                ixm ixmVarA = edl.a(ecr.c, ibw.j, hmlVarC, 0);
                iA = dlgu.a(hmg.b(hmlVarC));
                hxi hxiVarAk = hmwVar.ak();
                ics icsVarB = icj.b(hmlVarC, icoVar);
                kjl kjlVar5 = kjlVar4;
                fdae fdaeVar = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                fdat fdatVar4 = jbb.e;
                hsk.b(hmlVarC, ixmVarA, fdatVar4);
                fdat fdatVar5 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk, fdatVar5);
                fdatVar2 = jbb.f;
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA))) {
                    Integer numValueOf = Integer.valueOf(iA);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar2);
                }
                fdat fdatVar6 = jbb.c;
                hsk.b(hmlVarC, icsVarB, fdatVar6);
                dkpcVar = dlhmVar2.o;
                edp edpVar = edp.a;
                if (dkpcVar == null) {
                    hmlVarC.v(1779534326);
                    ics icsVarF = efy.f(icoVar, 16.0f, 8.0f, 8.0f, 8.0f);
                    ixm ixmVarA2 = ecz.a(ibw.a, false);
                    int iA2 = dlgu.a(hmg.b(hmlVarC));
                    hxi hxiVarAk2 = hmwVar.ak();
                    ics icsVarB2 = icj.b(hmlVarC, icsVarF);
                    hmlVarC.x();
                    if (hmwVar.z) {
                        hmlVarC.j(fdaeVar);
                    } else {
                        hmlVarC.z();
                    }
                    hsk.b(hmlVarC, ixmVarA2, fdatVar4);
                    hsk.b(hmlVarC, hxiVarAk2, fdatVar5);
                    if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(iA2))) {
                        Integer numValueOf2 = Integer.valueOf(iA2);
                        hmwVar.af(numValueOf2);
                        hmlVarC.h(numValueOf2, fdatVar2);
                    }
                    hsk.b(hmlVarC, icsVarB2, fdatVar6);
                    dlhmVar2 = dlhmVar;
                    d(edf.a, dlhmVar2, kjlVar5, dkpcVar, hmlVarC, ((i3 << 3) & 112) | 6 | (i3 & 896));
                    kjlVar3 = kjlVar5;
                    hmlVarC.n();
                    hmwVar.ab();
                    evxlVar = evxlVar2;
                    ddpVar = ddpVar2;
                    j = jF;
                    z2 = true;
                    z = false;
                } else {
                    kjlVar3 = kjlVar5;
                    int i6 = i3 & 14;
                    if (dlhmVar2.b.isEmpty()) {
                        hmlVarC.v(1779912464);
                        dlig.c(dlhmVar2, ((ije) ddpVar2.d()).i, hmlVarC, i6);
                        hmwVar.ab();
                        z = false;
                        evxlVar = evxlVar2;
                        ddpVar = ddpVar2;
                        j = jF;
                        z2 = true;
                    } else {
                        hmlVarC.v(1780003790);
                        ics icsVarE = efy.e(icoVar, 16.0f, 8.0f);
                        if (dlhmVar2.p) {
                            icsVarE = icsVarE.a(new SensitiveNodeElement());
                        }
                        long j2 = ((ije) ddpVar2.d()).i;
                        ics icsVar = icsVarE;
                        jyq jyqVarG = dlig.g(dlhmVar2, hmlVarC);
                        hmlVarC.v(1118817556);
                        long j3 = z3 ? dlhvVar.f : dlhvVar.c;
                        hmwVar.ab();
                        j = jF;
                        evxlVar = evxlVar2;
                        ddpVar = ddpVar2;
                        z = false;
                        z2 = true;
                        dijr.f(dlhmVar, null, icsVar, j2, jyqVarG, null, j3, null, false, null, null, null, hxe.d(37212807, new dlhf(dlhmVar2, ddpVar2), hmlVarC), hmlVarC, i6, 384, 4002);
                        dlhmVar2 = dlhmVar;
                        hmlVarC = hmlVarC;
                        hmwVar.ab();
                    }
                }
                fdatVar3 = fdatVar;
                cye.f(edpVar, dlhmVar2.c == null ? z2 : z, null, dljt.d(hmlVarC).o, null, null, hxe.d(466686580, new dlhg(fdatVar3), hmlVarC), hmlVarC, 1572870, 26);
                hmlVarC.n();
                if (evxlVar != null && (evxpVarB = evxm.b(evxlVar)) != null) {
                    evxtVarA = evxq.a(evxpVarB);
                }
                evxtVar = evxtVarA;
                if (evxtVar != null) {
                    djod.b(evxtVar, ddpVar, j, hmlVarC, 64);
                }
                kjlVar2 = kjlVar3;
            } else {
                hmlVarC.s();
                fdatVar3 = fdatVar;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                final fdat fdatVar7 = fdatVar3;
                hpxVarL.d = new fdat() { // from class: dlgz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        dlhm dlhmVar3 = dlhmVar2;
                        dlhv dlhvVar2 = dlhvVar;
                        kjl kjlVar6 = kjlVar2;
                        dlhh.c(dlhmVar3, dlhvVar2, kjlVar6, fdatVar7, (hml) obj, hpy.a(i | 1), i2);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i3 |= 384;
        kjlVar2 = kjlVar;
        if ((i & 3072) == 0) {
        }
        if ((i3 & 1171) == 1170) {
            evxtVarA = null;
            if (i5 == 0) {
            }
            boolean z32 = dlhmVar2.e;
            jF = dlig.f(dlhvVar, z32, hmlVarC);
            evxl evxlVar22 = dlhmVar2.l;
            hmlVarC.v(-1633490746);
            zD = hmlVarC.D(evxlVar22) | hmlVarC.C(jF);
            hmwVar = (hmw) hmlVarC;
            objS = hmwVar.S();
            if (!zD) {
                objS = dcs.a(jF);
                hmwVar.af(objS);
                ddp ddpVar22 = (ddp) objS;
                hmwVar.ab();
                ico icoVar2 = ics.e;
                ixm ixmVarA3 = edl.a(ecr.c, ibw.j, hmlVarC, 0);
                iA = dlgu.a(hmg.b(hmlVarC));
                hxi hxiVarAk3 = hmwVar.ak();
                ics icsVarB3 = icj.b(hmlVarC, icoVar2);
                kjl kjlVar52 = kjlVar4;
                fdae fdaeVar2 = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                }
                fdat fdatVar42 = jbb.e;
                hsk.b(hmlVarC, ixmVarA3, fdatVar42);
                fdat fdatVar52 = jbb.d;
                hsk.b(hmlVarC, hxiVarAk3, fdatVar52);
                fdatVar2 = jbb.f;
                if (!hmwVar.z) {
                    Integer numValueOf3 = Integer.valueOf(iA);
                    hmwVar.af(numValueOf3);
                    hmlVarC.h(numValueOf3, fdatVar2);
                    fdat fdatVar62 = jbb.c;
                    hsk.b(hmlVarC, icsVarB3, fdatVar62);
                    dkpcVar = dlhmVar2.o;
                    edp edpVar2 = edp.a;
                    if (dkpcVar == null) {
                    }
                    fdatVar3 = fdatVar;
                    cye.f(edpVar2, dlhmVar2.c == null ? z2 : z, null, dljt.d(hmlVarC).o, null, null, hxe.d(466686580, new dlhg(fdatVar3), hmlVarC), hmlVarC, 1572870, 26);
                    hmlVarC.n();
                    if (evxlVar != null) {
                        evxtVarA = evxq.a(evxpVarB);
                    }
                    evxtVar = evxtVarA;
                    if (evxtVar != null) {
                    }
                    kjlVar2 = kjlVar3;
                }
            }
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: jyk.b(jyk, juo, jyq, int, boolean, int, long, kji, kio, kbi, int):jyi */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0225  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(final ede edeVar, final dlhm dlhmVar, final kjl kjlVar, final dkpc dkpcVar, hml hmlVar, final int i) {
        int i2;
        jyq jyqVarG;
        boolean z;
        boolean z2;
        float f;
        boolean z3;
        jyi jyiVarB;
        jyk jykVar;
        float f2;
        boolean z4;
        icc iccVar;
        boolean z5;
        String str;
        jyq jyqVarG2;
        Object objB;
        hml hmlVarC = hmlVar.c(-983015810);
        if ((i & 6) == 0) {
            i2 = (true != hmlVarC.D(edeVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(dlhmVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(kjlVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i2 |= true != hmlVarC.D(dkpcVar) ? 1024 : 2048;
        }
        if ((i2 & 1171) == 1170 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            boolean zBooleanValue = ((Boolean) dljt.b(hmlVarC).i.invoke()).booleanValue();
            jyk jykVarA = jyl.a(hmlVarC);
            boolean z6 = dlhmVar.g;
            if (!z6 || kjlVar == null) {
                hmlVarC.v(-1936509277);
                jyqVarG = dlig.g(dlhmVar, hmlVarC);
                ((hmw) hmlVarC).ab();
            } else {
                hmlVarC.v(-1936651753);
                jyq jyqVarG3 = dlig.g(dlhmVar, hmlVarC);
                long j = kjlVar.b;
                jyqVarG = jyq.y(jyqVarG3, 0L, j, null, null, null, null, 0L, null, 0, 0, kjm.b(kjl.a(j) + 16.0f), null, null, 0, 16646141);
                ((hmw) hmlVarC).ab();
            }
            jyq jyqVar = jyqVarG;
            dlhx dlhxVar = dlhmVar.i;
            boolean z7 = dlhmVar.r;
            boolean z8 = dlhxVar.a;
            float fC = dkkg.c(0.0f, z8, z7, hmlVarC, 1) - 16.0f;
            hpt hptVar = jmh.e;
            kio kioVar = (kio) hmlVarC.e(hptVar);
            boolean z9 = dlhxVar.c;
            float f3 = fC - 8.0f;
            if (z9) {
                hmlVarC.v(-1936054724);
                jyq jyqVarG4 = dlig.g(dlhmVar, hmlVarC);
                String str2 = dlhmVar.a;
                z = z6;
                hmlVarC.v(-1224400529);
                boolean zD = hmlVarC.D(jyqVarG4) | hmlVarC.D(str2) | hmlVarC.D(kioVar) | hmlVarC.A(f3);
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                z2 = z8;
                if (zD || objS == hmk.a) {
                    juo juoVar = new juo(fdgn.E(str2, '\n', str2));
                    f = f3;
                    z3 = z9;
                    objB = jyk.b(jykVarA, juoVar, jyqVar, 0, false, 0, zBooleanValue ? kim.k(0, fdcu.b(kioVar.en(f3)), 0, 13) : kim.k(0, (int) kioVar.en(f3), 0, 13), null, null, null, 1980);
                    hmwVar.af(objB);
                } else {
                    objB = objS;
                    f = f3;
                    z3 = z9;
                }
                jyiVarB = (jyi) objB;
                hmwVar.ab();
                hmwVar.ab();
                jykVar = jykVarA;
            } else {
                z = z6;
                z2 = z8;
                f = f3;
                z3 = z9;
                hmlVarC.v(-1935541891);
                jyiVarB = jyk.b(jykVarA, new juo(dlhmVar.a), jyqVar, 0, false, 0, kim.k(0, (int) ((kio) hmlVarC.e(hptVar)).en(f), 0, 13), null, null, null, 1980);
                jykVar = jykVarA;
                ((hmw) hmlVarC).ab();
            }
            jyi jyiVar = jyiVarB;
            hmlVarC.v(214666598);
            jvc jvcVar = jyiVar.b;
            if (jvcVar.f != 1 || Float.compare(jvcVar.d(0) + 16.0f + 6.0f + 6.0f, f) >= 0) {
                hmlVarC.v(-1934984387);
                if (z) {
                    f2 = f;
                } else {
                    f2 = f;
                    if (Float.compare(((kio) hmlVarC.e(hptVar)).eg(dlig.g(dlhmVar, hmlVarC).i()), 32.0f) <= 0) {
                        z4 = false;
                    }
                    ((hmw) hmlVarC).ab();
                    iccVar = !z4 ? ibw.o : ibw.n;
                }
                z4 = true;
                ((hmw) hmlVarC).ab();
                iccVar = !z4 ? ibw.o : ibw.n;
            } else {
                iccVar = ibw.n;
                f2 = f;
            }
            hmw hmwVar2 = (hmw) hmlVarC;
            hmwVar2.ab();
            String str3 = dlhmVar.a;
            int i3 = dkpcVar.c;
            boolean z10 = dlhmVar.p;
            ics sensitiveNodeElement = ics.e;
            if (z10) {
                sensitiveNodeElement = new SensitiveNodeElement();
            }
            String str4 = dlhmVar.d;
            ics icsVarA = joj.a(sensitiveNodeElement, "message_text");
            long jF = dlig.f(dlig.i(dlhmVar, hmlVarC), dlhmVar.e, hmlVarC);
            if (!z || kjlVar == null) {
                z5 = z3;
                str = str3;
                hmlVarC.v(-1934178945);
                jyqVarG2 = dlig.g(dlhmVar, hmlVarC);
                hmwVar2.ab();
            } else {
                hmlVarC.v(-1934329233);
                jyq jyqVarG5 = dlig.g(dlhmVar, hmlVarC);
                z5 = z3;
                str = str3;
                long j2 = kjlVar.b;
                jyqVarG2 = jyq.y(jyqVarG5, 0L, j2, null, null, null, null, 0L, null, 0, 0, kjm.b(kjl.a(j2) + 16.0f), null, null, 0, 16646141);
                hmwVar2.ab();
            }
            dlgq.e(str, str4, dkom.a(i3), f2, icsVarA, jF, jyqVarG2, jykVar, jyiVar, (dlig.h(dlhmVar.n, dlhmVar.c, z2, dlhxVar.b, z7, hmlVarC, 0) - 16.0f) - 8.0f, z ? 0.0f : 6.0f, iccVar, dlhmVar.b, z5, dlhxVar.d, hxe.d(1462572379, new dlhe(dkpcVar, edeVar, dlhmVar), hmlVarC), hmlVarC, 1073741824, 12582912, 4096);
            hmlVarC = hmlVarC;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dlgv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ede edeVar2 = edeVar;
                    dlhm dlhmVar2 = dlhmVar;
                    kjl kjlVar2 = kjlVar;
                    dlhh.d(edeVar2, dlhmVar2, kjlVar2, dkpcVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final ics e(ics icsVar, int i, int i2) {
        return i2 == 1 ? efy.j(icsVar, 16.0f, 0.0f, 16.0f, 0.0f, 10) : i == 0 ? efy.j(icsVar, 16.0f, 0.0f, 0.0f, 0.0f, 14) : i == i2 + (-1) ? efy.j(icsVar, 0.0f, 0.0f, 16.0f, 0.0f, 11) : icsVar;
    }
}
