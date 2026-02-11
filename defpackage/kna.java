package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kna {
    public static final /* synthetic */ int a = 0;
    private static final hpt b = new hnz(hsi.a, kmf.a);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int a(koc kocVar, boolean z) {
        boolean z2 = kocVar.b;
        int i = kocVar.a;
        return z ? i | 8192 : i & (-8193);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(koa koaVar, fdae fdaeVar, koc kocVar, fdat fdatVar, hml hmlVar, int i, int i2) {
        int i3;
        fdae fdaeVar2;
        int i4;
        koc kocVar2;
        int i5;
        koa koaVar2;
        hpx hpxVarL;
        String str;
        kji kjiVar;
        boolean z;
        fcxy fcxyVar;
        boolean z2;
        kji kjiVar2;
        int i6 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1772091631);
        if (i6 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.D(koaVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                fdaeVar2 = fdaeVar;
                i3 |= true != hmlVarC.F(fdaeVar2) ? 16 : 32;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    kocVar2 = kocVar;
                    i3 |= true != hmlVarC.D(kocVar2) ? 128 : 256;
                }
                if ((i & 3072) == 0) {
                    i3 |= true != hmlVarC.F(fdatVar) ? 1024 : 2048;
                }
                i5 = i3;
                if (hmlVarC.J((i5 & 1171) != 1170, i5 & 1)) {
                    fdae fdaeVar3 = i7 != 0 ? null : fdaeVar2;
                    koc kocVar3 = i4 != 0 ? new koc(false, false, 15) : kocVar2;
                    View view = (View) hmlVarC.e(AndroidCompositionLocals_androidKt.f);
                    kio kioVar = (kio) hmlVarC.e(jmh.e);
                    String str2 = (String) hmlVarC.e(b);
                    kji kjiVar3 = (kji) hmlVarC.e(jmh.j);
                    hnb hnbVarC = hmg.c(hmlVarC);
                    hsf hsfVarA = hsc.a(fdatVar, hmlVarC);
                    Object[] objArr = new Object[0];
                    hmw hmwVar = (hmw) hmlVarC;
                    Object objS = hmwVar.S();
                    Object obj = hmk.a;
                    if (objS == obj) {
                        objS = kms.a;
                        hmwVar.af(objS);
                    }
                    fdae fdaeVar4 = fdaeVar3;
                    UUID uuid = (UUID) hxy.a(objArr, (fdae) objS, hmlVarC, 48);
                    Object objS2 = hmwVar.S();
                    if (objS2 == obj) {
                        str = str2;
                        kjiVar = kjiVar3;
                        fcxyVar = null;
                        z2 = false;
                        knx knxVar = new knx(fdaeVar4, kocVar3, view, kioVar, koaVar, uuid, Build.VERSION.SDK_INT >= 29 ? new kny() : new knz());
                        kocVar2 = kocVar3;
                        koaVar2 = koaVar;
                        fdaeVar2 = fdaeVar4;
                        z = true;
                        knxVar.k(hnbVarC, new hxd(-297523940, true, new kmv(knxVar, hsfVarA)));
                        hmwVar.af(knxVar);
                        objS2 = knxVar;
                    } else {
                        fdaeVar2 = fdaeVar4;
                        str = str2;
                        kjiVar = kjiVar3;
                        z = true;
                        fcxyVar = null;
                        z2 = false;
                        kocVar2 = kocVar3;
                        koaVar2 = koaVar;
                    }
                    knx knxVar2 = (knx) objS2;
                    boolean zF = hmlVarC.F(knxVar2);
                    boolean z3 = (i5 & 112) == 32 ? z : z2;
                    boolean z4 = zF | z3;
                    boolean z5 = (i5 & 896) == 256 ? z : z2;
                    boolean zD = z4 | z5 | hmlVarC.D(str) | hmlVarC.B(kjiVar.ordinal());
                    Object objS3 = hmwVar.S();
                    if (zD || objS3 == obj) {
                        kjiVar2 = kjiVar;
                        objS3 = new kmi(knxVar2, fdaeVar2, kocVar2, kjiVar2);
                        hmwVar.af(objS3);
                    } else {
                        kjiVar2 = kjiVar;
                    }
                    hob.c(knxVar2, (fdap) objS3, hmlVarC);
                    boolean zF2 = z3 | hmlVarC.F(knxVar2) | z5 | hmlVarC.D(str) | hmlVarC.B(kjiVar2.ordinal());
                    Object objS4 = hmwVar.S();
                    if (zF2 || objS4 == obj) {
                        objS4 = new kmj(knxVar2, fdaeVar2, kocVar2, kjiVar2);
                        hmwVar.af(objS4);
                    }
                    hob.i((fdae) objS4, hmlVarC);
                    boolean zF3 = hmlVarC.F(knxVar2);
                    if ((i5 & 14) == 4) {
                        z2 = z;
                    }
                    boolean z6 = zF3 | z2;
                    Object objS5 = hmwVar.S();
                    if (z6 || objS5 == obj) {
                        objS5 = new kml(knxVar2, koaVar2);
                        hmwVar.af(objS5);
                    }
                    hob.c(koaVar2, (fdap) objS5, hmlVarC);
                    boolean zF4 = hmlVarC.F(knxVar2);
                    Object objS6 = hmwVar.S();
                    if (zF4 || objS6 == obj) {
                        objS6 = new kmn(knxVar2, fcxyVar);
                        hmwVar.af(objS6);
                    }
                    hob.g(knxVar2, (fdat) objS6, hmlVarC);
                    ico icoVar = ics.e;
                    boolean zF5 = hmlVarC.F(knxVar2);
                    Object objS7 = hmwVar.S();
                    if (zF5 || objS7 == obj) {
                        objS7 = new kmo(knxVar2);
                        hmwVar.af(objS7);
                    }
                    ics icsVarA = ixy.a(icoVar, (fdap) objS7);
                    boolean zF6 = hmlVarC.F(knxVar2) | hmlVarC.B(kjiVar2.ordinal());
                    Object objS8 = hmwVar.S();
                    if (zF6 || objS8 == obj) {
                        objS8 = new kmq(knxVar2, kjiVar2);
                        hmwVar.af(objS8);
                    }
                    ixm ixmVar = (ixm) objS8;
                    long jB = hmg.b(hmlVarC);
                    long j = jB ^ (jB >>> 32);
                    hxi hxiVarAk = hmwVar.ak();
                    ics icsVarB = icj.b(hmlVarC, icsVarA);
                    fdae fdaeVar5 = jbb.a;
                    hmlVarC.x();
                    if (hmwVar.z) {
                        hmlVarC.j(fdaeVar5);
                    } else {
                        hmlVarC.z();
                    }
                    int i8 = (int) j;
                    hsk.b(hmlVarC, ixmVar, jbb.e);
                    hsk.b(hmlVarC, hxiVarAk, jbb.d);
                    fdat fdatVar2 = jbb.f;
                    if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i8))) {
                        Integer numValueOf = Integer.valueOf(i8);
                        hmwVar.af(numValueOf);
                        hmlVarC.h(numValueOf, fdatVar2);
                    }
                    hsk.b(hmlVarC, icsVarB, jbb.c);
                    hmlVarC.n();
                } else {
                    koaVar2 = koaVar;
                    hmlVarC.s();
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL != null) {
                    hpxVarL.d = new kmr(koaVar2, fdaeVar2, kocVar2, fdatVar, i, i2);
                    return;
                }
                return;
            }
            i3 |= 384;
            kocVar2 = kocVar;
            if ((i & 3072) == 0) {
            }
            i5 = i3;
            if (hmlVarC.J((i5 & 1171) != 1170, i5 & 1)) {
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL != null) {
            }
        }
        fdaeVar2 = fdaeVar;
        i4 = i2 & 4;
        if (i4 != 0) {
        }
        kocVar2 = kocVar;
        if ((i & 3072) == 0) {
        }
        i5 = i3;
        if (hmlVarC.J((i5 & 1171) != 1170, i5 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(iby ibyVar, long j, fdae fdaeVar, koc kocVar, fdat fdatVar, hml hmlVar, int i, int i2) {
        iby ibyVar2;
        int i3;
        long j2;
        int i4;
        fdae fdaeVar2;
        int i5;
        koc kocVar2;
        fdat fdatVar2;
        iby ibyVar3;
        long j3;
        fdae fdaeVar3;
        koc kocVar3;
        hpx hpxVarL;
        int i6 = i2 & 1;
        hml hmlVarC = hmlVar.c(71005054);
        if (i6 != 0) {
            i3 = i | 6;
            ibyVar2 = ibyVar;
        } else if ((i & 6) == 0) {
            ibyVar2 = ibyVar;
            i3 = (true != hmlVarC.D(ibyVar2) ? 2 : 4) | i;
        } else {
            ibyVar2 = ibyVar;
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else {
            if ((i & 48) == 0) {
                j2 = j;
                i3 |= true != hmlVarC.C(j2) ? 16 : 32;
            }
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else {
                if ((i & 384) == 0) {
                    fdaeVar2 = fdaeVar;
                    i3 |= true != hmlVarC.F(fdaeVar2) ? 128 : 256;
                }
                i5 = i2 & 8;
                if (i5 == 0) {
                    if ((i & 3072) == 0) {
                        kocVar2 = kocVar;
                        i3 |= true != hmlVarC.D(kocVar2) ? 1024 : 2048;
                    }
                    if ((i & 24576) != 0) {
                        fdatVar2 = fdatVar;
                        i3 |= true != hmlVarC.F(fdatVar2) ? 8192 : 16384;
                    } else {
                        fdatVar2 = fdatVar;
                    }
                    if (hmlVarC.J((i3 & 9363) == 9362, i3 & 1)) {
                        hmlVarC.s();
                        ibyVar3 = ibyVar2;
                        j3 = j2;
                        fdaeVar3 = fdaeVar2;
                        kocVar3 = kocVar2;
                    } else {
                        iby ibyVar4 = i6 != 0 ? ibw.a : ibyVar2;
                        j3 = i7 != 0 ? 0L : j2;
                        fdae fdaeVar4 = i4 != 0 ? null : fdaeVar2;
                        koc kocVar4 = i5 != 0 ? new koc(false, false, 15) : kocVar2;
                        boolean z = (i3 & 14) == 4;
                        boolean z2 = (i3 & 112) == 32;
                        hmw hmwVar = (hmw) hmlVarC;
                        Object objS = hmwVar.S();
                        if ((z | z2) || objS == hmk.a) {
                            objS = new kls(ibyVar4, j3);
                            hmwVar.af(objS);
                        }
                        b((kls) objS, fdaeVar4, kocVar4, fdatVar2, hmlVarC, (i3 >> 3) & 8176, 0);
                        ibyVar3 = ibyVar4;
                        fdaeVar3 = fdaeVar4;
                        kocVar3 = kocVar4;
                    }
                    hpxVarL = hmlVarC.L();
                    if (hpxVarL == null) {
                        hpxVarL.d = new kmg(ibyVar3, j3, fdaeVar3, kocVar3, fdatVar, i, i2);
                        return;
                    }
                    return;
                }
                i3 |= 3072;
                kocVar2 = kocVar;
                if ((i & 24576) != 0) {
                }
                if (hmlVarC.J((i3 & 9363) == 9362, i3 & 1)) {
                }
                hpxVarL = hmlVarC.L();
                if (hpxVarL == null) {
                }
            }
            fdaeVar2 = fdaeVar;
            i5 = i2 & 8;
            if (i5 == 0) {
            }
            kocVar2 = kocVar;
            if ((i & 24576) != 0) {
            }
            if (hmlVarC.J((i3 & 9363) == 9362, i3 & 1)) {
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
            }
        }
        j2 = j;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        fdaeVar2 = fdaeVar;
        i5 = i2 & 8;
        if (i5 == 0) {
        }
        kocVar2 = kocVar;
        if ((i & 24576) != 0) {
        }
        if (hmlVarC.J((i3 & 9363) == 9362, i3 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
