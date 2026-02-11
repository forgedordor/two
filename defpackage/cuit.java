package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cuit {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(fdvc fdvcVar, fdat fdatVar, boolean z, fdap fdapVar, boolean z2, final fdat fdatVar2, hml hmlVar, final int i, final int i2) {
        fdvc fdvcVar2;
        int i3;
        fdat fdatVar3;
        int i4;
        int i5;
        fdap fdapVar2;
        int i6;
        boolean z3;
        fdat fdatVar4;
        char c;
        fdap fdapVar3;
        Object objS;
        hml hmlVar2;
        final fdat fdatVar5;
        final boolean z4;
        final fdap fdapVar4;
        final boolean z5;
        final fdvc fdvcVar3;
        hpx hpxVarL;
        fdatVar2.getClass();
        int i7 = i2 & 1;
        hml hmlVarC = hmlVar.c(-718692645);
        if (i7 != 0) {
            i3 = i | 6;
            fdvcVar2 = fdvcVar;
        } else if ((i & 6) == 0) {
            fdvcVar2 = fdvcVar;
            i3 = (true != hmlVarC.F(fdvcVar2) ? 2 : 4) | i;
        } else {
            fdvcVar2 = fdvcVar;
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                fdatVar3 = fdatVar;
                i3 |= true != hmlVarC.F(fdatVar3) ? 16 : 32;
            }
            i4 = i2 & 4;
            boolean z6 = i4 != 0;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.E(z) ? 128 : 256;
            }
            i5 = i2 & 8;
            if (i5 != 0) {
                if ((i & 3072) == 0) {
                    fdapVar2 = fdapVar;
                    i3 |= true != hmlVarC.F(fdapVar2) ? 1024 : 2048;
                }
                i6 = i2 & 16;
                z3 = i6 == 0;
                if (i6 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    i3 |= true != hmlVarC.E(z2) ? 8192 : 16384;
                }
                if ((196608 & i) == 0) {
                    fdatVar4 = fdatVar2;
                    c = 0;
                    i3 |= true != hmlVarC.F(fdatVar4) ? 65536 : 131072;
                } else {
                    fdatVar4 = fdatVar2;
                    c = 0;
                }
                if ((i3 & 74899) == 74898 && hmlVarC.I()) {
                    hmlVarC.s();
                    z4 = z;
                    hmlVar2 = hmlVarC;
                    z5 = z2;
                    fdvcVar3 = fdvcVar2;
                    fdatVar5 = fdatVar3;
                    fdapVar4 = fdapVar2;
                } else {
                    fdvc fdvcVar4 = 1 != i7 ? null : fdvcVar2;
                    fdat fdatVar6 = i8 == 0 ? null : fdatVar3;
                    boolean z7 = z6 & z;
                    if (i5 == 0) {
                        hmlVarC.v(1849434622);
                        hmw hmwVar = (hmw) hmlVarC;
                        Object objS2 = hmwVar.S();
                        if (objS2 == hmk.a) {
                            objS2 = new fdap() { // from class: cuic
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj) {
                                    ((Boolean) obj).booleanValue();
                                    return fctx.a;
                                }
                            };
                            hmwVar.af(objS2);
                        }
                        hmwVar.ab();
                        fdapVar3 = (fdap) objS2;
                    } else {
                        fdapVar3 = fdapVar2;
                    }
                    boolean z8 = z3 & z2;
                    hpt hptVar = dlkk.b;
                    Object objE = hmlVarC.e(hptVar);
                    khm khmVar = (khm) (true != khm.b(((khm) objE).a, Integer.MIN_VALUE) ? objE : null);
                    int i9 = khmVar == null ? khmVar.a : 3;
                    hpu[] hpuVarArr = new hpu[2];
                    hpt hptVar2 = dljf.a;
                    hmlVarC.v(357518326);
                    hmlVarC.v(1849434622);
                    hmw hmwVar2 = (hmw) hmlVarC;
                    objS = hmwVar2.S();
                    if (objS == hmk.a) {
                        objS = new dljd(cuil.a, cuim.a, cuin.a, cuio.a, cuip.a, cuiq.a, cuir.a, new fdae() { // from class: cuie
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return true;
                            }
                        }, cuis.a, cuii.a, cuij.a, cuik.a, 8209);
                        hmwVar2.af(objS);
                    }
                    hmwVar2.ab();
                    hmwVar2.ab();
                    hpuVarArr[c] = hptVar2.c((dljd) objS);
                    hpuVarArr[1] = hptVar.c(new khm(i9));
                    hnj.b(hpuVarArr, hxe.d(-990076005, new cuih(fdatVar6, z7, fdapVar3, fdatVar4, z8, fdvcVar4), hmlVarC), hmlVarC, 56);
                    hmlVar2 = hmlVarC;
                    fdatVar5 = fdatVar6;
                    z4 = z7;
                    fdapVar4 = fdapVar3;
                    z5 = z8;
                    fdvcVar3 = fdvcVar4;
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: cuid
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            fdvc fdvcVar5 = fdvcVar3;
                            fdat fdatVar7 = fdatVar5;
                            boolean z9 = z4;
                            fdap fdapVar5 = fdapVar4;
                            boolean z10 = z5;
                            cuit.a(fdvcVar5, fdatVar7, z9, fdapVar5, z10, fdatVar2, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 3072;
            fdapVar2 = fdapVar;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            if (i6 != 0) {
            }
            if ((196608 & i) == 0) {
            }
            if ((i3 & 74899) == 74898) {
                if (1 != i7) {
                }
                if (i8 == 0) {
                }
                boolean z72 = z6 & z;
                if (i5 == 0) {
                }
                boolean z82 = z3 & z2;
                hpt hptVar3 = dlkk.b;
                Object objE2 = hmlVarC.e(hptVar3);
                khm khmVar2 = (khm) (true != khm.b(((khm) objE2).a, Integer.MIN_VALUE) ? objE2 : null);
                if (khmVar2 == null) {
                }
                hpu[] hpuVarArr2 = new hpu[2];
                hpt hptVar22 = dljf.a;
                hmlVarC.v(357518326);
                hmlVarC.v(1849434622);
                hmw hmwVar22 = (hmw) hmlVarC;
                objS = hmwVar22.S();
                if (objS == hmk.a) {
                }
                hmwVar22.ab();
                hmwVar22.ab();
                hpuVarArr2[c] = hptVar22.c((dljd) objS);
                hpuVarArr2[1] = hptVar3.c(new khm(i9));
                hnj.b(hpuVarArr2, hxe.d(-990076005, new cuih(fdatVar6, z72, fdapVar3, fdatVar4, z82, fdvcVar4), hmlVarC), hmlVarC, 56);
                hmlVar2 = hmlVarC;
                fdatVar5 = fdatVar6;
                z4 = z72;
                fdapVar4 = fdapVar3;
                z5 = z82;
                fdvcVar3 = fdvcVar4;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        fdatVar3 = fdatVar;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        if (i4 == 0) {
        }
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        fdapVar2 = fdapVar;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        if (i6 != 0) {
        }
        if ((196608 & i) == 0) {
        }
        if ((i3 & 74899) == 74898) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }
}
