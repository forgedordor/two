package defpackage;

import androidx.car.app.model.Alert;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class djsd {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean a(hox hoxVar) {
        return ((Boolean) hoxVar.a()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final djsq djsqVar, ics icsVar, qrn qrnVar, fdat fdatVar, boolean z, int i, hml hmlVar, final int i2, final int i3) {
        int i4;
        ics icsVar2;
        int i5;
        int i6;
        fdat fdatVar2;
        int i7;
        boolean z2;
        int i8;
        int i9;
        int i10;
        final int i11;
        hmw hmwVar;
        Object objS;
        Object obj;
        cqwi cqwiVar;
        int i12;
        Object objS2;
        qrn qrnVar2;
        final boolean z3;
        final qrn qrnVar3;
        final ics icsVar3;
        hpx hpxVarL;
        int i13 = i3 & 1;
        hml hmlVarC = hmlVar.c(-1513855109);
        if (i13 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (true != hmlVarC.D(djsqVar) ? 2 : 4) | i2;
        } else {
            i4 = i2;
        }
        int i14 = i3 & 2;
        if (i14 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                icsVar2 = icsVar;
                i4 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                i4 |= true != ((i2 & 512) == 0 ? hmlVarC.D(qrnVar) : hmlVarC.F(qrnVar)) ? 128 : 256;
            }
            i6 = i3 & 8;
            if (i6 != 0) {
                if ((i2 & 3072) == 0) {
                    fdatVar2 = fdatVar;
                    i4 |= true != hmlVarC.F(fdatVar2) ? 1024 : 2048;
                }
                i7 = i3 & 16;
                z2 = i7 == 0;
                if (i7 != 0) {
                    i4 |= 24576;
                } else if ((i2 & 24576) == 0) {
                    i4 |= true != hmlVarC.E(z) ? 8192 : 16384;
                }
                i8 = i3 & 32;
                if (i8 != 0) {
                    i4 |= 196608;
                    i9 = i;
                } else {
                    i9 = i;
                    if ((i2 & 196608) == 0) {
                        i4 |= true != hmlVarC.B(i9) ? 65536 : 131072;
                    }
                }
                if ((i3 & 64) != 0) {
                    i10 = i4 | 1572864;
                } else {
                    if ((i2 & 1572864) == 0) {
                        i4 |= true != hmlVarC.E(false) ? 524288 : 1048576;
                    }
                    i10 = i4;
                }
                if ((i10 & 599187) == 599186 && hmlVarC.I()) {
                    hmlVarC.s();
                    qrnVar3 = qrnVar;
                    z3 = z;
                    i11 = i9;
                    icsVar3 = icsVar2;
                } else {
                    if (i14 != 0) {
                        icsVar2 = ics.e;
                    }
                    qrn qrnVar4 = i5 == 0 ? null : qrnVar;
                    if (i6 != 0) {
                        fdatVar2 = null;
                    }
                    boolean z4 = z | (!z2);
                    if (i8 != 0) {
                        i9 = Alert.DURATION_SHOW_INDEFINITELY;
                    }
                    i11 = i9;
                    hmlVarC.v(1849434622);
                    hmwVar = (hmw) hmlVarC;
                    objS = hmwVar.S();
                    obj = hmk.a;
                    if (objS == obj) {
                        hpl hplVar = new hpl(true, hsi.a);
                        hmwVar.af(hplVar);
                        objS = hplVar;
                    }
                    hox hoxVar = (hox) objS;
                    hmwVar.ab();
                    cqwiVar = (cqwi) hmlVarC.e(djrx.a);
                    hmlVarC.v(5004770);
                    i12 = i10 & 14;
                    objS2 = hmwVar.S();
                    if (i12 != 4 || objS2 == obj) {
                        hpl hplVar2 = new hpl(null, hsi.a);
                        cqwiVar.b.g().a(qnm.class).k(djsqVar).w(new djsc(hplVar2));
                        hmwVar.af(hplVar2);
                        objS2 = hplVar2;
                    }
                    hox hoxVar2 = (hox) objS2;
                    hmwVar.ab();
                    ics icsVar4 = icsVar2;
                    qrnVar2 = qrnVar4;
                    c(hoxVar2.a() == null, hxe.d(507772367, new djsa(icsVar4, qrnVar2, z4, djsqVar, hoxVar2, i11, hoxVar), hmlVarC), fdatVar2, hmlVarC, ((i10 >> 3) & 896) | 48);
                    if (qrnVar2 != null) {
                        Boolean boolValueOf = Boolean.valueOf(a(hoxVar));
                        Boolean boolValueOf2 = Boolean.valueOf(z4);
                        hmlVarC.v(-1633490746);
                        int i15 = i10 & 57344;
                        Object objS3 = hmwVar.S();
                        if (i15 == 16384 || objS3 == obj) {
                            objS3 = new djsb(z4, hoxVar, null);
                            hmwVar.af(objS3);
                        }
                        hmwVar.ab();
                        hob.f(boolValueOf, boolValueOf2, (fdat) objS3, hmlVarC);
                    }
                    z3 = z4;
                    qrnVar3 = qrnVar2;
                    icsVar3 = icsVar4;
                }
                final fdat fdatVar3 = fdatVar2;
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: djry
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj2, Object obj3) {
                            ((Integer) obj3).intValue();
                            djsq djsqVar2 = djsqVar;
                            ics icsVar5 = icsVar3;
                            qrn qrnVar5 = qrnVar3;
                            fdat fdatVar4 = fdatVar3;
                            boolean z5 = z3;
                            djsd.b(djsqVar2, icsVar5, qrnVar5, fdatVar4, z5, i11, (hml) obj2, hpy.a(i2 | 1), i3);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i4 |= 3072;
            fdatVar2 = fdatVar;
            i7 = i3 & 16;
            if (i7 == 0) {
            }
            if (i7 != 0) {
            }
            i8 = i3 & 32;
            if (i8 != 0) {
            }
            if ((i3 & 64) != 0) {
            }
            if ((i10 & 599187) == 599186) {
                if (i14 != 0) {
                }
                if (i5 == 0) {
                }
                if (i6 != 0) {
                }
                boolean z42 = z | (!z2);
                if (i8 != 0) {
                }
                i11 = i9;
                hmlVarC.v(1849434622);
                hmwVar = (hmw) hmlVarC;
                objS = hmwVar.S();
                obj = hmk.a;
                if (objS == obj) {
                }
                hox hoxVar3 = (hox) objS;
                hmwVar.ab();
                cqwiVar = (cqwi) hmlVarC.e(djrx.a);
                hmlVarC.v(5004770);
                i12 = i10 & 14;
                objS2 = hmwVar.S();
                if (i12 != 4) {
                    hpl hplVar22 = new hpl(null, hsi.a);
                    cqwiVar.b.g().a(qnm.class).k(djsqVar).w(new djsc(hplVar22));
                    hmwVar.af(hplVar22);
                    objS2 = hplVar22;
                    hox hoxVar22 = (hox) objS2;
                    hmwVar.ab();
                    ics icsVar42 = icsVar2;
                    qrnVar2 = qrnVar4;
                    c(hoxVar22.a() == null, hxe.d(507772367, new djsa(icsVar42, qrnVar2, z42, djsqVar, hoxVar22, i11, hoxVar3), hmlVarC), fdatVar2, hmlVarC, ((i10 >> 3) & 896) | 48);
                    if (qrnVar2 != null) {
                    }
                    z3 = z42;
                    qrnVar3 = qrnVar2;
                    icsVar3 = icsVar42;
                }
            }
            final fdat fdatVar32 = fdatVar2;
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        i6 = i3 & 8;
        if (i6 != 0) {
        }
        fdatVar2 = fdatVar;
        i7 = i3 & 16;
        if (i7 == 0) {
        }
        if (i7 != 0) {
        }
        i8 = i3 & 32;
        if (i8 != 0) {
        }
        if ((i3 & 64) != 0) {
        }
        if ((i10 & 599187) == 599186) {
        }
        final fdat fdatVar322 = fdatVar2;
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(final boolean z, final fdat fdatVar, final fdat fdatVar2, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(-1533221143);
        if (i3 == 0) {
            i2 = (true != hmlVarC.E(z) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.F(fdatVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.F(fdatVar2) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            if (z) {
                hmlVarC.v(-251730095);
                fdatVar.a(hmlVarC, Integer.valueOf((i2 >> 3) & 14));
            } else {
                hmlVarC.v(786332401);
                if (fdatVar2 != null) {
                    fdatVar2.a(hmlVarC, Integer.valueOf((i2 >> 6) & 14));
                }
            }
            ((hmw) hmlVarC).ab();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: djrz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    boolean z2 = z;
                    fdat fdatVar3 = fdatVar;
                    int i4 = i;
                    djsd.c(z2, fdatVar3, fdatVar2, (hml) obj, hpy.a(i4 | 1));
                    return fctx.a;
                }
            };
        }
    }
}
