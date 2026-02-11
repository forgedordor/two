package defpackage;

import android.content.Context;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.FocusGroupPropertiesElement;
import androidx.compose.ui.viewinterop.FocusTargetPropertiesElement;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kli {
    public static final fdap a = klb.a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final klr a(jcr jcrVar) {
        kkt kktVar = jcrVar.l;
        if (kktVar != null) {
            return (klr) kktVar;
        }
        itw.b("Required value was null.");
        throw new fcta();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(fdap fdapVar, ics icsVar, fdap fdapVar2, hml hmlVar, int i, int i2) {
        int i3;
        fdap fdapVar3;
        fdap fdapVar4;
        ics icsVar2;
        int i4 = i2 & 1;
        hml hmlVarC = hmlVar.c(-1783766393);
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.F(fdapVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= true != hmlVarC.F(fdapVar2) ? 128 : 256;
        }
        if (hmlVarC.J((i3 & 147) != 146, i3 & 1)) {
            if (i5 != 0) {
                icsVar = ics.e;
            }
            ics icsVar3 = icsVar;
            fdap fdapVar5 = i6 != 0 ? a : fdapVar2;
            fdapVar3 = fdapVar;
            c(fdapVar3, icsVar3, a, fdapVar5, hmlVarC, (i3 & 14) | 3072 | (i3 & 112) | (57344 & (i3 << 6)), 4);
            icsVar2 = icsVar3;
            fdapVar4 = fdapVar5;
        } else {
            fdapVar3 = fdapVar;
            hmlVarC.s();
            fdapVar4 = fdapVar2;
            icsVar2 = icsVar;
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new kkx(fdapVar3, icsVar2, fdapVar4, i, i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(fdap fdapVar, ics icsVar, fdap fdapVar2, fdap fdapVar3, hml hmlVar, int i, int i2) {
        int i3;
        ics icsVar2;
        fdap fdapVar4;
        ics icsVar3;
        hpx hpxVarL;
        ics icsVar4;
        ics icsVar5;
        hmw hmwVar;
        kio kioVar;
        int i4;
        kji kjiVar;
        int i5 = i2 & 1;
        hml hmlVarC = hmlVar.c(-180024211);
        if (i5 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (true != hmlVarC.F(fdapVar) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                icsVar2 = icsVar;
                i3 |= true != hmlVarC.D(icsVar2) ? 16 : 32;
            }
            if ((i2 & 4) == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= true != hmlVarC.F(null) ? 128 : 256;
            }
            if ((i & 3072) == 0) {
                i3 |= true != hmlVarC.F(fdapVar2) ? 1024 : 2048;
            }
            if ((i & 24576) == 0) {
                i3 |= true != hmlVarC.F(fdapVar3) ? 8192 : 16384;
            }
            if (hmlVarC.J((i3 & 9363) == 9362, i3 & 1)) {
                fdapVar4 = fdapVar2;
                hmlVarC.s();
                icsVar3 = icsVar2;
            } else {
                ics icsVar6 = i6 != 0 ? ics.e : icsVar2;
                int iA = kkw.a(hmg.b(hmlVarC));
                ics icsVarB = icj.b(hmlVarC, igb.a(igb.a(icsVar6.a(FocusGroupPropertiesElement.a)).a(FocusTargetPropertiesElement.a)));
                kio kioVar2 = (kio) hmlVarC.e(jmh.e);
                kji kjiVar2 = (kji) hmlVarC.e(jmh.j);
                hmw hmwVar2 = (hmw) hmlVarC;
                hxi hxiVarAk = hmwVar2.ak();
                lvj lvjVar = (lvj) hmlVarC.e(lyj.a);
                pjb pjbVar = (pjb) hmlVarC.e(pjg.a);
                hmlVarC.v(1314797489);
                int iA2 = kkw.a(hmg.b(hmlVarC));
                int i7 = i3;
                Context context = (Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b);
                hnb hnbVarC = hmg.c(hmlVarC);
                hyk hykVar = (hyk) hmlVarC.e(hyo.a);
                View view = (View) hmlVarC.e(AndroidCompositionLocals_androidKt.f);
                boolean zF = hmlVarC.F(context) | ((((i7 & 14) ^ 6) > 4 && hmlVarC.D(fdapVar)) || (i7 & 6) == 4) | hmlVarC.F(hnbVarC) | hmlVarC.F(hykVar) | hmlVarC.B(iA2) | hmlVarC.F(view);
                Object objS = hmwVar2.S();
                if (zF || objS == hmk.a) {
                    icsVar4 = icsVar6;
                    icsVar5 = icsVarB;
                    hmwVar = hmwVar2;
                    kioVar = kioVar2;
                    i4 = iA;
                    kjiVar = kjiVar2;
                    klc klcVar = new klc(context, fdapVar, hnbVarC, hykVar, iA2, view);
                    hmwVar.af(klcVar);
                    objS = klcVar;
                } else {
                    icsVar4 = icsVar6;
                    icsVar5 = icsVarB;
                    hmwVar = hmwVar2;
                    kioVar = kioVar2;
                    i4 = iA;
                    kjiVar = kjiVar2;
                }
                fdae fdaeVar = (fdae) objS;
                hmwVar.ad(125, null, 1, null);
                hmwVar.i = true;
                if (hmwVar.z) {
                    hmlVarC.j(fdaeVar);
                } else {
                    hmlVarC.z();
                }
                hsk.b(hmlVarC, hxiVarAk, jbb.d);
                hsk.b(hmlVarC, icsVar5, kld.a);
                hsk.b(hmlVarC, kioVar, kle.a);
                hsk.b(hmlVarC, lvjVar, klf.a);
                hsk.b(hmlVarC, pjbVar, klg.a);
                hsk.b(hmlVarC, kjiVar, klh.a);
                fdat fdatVar = jbb.f;
                if (hmwVar.z || !fdbq.f(hmwVar.S(), Integer.valueOf(i4))) {
                    Integer numValueOf = Integer.valueOf(i4);
                    hmwVar.af(numValueOf);
                    hmlVarC.h(numValueOf, fdatVar);
                }
                hsk.b(hmlVarC, fdapVar3, kky.a);
                fdapVar4 = fdapVar2;
                hsk.b(hmlVarC, fdapVar4, kkz.a);
                hmlVarC.n();
                hmwVar.ab();
                icsVar3 = icsVar4;
            }
            hpxVarL = hmlVarC.L();
            if (hpxVarL == null) {
                hpxVarL.d = new kla(fdapVar, icsVar3, fdapVar4, fdapVar3, i, i2);
                return;
            }
            return;
        }
        i3 |= 48;
        icsVar2 = icsVar;
        if ((i2 & 4) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if (hmlVarC.J((i3 & 9363) == 9362, i3 & 1)) {
        }
        hpxVarL = hmlVarC.L();
        if (hpxVarL == null) {
        }
    }
}
