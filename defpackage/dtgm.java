package defpackage;

import org.chromium.net.NetError;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtgm {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(ics icsVar, long j, float f, long j2, int i, float f2, hml hmlVar, final int i2, final int i3) {
        ics icsVar2;
        int i4;
        long jA;
        float f3;
        long j3;
        int i5;
        int i6;
        int i7;
        long j4;
        int i8;
        float f4;
        float f5;
        long j5;
        ics icsVar3;
        hml hmlVar2;
        final ics icsVar4;
        final long j6;
        final float f6;
        final long j7;
        final int i9;
        final float f7;
        hpx hpxVarL;
        int i10 = i3 & 1;
        hml hmlVarC = hmlVar.c(1089495583);
        if (i10 != 0) {
            i4 = i2 | 6;
            icsVar2 = icsVar;
        } else if ((i2 & 6) == 0) {
            icsVar2 = icsVar;
            i4 = (true != hmlVarC.D(icsVar2) ? 2 : 4) | i2;
        } else {
            icsVar2 = icsVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            int i11 = 16;
            jA = j;
            if ((i3 & 2) == 0 && hmlVarC.C(jA)) {
                i11 = 32;
            }
            i4 |= i11;
        } else {
            jA = j;
        }
        int i12 = i3 & 4;
        if (i12 == 0) {
            if ((i2 & 384) == 0) {
                f3 = f;
                i4 |= true != hmlVarC.A(f3) ? 128 : 256;
            }
            if ((i2 & 3072) != 0) {
                int i13 = 1024;
                if ((i3 & 8) == 0) {
                    j3 = j2;
                    if (hmlVarC.C(j3)) {
                        i13 = 2048;
                    }
                } else {
                    j3 = j2;
                }
                i4 |= i13;
            } else {
                j3 = j2;
            }
            i5 = i4 | 221184;
            if ((74899 & i5) == 74898 || !hmlVarC.I()) {
                i6 = i3 & 8;
                i7 = i3 & 2;
                hmlVarC.t();
                if ((i2 & 1) != 0 || hmlVarC.G()) {
                    ics icsVar5 = i10 == 0 ? ics.e : icsVar2;
                    if (i7 != 0) {
                        i5 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                        jA = dtgj.a(hmlVarC);
                    }
                    if (i12 != 0) {
                        f3 = 4.0f;
                    }
                    if (i6 == 0) {
                        hmlVarC.v(-150045405);
                        j4 = ije.g;
                        ((hmw) hmlVarC).ab();
                        i5 &= -7169;
                    } else {
                        j4 = j3;
                    }
                    i8 = 1;
                    f4 = 4.0f;
                    f5 = f3;
                    j5 = j4;
                    icsVar3 = icsVar5;
                } else {
                    hmlVarC.s();
                    if (i7 != 0) {
                        i5 &= NetError.ERR_SSL_VERSION_OR_CIPHER_MISMATCH;
                    }
                    if (i6 != 0) {
                        i5 &= -7169;
                    }
                    i8 = i;
                    f4 = f2;
                    icsVar3 = icsVar2;
                    j5 = j3;
                    f5 = f3;
                }
                long j8 = jA;
                hmlVarC.l();
                hmlVar2 = hmlVarC;
                gqs.d(icsVar3, j8, f5, j5, i8, f4, hmlVar2, i5 & 524286, 0);
                icsVar4 = icsVar3;
                j6 = j8;
                f6 = f5;
                j7 = j5;
                i9 = i8;
                f7 = f4;
            } else {
                hmlVarC.s();
                hmlVar2 = hmlVarC;
                icsVar4 = icsVar2;
                f6 = f3;
                j6 = jA;
                j7 = j3;
                i9 = i;
                f7 = f2;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: dtgl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        ((Integer) obj2).intValue();
                        ics icsVar6 = icsVar4;
                        long j9 = j6;
                        float f8 = f6;
                        long j10 = j7;
                        int i14 = i9;
                        dtgm.a(icsVar6, j9, f8, j10, i14, f7, (hml) obj, hpy.a(i2 | 1), i3);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 384;
        f3 = f;
        if ((i2 & 3072) != 0) {
        }
        i5 = i4 | 221184;
        if ((74899 & i5) == 74898) {
            i6 = i3 & 8;
            i7 = i3 & 2;
            hmlVarC.t();
            if ((i2 & 1) != 0) {
                if (i10 == 0) {
                }
                if (i7 != 0) {
                }
                if (i12 != 0) {
                }
                if (i6 == 0) {
                }
                i8 = 1;
                f4 = 4.0f;
                f5 = f3;
                j5 = j4;
                icsVar3 = icsVar5;
                long j82 = jA;
                hmlVarC.l();
                hmlVar2 = hmlVarC;
                gqs.d(icsVar3, j82, f5, j5, i8, f4, hmlVar2, i5 & 524286, 0);
                icsVar4 = icsVar3;
                j6 = j82;
                f6 = f5;
                j7 = j5;
                i9 = i8;
                f7 = f4;
            }
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final fdae fdaeVar, ics icsVar, long j, float f, final long j2, int i, float f2, hml hmlVar, final int i2, final int i3) {
        fdae fdaeVar2;
        int i4;
        ics icsVar2;
        long jA;
        int i5;
        float f3;
        int i6;
        int i7;
        int i8;
        float f4;
        hml hmlVar2;
        final ics icsVar3;
        final long j3;
        final float f5;
        final int i9;
        final float f6;
        hpx hpxVarL;
        fdaeVar.getClass();
        int i10 = i3 & 1;
        hml hmlVarC = hmlVar.c(948952683);
        if (i10 != 0) {
            i4 = i2 | 6;
            fdaeVar2 = fdaeVar;
        } else {
            fdaeVar2 = fdaeVar;
            if ((i2 & 6) == 0) {
                i4 = (true != hmlVarC.F(fdaeVar2) ? 2 : 4) | i2;
            } else {
                i4 = i2;
            }
        }
        int i11 = i3 & 2;
        if (i11 != 0) {
            i4 |= 48;
        } else {
            if ((i2 & 48) == 0) {
                icsVar2 = icsVar;
                i4 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i2 & 384) != 0) {
                int i12 = 128;
                jA = j;
                if ((i3 & 4) == 0 && hmlVarC.C(jA)) {
                    i12 = 256;
                }
                i4 |= i12;
            } else {
                jA = j;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    f3 = f;
                    i4 |= true != hmlVarC.A(f3) ? 1024 : 2048;
                }
                if ((i2 & 24576) == 0) {
                    i4 |= true != hmlVarC.C(j2) ? 8192 : 16384;
                }
                i6 = i4 | 1769472;
                if ((599187 & i6) == 599186 && hmlVarC.I()) {
                    hmlVarC.s();
                    f6 = f2;
                    hmlVar2 = hmlVarC;
                    icsVar3 = icsVar2;
                    f5 = f3;
                    j3 = jA;
                    i9 = i;
                } else {
                    i7 = i3 & 4;
                    hmlVarC.t();
                    if ((i2 & 1) != 0 || hmlVarC.G()) {
                        if (i11 != 0) {
                            icsVar2 = ics.e;
                        }
                        if (i7 != 0) {
                            i6 &= -897;
                            jA = dtgj.a(hmlVarC);
                        }
                        if (i5 != 0) {
                            f3 = 4.0f;
                        }
                        i8 = 1;
                        f4 = 4.0f;
                    } else {
                        hmlVarC.s();
                        if (i7 != 0) {
                            i6 &= -897;
                        }
                        i8 = i;
                        f4 = f2;
                    }
                    float f7 = f3;
                    long j4 = jA;
                    hmlVarC.l();
                    hmlVar2 = hmlVarC;
                    ics icsVar4 = icsVar2;
                    gqs.e(fdaeVar2, icsVar4, j4, f7, j2, i8, f4, hmlVar2, i6 & 4194302, 0);
                    icsVar3 = icsVar4;
                    j3 = j4;
                    f5 = f7;
                    i9 = i8;
                    f6 = f4;
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new fdat() { // from class: dtgk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            fdae fdaeVar3 = fdaeVar;
                            ics icsVar5 = icsVar3;
                            long j5 = j3;
                            float f8 = f5;
                            long j6 = j2;
                            int i13 = i9;
                            dtgm.b(fdaeVar3, icsVar5, j5, f8, j6, i13, f6, (hml) obj, hpy.a(i2 | 1), i3);
                            return fctx.a;
                        }
                    };
                    return;
                }
                return;
            }
            i4 |= 3072;
            f3 = f;
            if ((i2 & 24576) == 0) {
            }
            i6 = i4 | 1769472;
            if ((599187 & i6) == 599186) {
                i7 = i3 & 4;
                hmlVarC.t();
                if ((i2 & 1) != 0) {
                    if (i11 != 0) {
                    }
                    if (i7 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    i8 = 1;
                    f4 = 4.0f;
                    float f72 = f3;
                    long j42 = jA;
                    hmlVarC.l();
                    hmlVar2 = hmlVarC;
                    ics icsVar42 = icsVar2;
                    gqs.e(fdaeVar2, icsVar42, j42, f72, j2, i8, f4, hmlVar2, i6 & 4194302, 0);
                    icsVar3 = icsVar42;
                    j3 = j42;
                    f5 = f72;
                    i9 = i8;
                    f6 = f4;
                }
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        icsVar2 = icsVar;
        if ((i2 & 384) != 0) {
        }
        i5 = i3 & 8;
        if (i5 != 0) {
        }
        f3 = f;
        if ((i2 & 24576) == 0) {
        }
        i6 = i4 | 1769472;
        if ((599187 & i6) == 599186) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }
}
