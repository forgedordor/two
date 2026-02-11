package defpackage;

import androidx.car.app.model.Alert;
import com.android.vcard.VCardConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class eeq {
    public static final /* synthetic */ int a = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        int i = edx.b;
        int i2 = edw.a;
        int i3 = edu.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ixk a(Iterator it, eew eewVar) {
        try {
            if (!(it instanceof edr)) {
                return (ixk) it.next();
            }
            eewVar.getClass();
            throw null;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(ics icsVar, eci eciVar, ecq ecqVar, icc iccVar, int i, int i2, final fdau fdauVar, hml hmlVar, final int i3, final int i4) {
        ics icsVar2;
        int i5;
        eci eciVar2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        fdau fdauVar2;
        int i11;
        hml hmlVar2;
        final icc iccVar2;
        final ics icsVar3;
        final eci eciVar3;
        final ecq ecqVar2;
        final int i12;
        hpx hpxVarL;
        int i13;
        eci eciVar4;
        int i14;
        icc iccVar3;
        int i15 = i4 & 1;
        hml hmlVarC = hmlVar.c(-1303174015);
        if (i15 != 0) {
            i5 = i3 | 6;
            icsVar2 = icsVar;
        } else if ((i3 & 6) == 0) {
            icsVar2 = icsVar;
            i5 = (true != hmlVarC.D(icsVar2) ? 2 : 4) | i3;
        } else {
            icsVar2 = icsVar;
            i5 = i3;
        }
        int i16 = i4 & 2;
        if (i16 != 0) {
            i5 |= 48;
        } else {
            if ((i3 & 48) == 0) {
                eciVar2 = eciVar;
                i5 |= true != hmlVarC.D(eciVar2) ? 16 : 32;
            }
            i6 = i4 & 4;
            if (i6 == 0) {
                i5 |= 384;
            } else {
                if ((i3 & 384) == 0) {
                    i5 |= true != hmlVarC.D(ecqVar) ? 128 : 256;
                }
                i7 = i4 & 8;
                if (i7 != 0) {
                    i5 |= 3072;
                } else {
                    if ((i3 & 3072) == 0) {
                        i5 |= true != hmlVarC.D(iccVar) ? 1024 : 2048;
                    }
                    i8 = i4 & 16;
                    if (i8 != 0) {
                        if ((i3 & 24576) == 0) {
                            i9 = i;
                            i5 |= true != hmlVarC.B(i9) ? 8192 : 16384;
                        }
                        i10 = i5 | 196608;
                        if ((i3 & 1572864) == 0) {
                            fdauVar2 = fdauVar;
                            i11 = 1572864;
                            i10 |= true != hmlVarC.F(fdauVar2) ? 524288 : 1048576;
                        } else {
                            fdauVar2 = fdauVar;
                            i11 = 1572864;
                        }
                        if (hmlVarC.J((599187 & i10) != 599186, i10 & 1)) {
                            ics icsVar4 = i15 != 0 ? ics.e : icsVar2;
                            if (i16 != 0) {
                                eciVar4 = ecr.a;
                                i13 = i7;
                            } else {
                                i13 = i7;
                                eciVar4 = eciVar2;
                            }
                            ecq ecqVar3 = i6 != 0 ? ecr.c : ecqVar;
                            if (i13 != 0) {
                                iccVar3 = ibw.m;
                                i14 = i8;
                            } else {
                                i14 = i8;
                                iccVar3 = iccVar;
                            }
                            if (i14 != 0) {
                                i9 = Integer.MAX_VALUE;
                            }
                            int i17 = 57344 & i10;
                            int i18 = 458752 & i10;
                            hmlVar2 = hmlVarC;
                            c(icsVar4, eciVar4, ecqVar3, iccVar3, i9, efc.a, fdauVar2, hmlVar2, (i10 & 14) | i11 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | i17 | i18 | (29360128 & (i10 << 3)));
                            i12 = Integer.MAX_VALUE;
                            icsVar3 = icsVar4;
                            eciVar3 = eciVar4;
                            ecqVar2 = ecqVar3;
                            iccVar2 = iccVar3;
                        } else {
                            hmlVar2 = hmlVarC;
                            hmlVar2.s();
                            iccVar2 = iccVar;
                            icsVar3 = icsVar2;
                            eciVar3 = eciVar2;
                            ecqVar2 = ecqVar;
                            i12 = i2;
                        }
                        final int i19 = i9;
                        hpxVarL = hmlVar2.L();
                        if (hpxVarL != null) {
                            hpxVarL.d = new fdat() { // from class: eeo
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdat
                                public final Object a(Object obj, Object obj2) {
                                    hml hmlVar3 = (hml) obj;
                                    ((Integer) obj2).intValue();
                                    ics icsVar5 = icsVar3;
                                    eci eciVar5 = eciVar3;
                                    ecq ecqVar4 = ecqVar2;
                                    icc iccVar4 = iccVar2;
                                    int i20 = i19;
                                    int i21 = i3;
                                    eeq.b(icsVar5, eciVar5, ecqVar4, iccVar4, i20, i12, fdauVar, hmlVar3, hpy.a(i21 | 1), i4);
                                    return fctx.a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i5 |= 24576;
                    i9 = i;
                    i10 = i5 | 196608;
                    if ((i3 & 1572864) == 0) {
                    }
                    if (hmlVarC.J((599187 & i10) != 599186, i10 & 1)) {
                    }
                    final int i192 = i9;
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL != null) {
                    }
                }
                i8 = i4 & 16;
                if (i8 != 0) {
                }
                i9 = i;
                i10 = i5 | 196608;
                if ((i3 & 1572864) == 0) {
                }
                if (hmlVarC.J((599187 & i10) != 599186, i10 & 1)) {
                }
                final int i1922 = i9;
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                }
            }
            i7 = i4 & 8;
            if (i7 != 0) {
            }
            i8 = i4 & 16;
            if (i8 != 0) {
            }
            i9 = i;
            i10 = i5 | 196608;
            if ((i3 & 1572864) == 0) {
            }
            if (hmlVarC.J((599187 & i10) != 599186, i10 & 1)) {
            }
            final int i19222 = i9;
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        eciVar2 = eciVar;
        i6 = i4 & 4;
        if (i6 == 0) {
        }
        i7 = i4 & 8;
        if (i7 != 0) {
        }
        i8 = i4 & 16;
        if (i8 != 0) {
        }
        i9 = i;
        i10 = i5 | 196608;
        if ((i3 & 1572864) == 0) {
        }
        if (hmlVarC.J((599187 & i10) != 599186, i10 & 1)) {
        }
        final int i192222 = i9;
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b4  */
    @fcsv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(final ics icsVar, final eci eciVar, final ecq ecqVar, final icc iccVar, final int i, final efc efcVar, final fdau fdauVar, hml hmlVar, final int i2) {
        int i3;
        Object efbVar;
        int i4;
        int i5;
        hmw hmwVar;
        int i6 = i2 & 6;
        hml hmlVarC = hmlVar.c(-1956591841);
        if (i6 == 0) {
            i3 = (true != hmlVarC.D(icsVar) ? 2 : 4) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= true != hmlVarC.D(eciVar) ? 16 : 32;
        }
        if ((i2 & 384) == 0) {
            i3 |= true != hmlVarC.D(ecqVar) ? 128 : 256;
        }
        if ((i2 & 3072) == 0) {
            i3 |= true != hmlVarC.D(iccVar) ? 1024 : 2048;
        }
        if ((i2 & 24576) == 0) {
            i3 |= true != hmlVarC.B(i) ? 8192 : 16384;
        }
        if ((196608 & i2) == 0) {
            i3 |= true != hmlVarC.B(Alert.DURATION_SHOW_INDEFINITELY) ? 65536 : 131072;
        }
        if ((1572864 & i2) == 0) {
            i3 |= true != hmlVarC.D(efcVar) ? 524288 : 1048576;
        }
        if ((12582912 & i2) == 0) {
            i3 |= true != hmlVarC.F(fdauVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        int i7 = i3;
        if (hmlVarC.J((i7 & 4793491) != 4793490, i7 & 1)) {
            int i8 = i7 & 3670016;
            hmw hmwVar2 = (hmw) hmlVarC;
            Object objS = hmwVar2.S();
            if (i8 == 1048576 || objS == hmk.a) {
                objS = new eev();
                hmwVar2.af(objS);
            }
            int i9 = i7 >> 3;
            eev eevVar = (eev) objS;
            boolean zD = ((((i9 & 14) ^ 6) > 4 && hmlVarC.D(eciVar)) || (i9 & 6) == 4) | ((((i9 & 112) ^ 48) > 32 && hmlVarC.D(ecqVar)) || (i9 & 48) == 32) | ((((i9 & 896) ^ 384) > 256 && hmlVarC.D(iccVar)) || (i9 & 384) == 256) | ((((i9 & 7168) ^ 3072) > 2048 && hmlVarC.B(i)) || (i9 & 3072) == 2048) | ((((57344 & i9) ^ 24576) > 16384 && hmlVarC.B(Alert.DURATION_SHOW_INDEFINITELY)) || (i9 & 24576) == 16384) | hmlVarC.D(eevVar);
            Object objS2 = hmwVar2.S();
            if (zD || objS2 == hmk.a) {
                float fA = eciVar.a();
                int i10 = edx.b;
                edw edwVar = new edw(iccVar);
                float fA2 = ecqVar.a();
                hmw hmwVar3 = hmwVar2;
                i4 = VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                i5 = i8;
                efbVar = new efb(eciVar, ecqVar, fA, edwVar, fA2, i, eevVar);
                hmwVar3.af(efbVar);
                hmwVar = hmwVar3;
            } else {
                hmwVar = hmwVar2;
                efbVar = objS2;
                i4 = VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                i5 = i8;
            }
            boolean z = i5 == 1048576;
            boolean z2 = (i7 & 29360128) == i4;
            boolean z3 = (i7 & 458752) == 131072;
            efb efbVar2 = (efb) efbVar;
            Object objS3 = hmwVar.S();
            if (!(z | z2 | z3)) {
                Object obj = objS3;
                if (objS3 == hmk.a) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new hxd(-1192950673, true, new eep(fdauVar)));
                    int[] iArr = eer.a;
                    hmwVar.af(arrayList);
                    obj = arrayList;
                }
                fdat fdatVarA = iwh.a((List) obj);
                boolean zD2 = hmlVarC.D(efbVar2);
                Object objS4 = hmwVar.S();
                if (zD2 || objS4 == hmk.a) {
                    objS4 = new ixv(efbVar2);
                    hmwVar.af(objS4);
                }
                ixm ixmVar = (ixm) objS4;
                long jB = hmg.b(hmlVarC);
                long j = jB ^ (jB >>> 32);
                hxi hxiVarAk = hmwVar.ak();
                ics icsVarB = icj.b(hmlVarC, icsVar);
                fdae fdaeVar = jbb.a;
                hmlVarC.x();
                if (hmwVar.z) {
                    hmlVarC.j(fdaeVar);
                } else {
                    hmlVarC.z();
                }
                int i11 = (int) j;
                hsk.b(hmlVarC, ixmVar, jbb.e);
                hsk.b(hmlVarC, hxiVarAk, jbb.d);
                fdat fdatVar = jbb.f;
                if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i11))) {
                    Integer numValueOf = Integer.valueOf(i11);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar);
                }
                hsk.b(hmlVarC, icsVarB, jbb.c);
                fdatVarA.a(hmlVarC, 0);
                hmlVarC.n();
            }
        } else {
            hmlVarC.s();
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: een
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj2, Object obj3) {
                    hml hmlVar2 = (hml) obj2;
                    ((Integer) obj3).intValue();
                    ics icsVar2 = icsVar;
                    eci eciVar2 = eciVar;
                    ecq ecqVar2 = ecqVar;
                    icc iccVar2 = iccVar;
                    int i12 = i;
                    int i13 = i2;
                    eeq.c(icsVar2, eciVar2, ecqVar2, iccVar2, i12, efcVar, fdauVar, hmlVar2, hpy.a(i13 | 1));
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int d(ivt ivtVar, int i) {
        return ivtVar.c(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int e(ivt ivtVar, int i) {
        return ivtVar.d(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final long f(ixk ixkVar, long j, fdap fdapVar) {
        if (egg.a(egg.b(ixkVar)) != 0.0f) {
            int iE = e(ixkVar, Alert.DURATION_SHOW_INDEFINITELY);
            return ctg.c(iE, d(ixkVar, iE));
        }
        egg.b(ixkVar);
        iyl iylVarE = ixkVar.e(j);
        fdapVar.invoke(iylVarE);
        return ctg.c(iylVarE.w(), iylVarE.v());
    }
}
