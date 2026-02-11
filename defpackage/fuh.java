package defpackage;

import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fuh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(ics icsVar, ikp ikpVar, long j, long j2, float f, final fdat fdatVar, hml hmlVar, final int i, final int i2) {
        ics icsVar2;
        int i3;
        ikp ikpVar2;
        long jL;
        long jA;
        int i4;
        float f2;
        fdat fdatVar2;
        int i5;
        int i6;
        ics icsVar3;
        float f3;
        ikp ikpVar3;
        final ikp ikpVar4;
        final long j3;
        final float f4;
        hpx hpxVarL;
        int i7 = i2 & 1;
        hml hmlVarC = hmlVar.c(174096871);
        if (i7 != 0) {
            i3 = i | 6;
            icsVar2 = icsVar;
        } else if ((i & 6) == 0) {
            icsVar2 = icsVar;
            i3 = (true != hmlVarC.D(icsVar2) ? 2 : 4) | i;
        } else {
            icsVar2 = icsVar;
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                ikpVar2 = ikpVar;
                i3 |= true != hmlVarC.D(ikpVar2) ? 16 : 32;
            }
            if ((i & 384) != 0) {
                int i9 = 128;
                jL = j;
                if ((i2 & 4) == 0 && hmlVarC.C(jL)) {
                    i9 = 256;
                }
                i3 |= i9;
            } else {
                jL = j;
            }
            if ((i & 3072) != 0) {
                int i10 = 1024;
                jA = j2;
                if ((i2 & 8) == 0 && hmlVarC.C(jA)) {
                    i10 = 2048;
                }
                i3 |= i10;
            } else {
                jA = j2;
            }
            if ((i2 & 16) == 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                i3 |= true != hmlVarC.D(null) ? 8192 : 16384;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    f2 = f;
                    i3 |= true != hmlVarC.A(f2) ? 65536 : 131072;
                }
                if ((1572864 & i) == 0) {
                    fdatVar2 = fdatVar;
                    i3 |= true != hmlVarC.F(fdatVar2) ? 524288 : 1048576;
                } else {
                    fdatVar2 = fdatVar;
                }
                if ((599187 & i3) == 599186 && hmlVarC.I()) {
                    hmlVarC.s();
                    icsVar3 = icsVar2;
                    ikpVar4 = ikpVar2;
                    f4 = f2;
                    j3 = jL;
                } else {
                    i5 = i2 & 8;
                    hmlVarC.t();
                    if ((i & 1) != 0 || hmlVarC.G()) {
                        i6 = i2 & 4;
                        ics icsVar4 = i7 == 0 ? ics.e : icsVar2;
                        if (i8 != 0) {
                            ikpVar2 = ikj.a;
                        }
                        if (i6 != 0) {
                            jL = fqq.a(hmlVarC).l();
                        }
                        if (i5 != 0) {
                            jA = fof.a(jL, hmlVarC);
                        }
                        if (i4 == 0) {
                            icsVar3 = icsVar4;
                            f3 = 0.0f;
                            ikpVar3 = ikpVar2;
                            long j4 = jL;
                            hmlVarC.l();
                            hpt hptVar = fpt.b;
                            float f5 = ((kir) hmlVarC.e(hptVar)).a + f3;
                            hnj.b(new hpu[]{C0001for.a.c(new ije(jA)), hptVar.c(new kir(f5))}, hxe.d(-2004281689, new fuf(icsVar3, ikpVar3, j4, f5, f3, fdatVar2), hmlVarC), hmlVarC, 56);
                            ikpVar4 = ikpVar3;
                            j3 = j4;
                            f4 = f3;
                        } else {
                            icsVar3 = icsVar4;
                        }
                    } else {
                        hmlVarC.s();
                        icsVar3 = icsVar2;
                    }
                    ikpVar3 = ikpVar2;
                    f3 = f2;
                    long j42 = jL;
                    hmlVarC.l();
                    hpt hptVar2 = fpt.b;
                    float f52 = ((kir) hmlVarC.e(hptVar2)).a + f3;
                    hnj.b(new hpu[]{C0001for.a.c(new ije(jA)), hptVar2.c(new kir(f52))}, hxe.d(-2004281689, new fuf(icsVar3, ikpVar3, j42, f52, f3, fdatVar2), hmlVarC), hmlVarC, 56);
                    ikpVar4 = ikpVar3;
                    j3 = j42;
                    f4 = f3;
                }
                final long j5 = jA;
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    final ics icsVar5 = icsVar3;
                    hpxVarL.d = new fdat() { // from class: fub
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            ics icsVar6 = icsVar5;
                            ikp ikpVar5 = ikpVar4;
                            long j6 = j3;
                            long j7 = j5;
                            float f6 = f4;
                            fuh.a(icsVar6, ikpVar5, j6, j7, f6, fdatVar, (hml) obj, hpy.a(i | 1), i2);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i3 |= 196608;
            f2 = f;
            if ((1572864 & i) == 0) {
            }
            if ((599187 & i3) == 599186) {
                i5 = i2 & 8;
                hmlVarC.t();
                if ((i & 1) != 0) {
                    i6 = i2 & 4;
                    if (i7 == 0) {
                    }
                    if (i8 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i4 == 0) {
                    }
                }
            }
            final long j52 = jA;
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        ikpVar2 = ikpVar;
        if ((i & 384) != 0) {
        }
        if ((i & 3072) != 0) {
        }
        if ((i2 & 16) == 0) {
        }
        i4 = i2 & 32;
        if (i4 != 0) {
        }
        f2 = f;
        if ((1572864 & i) == 0) {
        }
        if ((599187 & i3) == 599186) {
        }
        final long j522 = jA;
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ long c(long j, fos fosVar, float f, hml hmlVar) {
        long jL = fqq.a(hmlVar).l();
        long j2 = ije.a;
        if (!fcts.a(j, jL) || fosVar == null) {
            hmlVar.v(-1124527499);
            hmlVar.o();
            return j;
        }
        hmlVar.v(-1124595606);
        hmlVar.v(-1687113661);
        fod fodVarA = fqq.a(hmlVar);
        if (Float.compare(f, 0.0f) <= 0 || fodVarA.m()) {
            hmlVar.v(-1095440862);
            hmlVar.o();
        } else {
            hmlVar.v(-1095579370);
            hpt hptVar = fpt.a;
            float fLog = (float) Math.log(f + 1.0f);
            long jA = fof.a(j, hmlVar);
            j = ijg.h(ijg.f(ije.d(jA), ije.c(jA), ije.b(jA), ((fLog * 4.5f) + 2.0f) / 100.0f, ije.f(jA)), j);
            hmlVar.o();
        }
        hmlVar.o();
        hmlVar.o();
        return j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(final fdae fdaeVar, final ics icsVar, boolean z, final ikp ikpVar, final long j, final long j2, final float f, final ebk ebkVar, final fdat fdatVar, hml hmlVar, final int i) {
        fdae fdaeVar2;
        int i2;
        ikp ikpVar2;
        ebk ebkVar2;
        fdat fdatVar2;
        boolean z2;
        final boolean z3;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(2141308794);
        if (i3 == 0) {
            fdaeVar2 = fdaeVar;
            i2 = (true != hmlVarC.F(fdaeVar2) ? 2 : 4) | i;
        } else {
            fdaeVar2 = fdaeVar;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        int i4 = i2 | 384;
        if ((i & 3072) == 0) {
            ikpVar2 = ikpVar;
            i4 |= true != hmlVarC.D(ikpVar2) ? 1024 : 2048;
        } else {
            ikpVar2 = ikpVar;
        }
        if ((i & 24576) == 0) {
            i4 |= true != hmlVarC.C(j) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i4 |= true != hmlVarC.C(j2) ? 65536 : 131072;
        }
        int i5 = i4 | 1572864;
        if ((12582912 & i) == 0) {
            i5 |= true != hmlVarC.A(f) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((100663296 & i) == 0) {
            ebkVar2 = ebkVar;
            i5 |= true != hmlVarC.D(ebkVar2) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        } else {
            ebkVar2 = ebkVar;
        }
        if ((805306368 & i) == 0) {
            fdatVar2 = fdatVar;
            i5 |= true != hmlVarC.F(fdatVar2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        } else {
            fdatVar2 = fdatVar;
        }
        if ((i5 & 306783379) == 306783378 && hmlVarC.I()) {
            hmlVarC.s();
            z3 = z;
        } else {
            hmlVarC.t();
            if ((i & 1) == 0 || hmlVarC.G()) {
                z2 = true;
            } else {
                hmlVarC.s();
                z2 = z;
            }
            hmlVarC.l();
            hpt hptVar = fpt.b;
            float f2 = ((kir) hmlVarC.e(hptVar)).a + f;
            hnj.b(new hpu[]{C0001for.a.c(new ije(j2)), hptVar.c(new kir(f2))}, hxe.d(-1766606150, new fug(icsVar, ikpVar2, j, f2, f, ebkVar2, z2, fdaeVar2, fdatVar2), hmlVarC), hmlVarC, 56);
            z3 = z2;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: fuc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    fdae fdaeVar3 = fdaeVar;
                    ics icsVar2 = icsVar;
                    boolean z4 = z3;
                    ikp ikpVar3 = ikpVar;
                    long j3 = j;
                    long j4 = j2;
                    float f3 = f;
                    ebk ebkVar3 = ebkVar;
                    fuh.d(fdaeVar3, icsVar2, z4, ikpVar3, j3, j4, f3, ebkVar3, fdatVar, (hml) obj, hpy.a(i | 1));
                    return fctx.a;
                }
            };
        }
    }
}
