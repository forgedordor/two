package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djbb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final djgb djgbVar, final ics icsVar, final igr igrVar, hml hmlVar, final int i) {
        int i2;
        igrVar.getClass();
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-710451877);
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
                hmlVarC.v(527166840);
                int i4 = i2;
                djcy djcyVar = djgbVar.a;
                djfn djfnVar = djgbVar.b;
                int i5 = djgbVar.g;
                float f = djgbVar.d;
                djga djgaVar = djgbVar.f;
                djhx.f(djcyVar, djfnVar, djdmVar, i5, f, djgaVar.b, icsVar, igrVar, djgbVar.e, djgaVar, hmlVarC, (i4 << 15) & 33030144);
                ((hmw) hmlVarC).ab();
            } else {
                hmlVarC.v(527594795);
                djir.c(djgbVar.a, djgbVar.g, djgbVar.d, icsVar, igrVar, djgbVar.f, hmlVarC, (i2 << 6) & 64512);
                ((hmw) hmlVarC).ab();
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djaz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    djgb djgbVar2 = djgbVar;
                    ics icsVar2 = icsVar;
                    int i6 = i;
                    djbb.a(djgbVar2, icsVar2, igrVar, (hml) obj, hpy.a(i6 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final ego egoVar, final int i, final float f, djdy djdyVar, final fdat fdatVar, hml hmlVar, final int i2, final int i3) {
        int i4;
        djdy djdyVar2;
        Object objS;
        Object obj;
        Object objS2;
        hml hmlVar2;
        final djdy djdyVar3;
        hpx hpxVarL;
        fdatVar.getClass();
        int i5 = i2 & 6;
        hml hmlVarC = hmlVar.c(-215470297);
        if (i5 == 0) {
            i4 = (true != hmlVarC.D(egoVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        if ((i3 & 1) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.B(i + (-1)) ? 16 : 32;
        }
        if ((i3 & 2) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= true != hmlVarC.A(f) ? 128 : 256;
        }
        int i6 = i3 & 4;
        if (i6 == 0) {
            if ((i2 & 3072) == 0) {
                djdyVar2 = djdyVar;
                i4 |= true != hmlVarC.D(djdyVar2) ? 1024 : 2048;
            }
            if ((i2 & 24576) == 0) {
                i4 |= true != hmlVarC.F(fdatVar) ? 8192 : 16384;
            }
            if ((i4 & 9363) == 9362 || !hmlVarC.I()) {
                djdy djdyVar4 = i6 == 0 ? null : djdyVar2;
                hmlVarC.v(1849434622);
                hmw hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                obj = hmk.a;
                if (objS == obj) {
                    hpl hplVar = new hpl(null, hsi.a);
                    hmwVar.af(hplVar);
                    objS = hplVar;
                }
                final hox hoxVar = (hox) objS;
                hmwVar.ab();
                ics icsVarA = egoVar.a(ics.e, 1.0f, true);
                hmlVarC.v(5004770);
                objS2 = hmwVar.S();
                if (objS2 == obj) {
                    objS2 = new fdap() { // from class: djax
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            ivy ivyVar = (ivy) obj2;
                            ivyVar.getClass();
                            hoxVar.b(Integer.valueOf((int) (ivyVar.g() >> 32)));
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS2);
                }
                hmwVar.ab();
                hmlVar2 = hmlVarC;
                gvk.c(ixy.a(icsVarA, (fdap) objS2), evn.b(true == ((Boolean) dljt.b(hmlVarC).j.invoke()).booleanValue() ? 24.0f : 30.0f), djco.l(i, f, hmlVarC), 0L, 0.0f, 0.0f, null, hxe.d(1232068098, new djba(djdyVar4, fdatVar, hoxVar), hmlVarC), hmlVar2, 120);
                djdyVar3 = djdyVar4;
            } else {
                hmlVarC.s();
                hmlVar2 = hmlVarC;
                djdyVar3 = djdyVar2;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: djay
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj2, Object obj3) {
                        ((Integer) obj3).intValue();
                        ego egoVar2 = egoVar;
                        int i7 = i;
                        float f2 = f;
                        djdy djdyVar5 = djdyVar3;
                        djbb.b(egoVar2, i7, f2, djdyVar5, fdatVar, (hml) obj2, hpy.a(i2 | 1), i3);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 3072;
        djdyVar2 = djdyVar;
        if ((i2 & 24576) == 0) {
        }
        if ((i4 & 9363) == 9362) {
            if (i6 == 0) {
            }
            hmlVarC.v(1849434622);
            hmw hmwVar2 = (hmw) hmlVarC;
            objS = hmwVar2.S();
            obj = hmk.a;
            if (objS == obj) {
            }
            final hox hoxVar2 = (hox) objS;
            hmwVar2.ab();
            ics icsVarA2 = egoVar.a(ics.e, 1.0f, true);
            hmlVarC.v(5004770);
            objS2 = hmwVar2.S();
            if (objS2 == obj) {
            }
            hmwVar2.ab();
            hmlVar2 = hmlVarC;
            gvk.c(ixy.a(icsVarA2, (fdap) objS2), evn.b(true == ((Boolean) dljt.b(hmlVarC).j.invoke()).booleanValue() ? 24.0f : 30.0f), djco.l(i, f, hmlVarC), 0L, 0.0f, 0.0f, null, hxe.d(1232068098, new djba(djdyVar4, fdatVar, hoxVar2), hmlVarC), hmlVar2, 120);
            djdyVar3 = djdyVar4;
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }
}
