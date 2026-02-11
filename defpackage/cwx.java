package defpackage;

import defpackage.cxf;
import defpackage.cxg;
import defpackage.dhc;
import defpackage.fdbq;
import defpackage.hsf;
import defpackage.icr;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cwx {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(Object obj, ics icsVar, fdap fdapVar, iby ibyVar, String str, fdap fdapVar2, fdav fdavVar, hml hmlVar, int i, int i2) {
        int i3;
        ics icsVar2;
        int i4;
        fdap fdapVar3;
        int i5;
        iby ibyVar2;
        int i6;
        int i7;
        fdav fdavVar2;
        String str2;
        ics icsVar3;
        fdap fdapVar4;
        iby ibyVar3;
        fdap fdapVar5;
        hpx hpxVarL;
        int i8;
        ics icsVar4;
        fdap fdapVar6;
        int i9 = i2 & 1;
        hml hmlVarC = hmlVar.c(1501828832);
        if (i9 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != ((i & 8) == 0 ? hmlVarC.D(obj) : hmlVarC.F(obj)) ? 2 : 4) | i;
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
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    fdapVar3 = fdapVar;
                    i3 |= true != hmlVarC.F(fdapVar3) ? 128 : 256;
                }
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= 3072;
                } else {
                    if ((i & 3072) == 0) {
                        ibyVar2 = ibyVar;
                        i3 |= true != hmlVarC.D(ibyVar2) ? 1024 : 2048;
                    }
                    i6 = i2 & 16;
                    if (i6 != 0) {
                        if ((i & 24576) == 0) {
                            i3 |= true != hmlVarC.D(str) ? 8192 : 16384;
                        }
                        i7 = i3 | 196608;
                        if ((1572864 & i) == 0) {
                            fdavVar2 = fdavVar;
                            i7 |= true != hmlVarC.F(fdavVar2) ? 524288 : 1048576;
                        } else {
                            fdavVar2 = fdavVar;
                        }
                        if (hmlVarC.J((599187 & i7) != 599186, i7 & 1)) {
                            if (i10 != 0) {
                                icsVar4 = ics.e;
                                i8 = i6;
                            } else {
                                i8 = i6;
                                icsVar4 = icsVar2;
                            }
                            if (i4 != 0) {
                                hmw hmwVar = (hmw) hmlVarC;
                                Object objS = hmwVar.S();
                                if (objS == hmk.a) {
                                    objS = cwk.a;
                                    hmwVar.af(objS);
                                }
                                fdapVar6 = (fdap) objS;
                            } else {
                                fdapVar6 = fdapVar3;
                            }
                            iby ibyVar4 = i5 != 0 ? ibw.a : ibyVar2;
                            String str3 = i8 != 0 ? "AnimatedContent" : str;
                            hmw hmwVar2 = (hmw) hmlVarC;
                            Object objS2 = hmwVar2.S();
                            if (objS2 == hmk.a) {
                                objS2 = cwl.a;
                                hmwVar2.af(objS2);
                            }
                            fdap fdapVar7 = (fdap) objS2;
                            int i11 = i7 >> 3;
                            b(dhy.d(obj, str3, hmlVarC, ((i7 >> 9) & 112) | (i7 & 14), 0), icsVar4, fdapVar6, ibyVar4, fdapVar7, fdavVar2, hmlVarC, (i7 & 8176) | (57344 & i11) | (i11 & 458752));
                            str2 = str3;
                            icsVar3 = icsVar4;
                            fdapVar4 = fdapVar6;
                            ibyVar3 = ibyVar4;
                            fdapVar5 = fdapVar7;
                        } else {
                            hmlVarC.s();
                            str2 = str;
                            icsVar3 = icsVar2;
                            fdapVar4 = fdapVar3;
                            ibyVar3 = ibyVar2;
                            fdapVar5 = fdapVar2;
                        }
                        hpxVarL = hmlVarC.L();
                        if (hpxVarL != null) {
                            hpxVarL.d = new cwm(obj, icsVar3, fdapVar4, ibyVar3, str2, fdapVar5, fdavVar, i, i2);
                            return;
                        }
                        return;
                    }
                    i3 |= 24576;
                    i7 = i3 | 196608;
                    if ((1572864 & i) == 0) {
                    }
                    if (hmlVarC.J((599187 & i7) != 599186, i7 & 1)) {
                    }
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL != null) {
                    }
                }
                ibyVar2 = ibyVar;
                i6 = i2 & 16;
                if (i6 != 0) {
                }
                i7 = i3 | 196608;
                if ((1572864 & i) == 0) {
                }
                if (hmlVarC.J((599187 & i7) != 599186, i7 & 1)) {
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                }
            }
            fdapVar3 = fdapVar;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            ibyVar2 = ibyVar;
            i6 = i2 & 16;
            if (i6 != 0) {
            }
            i7 = i3 | 196608;
            if ((1572864 & i) == 0) {
            }
            if (hmlVarC.J((599187 & i7) != 599186, i7 & 1)) {
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        fdapVar3 = fdapVar;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        ibyVar2 = ibyVar;
        i6 = i2 & 16;
        if (i6 != 0) {
        }
        i7 = i3 | 196608;
        if ((1572864 & i) == 0) {
        }
        if (hmlVarC.J((599187 & i7) != 599186, i7 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(dhk dhkVar, ics icsVar, fdap fdapVar, iby ibyVar, fdap fdapVar2, fdav fdavVar, hml hmlVar, int i) {
        ics icsVar2;
        final dhc dhcVarG;
        dhk dhkVar2 = dhkVar;
        int i2 = i & 6;
        hml hmlVarC = hmlVar.c(511725103);
        int i3 = i2 == 0 ? (true != hmlVarC.D(dhkVar2) ? 2 : 4) | i : i;
        if ((i & 48) == 0) {
            i3 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i3 |= true != hmlVarC.F(fdapVar) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i3 |= true != hmlVarC.D(ibyVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i3 |= true != hmlVarC.F(fdapVar2) ? 8192 : 16384;
        }
        fdav fdavVar2 = fdavVar;
        if ((196608 & i) == 0) {
            i3 |= true != hmlVarC.F(fdavVar2) ? 65536 : 131072;
        }
        if (hmlVarC.J((74899 & i3) != 74898, i3 & 1)) {
            int i4 = i3 & 14;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (i4 == 4 || objS == hmk.a) {
                objS = new cxg(dhkVar2, ibyVar);
                hmwVar.af(objS);
            }
            final cxg cxgVar = (cxg) objS;
            Object objS2 = hmwVar.S();
            if (i4 != 4) {
                Object obj = objS2;
                if (objS2 == hmk.a) {
                    Object[] objArr = {dhkVar2.e()};
                    iac iacVar = new iac();
                    iacVar.addAll(fcur.M(objArr));
                    hmwVar.af(iacVar);
                    obj = iacVar;
                }
                iac iacVar2 = (iac) obj;
                Object objS3 = hmwVar.S();
                if (i4 == 4 || objS3 == hmk.a) {
                    long[] jArr = cvp.a;
                    objS3 = new cuz((byte[]) null);
                    hmwVar.af(objS3);
                }
                cuz cuzVar = (cuz) objS3;
                if (!iacVar2.contains(dhkVar2.e())) {
                    iacVar2.clear();
                    iacVar2.add(dhkVar2.e());
                }
                if (fdbq.f(dhkVar2.e(), dhkVar2.f())) {
                    if (iacVar2.a() != 1 || !fdbq.f(iacVar2.get(0), dhkVar2.e())) {
                        iacVar2.clear();
                        iacVar2.add(dhkVar2.e());
                    }
                    if (cuzVar.e != 1 || cuzVar.h(dhkVar2.e())) {
                        cuzVar.d();
                    }
                    cxgVar.b = ibyVar;
                }
                if (!fdbq.f(dhkVar2.e(), dhkVar2.f()) && !iacVar2.contains(dhkVar2.f())) {
                    iaq iaqVar = new iaq(iacVar2, 0);
                    int i5 = 0;
                    while (true) {
                        if (!iaqVar.hasNext()) {
                            i5 = -1;
                            break;
                        } else if (fdbq.f(fdapVar2.invoke(iaqVar.next()), fdapVar2.invoke(dhkVar2.f()))) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                    if (i5 == -1) {
                        iacVar2.add(dhkVar2.f());
                    } else {
                        iacVar2.set(i5, dhkVar2.f());
                    }
                }
                if (cuzVar.h(dhkVar2.f()) && cuzVar.h(dhkVar2.e())) {
                    hmlVarC.v(1969052083);
                    hmwVar.ab();
                } else {
                    hmlVarC.v(1966467954);
                    cuzVar.d();
                    int iA = iacVar2.a();
                    int i6 = 0;
                    while (i6 < iA) {
                        Object obj2 = iacVar2.get(i6);
                        cuzVar.e(obj2, hxe.d(-23915175, new cwu(dhkVar2, obj2, fdapVar, cxgVar, iacVar2, fdavVar2), hmlVarC));
                        i6++;
                        dhkVar2 = dhkVar;
                        fdavVar2 = fdavVar;
                    }
                    hmwVar.ab();
                }
                boolean zD = hmlVarC.D(dhkVar.d()) | hmlVarC.D(cxgVar);
                Object objS4 = hmwVar.S();
                if (zD || objS4 == hmk.a) {
                    objS4 = (cyt) fdapVar.invoke(cxgVar);
                    hmwVar.af(objS4);
                }
                cyt cytVar = (cyt) objS4;
                boolean zD2 = hmlVarC.D(cxgVar);
                Object objS5 = hmwVar.S();
                if (zD2 || objS5 == hmk.a) {
                    hpl hplVar = new hpl(false, hsi.a);
                    hmwVar.af(hplVar);
                    objS5 = hplVar;
                }
                hox hoxVar = (hox) objS5;
                final hsf hsfVarA = hsc.a(cytVar.d, hmlVarC);
                dhk dhkVar3 = cxgVar.a;
                if (fdbq.f(dhkVar3.e(), dhkVar3.f())) {
                    cxg.c(hoxVar, false);
                } else if (hsfVarA.a() != null) {
                    cxg.c(hoxVar, true);
                }
                if (((Boolean) hoxVar.a()).booleanValue()) {
                    hmlVarC.v(1353180665);
                    dhcVarG = dhy.g(dhkVar3, diu.h, hmlVarC, 0);
                    boolean zD3 = hmlVarC.D(dhcVarG);
                    Object objS6 = hmwVar.S();
                    if (zD3 || objS6 == hmk.a) {
                        dcx dcxVar = (dcx) hsfVarA.a();
                        objS6 = (dcxVar == null || dcxVar.a) ? iex.b(ics.e) : ics.e;
                        hmwVar.af(objS6);
                    }
                    icsVar2 = (ics) objS6;
                    hmwVar.ab();
                } else {
                    hmlVarC.v(1353446707);
                    hmwVar.ab();
                    icsVar2 = ics.e;
                    dhcVarG = null;
                }
                ics icsVarA = icsVar.a(icsVar2.a(new jdy<cxf<S>>(dhcVarG, hsfVarA, cxgVar) { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifierElement
                    private final dhc a;
                    private final hsf b;
                    private final cxg c;

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    {
                        this.a = dhcVarG;
                        this.b = hsfVarA;
                        this.c = cxgVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.jdy
                    public final /* bridge */ /* synthetic */ icr d() {
                        return new cxf(this.a, this.b, this.c);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.jdy
                    public final /* bridge */ /* synthetic */ void e(icr icrVar) {
                        cxf cxfVar = (cxf) icrVar;
                        cxfVar.a = this.a;
                        cxfVar.b = this.b;
                        cxfVar.c = this.c;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final boolean equals(Object obj3) {
                        if (!(obj3 instanceof AnimatedContentTransitionScopeImpl$SizeModifierElement)) {
                            return false;
                        }
                        AnimatedContentTransitionScopeImpl$SizeModifierElement animatedContentTransitionScopeImpl$SizeModifierElement = (AnimatedContentTransitionScopeImpl$SizeModifierElement) obj3;
                        return fdbq.f(animatedContentTransitionScopeImpl$SizeModifierElement.a, this.a) && fdbq.f(animatedContentTransitionScopeImpl$SizeModifierElement.b, this.b);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final int hashCode() {
                        int iHashCode = this.c.hashCode() * 31;
                        dhc dhcVar = this.a;
                        return ((iHashCode + (dhcVar != null ? dhcVar.hashCode() : 0)) * 31) + this.b.hashCode();
                    }
                }));
                Object objS7 = hmwVar.S();
                if (objS7 == hmk.a) {
                    objS7 = new cwz(cxgVar);
                    hmwVar.af(objS7);
                }
                cwz cwzVar = (cwz) objS7;
                long jB = hmg.b(hmlVarC);
                long j = jB ^ (jB >>> 32);
                hxi hxiVarAk = hmwVar.ak();
                ics icsVarB = icj.b(hmlVarC, icsVarA);
                fdae fdaeVar = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.j(fdaeVar);
                } else {
                    hmlVarC.z();
                }
                int i7 = (int) j;
                hsk.b(hmlVarC, cwzVar, jbb.e);
                hsk.b(hmlVarC, hxiVarAk, jbb.d);
                fdat fdatVar = jbb.f;
                if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i7))) {
                    Integer numValueOf = Integer.valueOf(i7);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar);
                }
                hsk.b(hmlVarC, icsVarB, jbb.c);
                hmlVarC.v(-860173498);
                int iA2 = iacVar2.a();
                for (int i8 = 0; i8 < iA2; i8++) {
                    Object obj3 = iacVar2.get(i8);
                    hmlVarC.u(-2026002954, fdapVar2.invoke(obj3));
                    fdat fdatVar2 = (fdat) cuzVar.f(obj3);
                    if (fdatVar2 == null) {
                        hmlVarC.v(1618454323);
                        hmwVar.ab();
                    } else {
                        hmlVarC.v(-2026001778);
                        fdatVar2.a(hmlVarC, 0);
                        hmwVar.ab();
                    }
                    hmwVar.ab();
                }
                hmwVar.ab();
                hmlVarC.n();
            }
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new cwv(dhkVar, icsVar, fdapVar, ibyVar, fdapVar2, fdavVar, i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ dcx c(fdat fdatVar, int i) {
        if ((i & 2) != 0) {
            fdatVar = cww.a;
        }
        return new dcx(1 == (i & 1), fdatVar);
    }
}
