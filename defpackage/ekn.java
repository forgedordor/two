package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ekn {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final List a(int i, int i2, int i3) {
        int i4 = i - (i3 * (i2 - 1));
        int i5 = i4 / i2;
        int i6 = i4 % i2;
        ArrayList arrayList = new ArrayList(i2);
        int i7 = 0;
        while (i7 < i2) {
            arrayList.add(Integer.valueOf((i7 < i6 ? 1 : 0) + i5));
            i7++;
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(final ekh ekhVar, ics icsVar, emi emiVar, egc egcVar, final ecq ecqVar, final eci eciVar, dvj dvjVar, boolean z, dop dopVar, final fdap fdapVar, hml hmlVar, final int i, final int i2, final int i3) {
        int i4;
        ics icsVar2;
        emi emiVar2;
        ecq ecqVar2;
        int i5;
        fdap fdapVar2;
        int i6;
        final egc egcVar2;
        final dvj dvjVar2;
        final boolean z2;
        final ics icsVar3;
        final emi emiVarA;
        final dop dopVar2;
        hpx hpxVarL;
        ics icsVar4;
        egc egdVar;
        dvj dvjVarA;
        int i7;
        boolean z3;
        dop dopVarA;
        boolean z4;
        int i8 = i3 & 1;
        hml hmlVarC = hmlVar.c(-2072102870);
        if (i8 != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (true != hmlVarC.D(ekhVar) ? 2 : 4) | i;
        } else {
            i4 = i;
        }
        int i9 = i3 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i4 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i & 384) != 0) {
                int i10 = 128;
                if ((i3 & 4) == 0) {
                    emiVar2 = emiVar;
                    if (hmlVarC.D(emiVar2)) {
                        i10 = 256;
                    }
                } else {
                    emiVar2 = emiVar;
                }
                i4 |= i10;
            } else {
                emiVar2 = emiVar;
            }
            int i11 = i4 | 27648;
            if ((i & 196608) != 0) {
                ecqVar2 = ecqVar;
                i11 |= true != hmlVarC.D(ecqVar2) ? 65536 : 131072;
            } else {
                ecqVar2 = ecqVar;
            }
            if ((1572864 & i) == 0) {
                i11 |= true != hmlVarC.D(eciVar) ? 524288 : 1048576;
            }
            if ((12582912 & i) == 0) {
                i11 |= 4194304;
            }
            i5 = 100663296 | i11;
            if ((805306368 & i) == 0) {
                i5 = i11 | 369098752;
            }
            if ((i2 & 6) != 0) {
                fdapVar2 = fdapVar;
                i6 = i2 | (true != hmlVarC.F(fdapVar2) ? 2 : 4);
            } else {
                fdapVar2 = fdapVar;
                i6 = i2;
            }
            if (hmlVarC.J((i5 & 306783379) == 306783378 || (i6 & 3) != 2, i5 & 1)) {
                hmlVarC.s();
                egcVar2 = egcVar;
                dvjVar2 = dvjVar;
                z2 = z;
                icsVar3 = icsVar2;
                emiVarA = emiVar2;
                dopVar2 = dopVar;
            } else {
                int i12 = i3 & 4;
                hmlVarC.t();
                if ((i & 1) == 0 || hmlVarC.G()) {
                    icsVar4 = i9 != 0 ? ics.e : icsVar2;
                    if (i12 != 0) {
                        i5 &= -897;
                        emiVarA = emm.a(0, hmlVarC, 3);
                    } else {
                        emiVarA = emiVar2;
                    }
                    egdVar = new egd(0.0f, 0.0f, 0.0f, 0.0f);
                    dvjVarA = dxb.a(hmlVarC);
                    i7 = i5 & (-1908408321);
                    z3 = false;
                    dopVarA = dor.a(hmlVarC);
                    z4 = true;
                } else {
                    hmlVarC.s();
                    if (i12 != 0) {
                        i5 &= -897;
                    }
                    egdVar = egcVar;
                    i7 = i5 & (-1908408321);
                    z3 = false;
                    icsVar4 = icsVar2;
                    emiVarA = emiVar2;
                    dvjVarA = dvjVar;
                    z4 = z;
                    dopVarA = dopVar;
                }
                hmlVarC.l();
                int i13 = (i7 & 14) | ((i7 >> 15) & 112);
                boolean z5 = ((((i13 & 14) ^ 6) <= 4 || !hmlVarC.D(ekhVar)) && (i13 & 6) != 4) ? z3 : true;
                if ((((i13 & 112) ^ 48) > 32 && hmlVarC.D(eciVar)) || (i13 & 48) == 32) {
                    z3 = true;
                }
                boolean z6 = z5 | z3;
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                if (z6 || objS == hmk.a) {
                    objS = new ekj(new fdat() { // from class: ekl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj, Object obj2) {
                            kio kioVar = (kio) obj;
                            long j = ((kil) obj2).a;
                            if (kil.b(j) == Integer.MAX_VALUE) {
                                ebs.c("LazyVerticalGrid's width should be bound by parent.");
                            }
                            eci eciVar2 = eciVar;
                            ekh ekhVar2 = ekhVar;
                            int iB = kil.b(j);
                            int[] iArrAC = fcva.aC(ekhVar2.a(kioVar, iB, kioVar.ep(eciVar2.a())));
                            int[] iArr = new int[iArrAC.length];
                            eciVar2.b(kioVar, iB, iArrAC, kji.a, iArr);
                            return new elu(iArrAC, iArr);
                        }
                    });
                    hmwVar.af(objS);
                }
                int i14 = i7 >> 3;
                ekj ekjVar = (ekj) objS;
                fdap fdapVar3 = fdapVar2;
                icsVar3 = icsVar4;
                egc egcVar3 = egdVar;
                boolean z7 = z4;
                dvj dvjVar3 = dvjVarA;
                ecq ecqVar3 = ecqVar2;
                ele.a(icsVar3, emiVarA, ekjVar, egcVar3, dvjVar3, z7, dopVarA, ecqVar3, eciVar, fdapVar3, hmlVarC, (i7 & 7168) | (i14 & 14) | 196608 | (i14 & 112) | (i7 & 57344) | (i14 & 29360128) | ((i7 << 12) & 1879048192), ((i6 << 3) & 112) | ((i7 >> 18) & 14));
                egcVar2 = egcVar3;
                dopVar2 = dopVarA;
                z2 = z7;
                dvjVar2 = dvjVar3;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: ekm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj, Object obj2) {
                        hml hmlVar2 = (hml) obj;
                        ((Integer) obj2).intValue();
                        ekh ekhVar2 = ekhVar;
                        ics icsVar5 = icsVar3;
                        emi emiVar3 = emiVarA;
                        egc egcVar4 = egcVar2;
                        ecq ecqVar4 = ecqVar;
                        eci eciVar2 = eciVar;
                        dvj dvjVar4 = dvjVar2;
                        boolean z8 = z2;
                        dop dopVar3 = dopVar2;
                        int i15 = i;
                        ekn.b(ekhVar2, icsVar5, emiVar3, egcVar4, ecqVar4, eciVar2, dvjVar4, z8, dopVar3, fdapVar, hmlVar2, hpy.a(i15 | 1), hpy.a(i2), i3);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i4 |= 48;
        icsVar2 = icsVar;
        if ((i & 384) != 0) {
        }
        int i112 = i4 | 27648;
        if ((i & 196608) != 0) {
        }
        if ((1572864 & i) == 0) {
        }
        if ((12582912 & i) == 0) {
        }
        i5 = 100663296 | i112;
        if ((805306368 & i) == 0) {
        }
        if ((i2 & 6) != 0) {
        }
        if (hmlVarC.J((i5 & 306783379) == 306783378 || (i6 & 3) != 2, i5 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }
}
