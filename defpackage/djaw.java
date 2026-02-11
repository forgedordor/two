package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djaw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final djgb djgbVar, final ics icsVar, final igr igrVar, hml hmlVar, final int i) {
        int i2;
        igrVar.getClass();
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(1231696797);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(djgbVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.D(igrVar) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            djdm djdmVar = djgbVar.c;
            if (djdmVar != null) {
                hmlVarC.v(1573869558);
                int i4 = i2;
                djcy djcyVar = djgbVar.a;
                djfn djfnVar = djgbVar.b;
                int i5 = djgbVar.g;
                float f = djgbVar.d;
                djga djgaVar = djgbVar.f;
                djhj.b(djcyVar, djfnVar, djdmVar, i5, f, djgaVar.b, djgbVar.e, icsVar, igrVar, djgaVar, hmlVarC, (i4 << 18) & 264241152);
                ((hmw) hmlVarC).ab();
            } else {
                hmlVarC.v(1574298753);
                djii.b(djgbVar.a, djgbVar.b, djgbVar.g, djgbVar.d, icsVar, igrVar, djgbVar.f, hmlVarC, (i2 << 9) & 516096);
                ((hmw) hmlVarC).ab();
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djav
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    djgb djgbVar2 = djgbVar;
                    ics icsVar2 = icsVar;
                    int i6 = i;
                    djaw.a(djgbVar2, icsVar2, igrVar, (hml) obj, hpy.a(i6 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(djcw djcwVar, int i, final float f, boolean z, final fdat fdatVar, hml hmlVar, final int i2, final int i3) {
        djcw djcwVar2;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z2;
        boolean z3;
        hmw hmwVar;
        int i8;
        fdat fdatVar2;
        hml hmlVar2;
        final boolean z4;
        final djcw djcwVar3;
        hpx hpxVarL;
        fdatVar.getClass();
        int i9 = i3 & 1;
        hml hmlVarC = hmlVar.c(-1295760883);
        if (i9 != 0) {
            i4 = i2 | 6;
            djcwVar2 = djcwVar;
        } else if ((i2 & 6) == 0) {
            djcwVar2 = djcwVar;
            i4 = (true != hmlVarC.D(djcwVar2) ? 2 : 4) | i2;
        } else {
            djcwVar2 = djcwVar;
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 == 0) {
            if ((i2 & 48) == 0) {
                if (i == 0) {
                    i5 = -1;
                    i6 = 0;
                } else {
                    i5 = i - 1;
                    i6 = i;
                }
                i4 |= true != hmlVarC.B(i5) ? 16 : 32;
            }
            if ((i3 & 4) == 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                i4 |= true != hmlVarC.A(f) ? 128 : 256;
            }
            i7 = i3 & 8;
            z2 = i7 != 0;
            if (i7 == 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                i4 |= true != hmlVarC.E(z) ? 1024 : 2048;
            }
            if ((i2 & 24576) == 0) {
                i4 |= true != hmlVarC.F(fdatVar) ? 8192 : 16384;
            }
            if ((i4 & 9363) == 9362 || !hmlVarC.I()) {
                djcw djcwVar4 = 1 != i9 ? null : djcwVar2;
                int i11 = i10 == 0 ? i6 : 1;
                z3 = z2 & z;
                hmlVarC.v(314317454);
                ico icoVar = ics.e;
                ics icsVarJ = efy.j(egq.d(icoVar, 1.0f), 0.0f, 0.0f, 8.0f, 0.0f, 11);
                if (z3) {
                    icsVarJ = icsVarJ.a(efy.j(egq.e(icoVar, djbc.a(hmlVarC)), 8.0f, 0.0f, djib.b(hmlVarC), 0.0f, 10));
                }
                hmwVar = (hmw) hmlVarC;
                hmwVar.ab();
                ixm ixmVarA = edl.a(ecr.c, ibw.j, hmlVarC, 0);
                long jB = hmg.b(hmlVarC);
                long j = jB ^ (jB >>> 32);
                hxi hxiVarAk = hmwVar.ak();
                ics icsVarB = icj.b(hmlVarC, icsVarJ);
                fdae fdaeVar = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.z();
                } else {
                    hmlVarC.j(fdaeVar);
                }
                i8 = (int) j;
                hsk.b(hmlVarC, ixmVarA, jbb.e);
                hsk.b(hmlVarC, hxiVarAk, jbb.d);
                fdatVar2 = jbb.f;
                if (!hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i8))) {
                    Integer numValueOf = Integer.valueOf(i8);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar2);
                }
                hsk.b(hmlVarC, icsVarB, jbb.c);
                djcw djcwVar5 = djcwVar4;
                int i12 = i11;
                djco.k(djcwVar5, i12, f, false, hmlVarC, i4 & 1022, 8);
                ics icsVarU = egq.u(egq.d(icoVar, 1.0f), djbc.a(hmlVarC), 0.0f, 2);
                hmlVarC.v(-758010311);
                evm evmVarD = djcwVar5 == null ? evn.d(0.0f, 0.0f, 24.0f, 24.0f, 3) : evn.b(24.0f);
                hmwVar.ab();
                hmlVar2 = hmlVarC;
                gvk.c(icsVarU, evmVarD, djco.l(i12, f, hmlVarC), 0L, 0.0f, 0.0f, null, fdatVar, hmlVar2, 120);
                hmlVarC.n();
                i6 = i12;
                z4 = z3;
                djcwVar3 = djcwVar5;
            } else {
                hmlVarC.s();
                hmlVar2 = hmlVarC;
                djcwVar3 = djcwVar2;
                z4 = z;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                final int i13 = i6;
                hpxVarL.d = new fdat() { // from class: djau
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        djcw djcwVar6 = djcwVar3;
                        int i14 = i13;
                        float f2 = f;
                        boolean z5 = z4;
                        djaw.b(djcwVar6, i14, f2, z5, fdatVar, (hml) obj, hpy.a(i2 | 1), i3);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 48;
        i6 = i;
        if ((i3 & 4) == 0) {
        }
        i7 = i3 & 8;
        if (i7 != 0) {
        }
        if (i7 == 0) {
        }
        if ((i2 & 24576) == 0) {
        }
        if ((i4 & 9363) == 9362) {
            if (1 != i9) {
            }
            if (i10 == 0) {
            }
            z3 = z2 & z;
            hmlVarC.v(314317454);
            ico icoVar2 = ics.e;
            ics icsVarJ2 = efy.j(egq.d(icoVar2, 1.0f), 0.0f, 0.0f, 8.0f, 0.0f, 11);
            if (z3) {
            }
            hmwVar = (hmw) hmlVarC;
            hmwVar.ab();
            ixm ixmVarA2 = edl.a(ecr.c, ibw.j, hmlVarC, 0);
            long jB2 = hmg.b(hmlVarC);
            long j2 = jB2 ^ (jB2 >>> 32);
            hxi hxiVarAk2 = hmwVar.ak();
            ics icsVarB2 = icj.b(hmlVarC, icsVarJ2);
            fdae fdaeVar2 = jbb.a;
            hmlVarC.x();
            if (hmwVar.z) {
            }
            i8 = (int) j2;
            hsk.b(hmlVarC, ixmVarA2, jbb.e);
            hsk.b(hmlVarC, hxiVarAk2, jbb.d);
            fdatVar2 = jbb.f;
            if (!hmwVar.z) {
                Integer numValueOf2 = Integer.valueOf(i8);
                hmwVar.af(numValueOf2);
                hmlVarC.h(numValueOf2, fdatVar2);
                hsk.b(hmlVarC, icsVarB2, jbb.c);
                djcw djcwVar52 = djcwVar4;
                int i122 = i11;
                djco.k(djcwVar52, i122, f, false, hmlVarC, i4 & 1022, 8);
                ics icsVarU2 = egq.u(egq.d(icoVar2, 1.0f), djbc.a(hmlVarC), 0.0f, 2);
                hmlVarC.v(-758010311);
                if (djcwVar52 == null) {
                }
                hmwVar.ab();
                hmlVar2 = hmlVarC;
                gvk.c(icsVarU2, evmVarD, djco.l(i122, f, hmlVarC), 0L, 0.0f, 0.0f, null, fdatVar, hmlVar2, 120);
                hmlVarC.n();
                i6 = i122;
                z4 = z3;
                djcwVar3 = djcwVar52;
            }
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }
}
