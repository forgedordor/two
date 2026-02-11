package defpackage;

import androidx.car.app.model.Alert;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class exl {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    @fcsv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(final juo juoVar, ics icsVar, final jyq jyqVar, boolean z, int i, int i2, fdap fdapVar, final fdap fdapVar2, hml hmlVar, final int i3, final int i4) {
        juo juoVar2;
        int i5;
        ics icsVar2;
        int i6;
        hml hmlVar2;
        final int i7;
        final int i8;
        final fdap fdapVar3;
        final ics icsVar3;
        final boolean z2;
        hpx hpxVarL;
        int i9 = i4 & 1;
        hml hmlVarC = hmlVar.c(-246609449);
        if (i9 != 0) {
            i5 = i3 | 6;
            juoVar2 = juoVar;
        } else {
            juoVar2 = juoVar;
            if ((i3 & 6) == 0) {
                i5 = (true != hmlVarC.D(juoVar2) ? 2 : 4) | i3;
            } else {
                i5 = i3;
            }
        }
        int i10 = i4 & 2;
        if (i10 == 0) {
            if ((i3 & 48) == 0) {
                icsVar2 = icsVar;
                i5 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i3 & 384) == 0) {
                i5 |= true != hmlVarC.D(jyqVar) ? 128 : 256;
            }
            i6 = i5 | 1797120;
            if ((12582912 & i3) == 0) {
                i6 |= true != hmlVarC.F(fdapVar2) ? 4194304 : 8388608;
            }
            if (hmlVarC.J((4793491 & i6) == 4793490, i6 & 1)) {
                hmlVar2 = hmlVarC;
                hmlVar2.s();
                i7 = i;
                i8 = i2;
                fdapVar3 = fdapVar;
                icsVar3 = icsVar2;
                z2 = z;
            } else {
                ics icsVar4 = i10 != 0 ? ics.e : icsVar2;
                hmw hmwVar = (hmw) hmlVarC;
                Object objS = hmwVar.S();
                Object obj = hmk.a;
                if (objS == obj) {
                    objS = new fdap() { // from class: exg
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS);
                }
                final fdap fdapVar4 = (fdap) objS;
                Object objS2 = hmwVar.S();
                if (objS2 == obj) {
                    hpl hplVar = new hpl(null, hsi.a);
                    hmwVar.af(hplVar);
                    objS2 = hplVar;
                }
                int i11 = 29360128 & i6;
                final hox hoxVar = (hox) objS2;
                ico icoVar = ics.e;
                Object objS3 = hmwVar.S();
                if (i11 == 8388608 || objS3 == obj) {
                    objS3 = new exk(hoxVar, fdapVar2);
                    hmwVar.af(objS3);
                }
                ics icsVarA = itf.a(icoVar, fdapVar2, (PointerInputEventHandler) objS3);
                int i12 = i6 & 3670016;
                Object objS4 = hmwVar.S();
                if (i12 == 1048576 || objS4 == obj) {
                    objS4 = new fdap() { // from class: exh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            jyi jyiVar = (jyi) obj2;
                            hoxVar.b(jyiVar);
                            fdapVar4.invoke(jyiVar);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS4);
                }
                hmlVar2 = hmlVarC;
                exb.b(juoVar2, icsVarA, jyqVar, (fdap) objS4, 1, true, Alert.DURATION_SHOW_INDEFINITELY, 0, null, null, hmlVar2, (i6 & 58254) | ((i6 << 6) & 458752) | ((i6 << 3) & 3670016), 0, 1920);
                i8 = Integer.MAX_VALUE;
                icsVar3 = icsVar4;
                fdapVar3 = fdapVar4;
                z2 = true;
                i7 = 1;
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL == null) {
                hpxVarL.d = new fdat() { // from class: exi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj2, Object obj3) {
                        ((Integer) obj3).intValue();
                        juo juoVar3 = juoVar;
                        ics icsVar5 = icsVar3;
                        jyq jyqVar2 = jyqVar;
                        boolean z3 = z2;
                        int i13 = i7;
                        int i14 = i8;
                        fdap fdapVar5 = fdapVar3;
                        exl.a(juoVar3, icsVar5, jyqVar2, z3, i13, i14, fdapVar5, fdapVar2, (hml) obj2, hpy.a(i3 | 1), i4);
                        return fctx.a;
                    }
                };
                return;
            }
            return;
        }
        i5 |= 48;
        icsVar2 = icsVar;
        if ((i3 & 384) == 0) {
        }
        i6 = i5 | 1797120;
        if ((12582912 & i3) == 0) {
        }
        if (hmlVarC.J((4793491 & i6) == 4793490, i6 & 1)) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL == null) {
        }
    }
}
