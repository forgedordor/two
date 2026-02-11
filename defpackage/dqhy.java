package defpackage;

import android.net.Uri;
import androidx.compose.foundation.layout.SizeElement;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dqhy implements fdau {
    final /* synthetic */ dqga a;
    final /* synthetic */ dqix b;
    final /* synthetic */ dipu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqhy(dqga dqgaVar, dqix dqixVar, dipu dipuVar) {
        this.a = dqgaVar;
        this.b = dqixVar;
        this.c = dipuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0166  */
    @Override // defpackage.fdau
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        dqix dqixVar;
        int i;
        float f;
        int i2;
        fdat fdatVar;
        dqix dqixVar2;
        boolean z;
        ede edeVar = (ede) obj;
        hml hmlVar = (hml) obj2;
        int iIntValue = ((Number) obj3).intValue();
        edeVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= true != hmlVar.D(edeVar) ? 2 : 4;
        }
        if ((iIntValue & 19) == 18 && hmlVar.I()) {
            hmlVar.s();
        } else {
            hmlVar.v(-768431912);
            dqga dqgaVar = this.a;
            dqix dqixVar3 = this.b;
            if (!dqid.d(dqgaVar, dqixVar3)) {
                dqixVar = dqixVar3;
                i = 1;
                f = 0.0f;
                hmlVar.o();
                ico icoVar = ics.e;
                ics icsVarI = efy.i(egq.c(icoVar, 1.0f), f, 16.0f, i);
                final icc iccVar = ibw.n;
                ecn ecnVar = new ecn(16.0f, false, new fdat() { // from class: eca
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdat
                    public final Object a(Object obj4, Object obj5) {
                        return Integer.valueOf(iccVar.a(0, ((Integer) obj4).intValue()));
                    }
                });
                dipu dipuVar = this.c;
                ixm ixmVarA = edl.a(ecnVar, ibw.k, hmlVar, 54);
                long jB = hmg.b(hmlVar);
                long j = jB ^ (jB >>> 32);
                hxi hxiVarN = hmlVar.N();
                ics icsVarB = icj.b(hmlVar, icsVarI);
                fdae fdaeVar = jbb.a;
                hmlVar.M();
                hmlVar.x();
                if (hmlVar.H()) {
                    hmlVar.z();
                } else {
                    hmlVar.j(fdaeVar);
                }
                i2 = (int) j;
                hsk.b(hmlVar, ixmVarA, jbb.e);
                hsk.b(hmlVar, hxiVarN, jbb.d);
                fdatVar = jbb.f;
                if (!hmlVar.H() || !fdbq.f(hmlVar.f(), Integer.valueOf(i2))) {
                    Integer numValueOf = Integer.valueOf(i2);
                    hmlVar.y(numValueOf);
                    hmlVar.h(numValueOf, fdatVar);
                }
                hsk.b(hmlVar, icsVarB, jbb.c);
                hmlVar.v(-1098944128);
                dqixVar2 = dqixVar;
                z = dqixVar2 instanceof dqiw;
                if (z) {
                    dpzo dpzoVarF = dqid.f(dqixVar2, dpzt.c(hmlVar), hmlVar);
                    dpzoVarF.getClass();
                    dpzt.a(dpzoVarF, null, hmlVar, 0, 2);
                }
                hmlVar.o();
                if (!(dqixVar2 instanceof dqiu)) {
                    hmlVar.v(-1098937982);
                    dqid.b((dqiu) dqixVar2, dipuVar, hmlVar, 0);
                    hmlVar.o();
                } else if (z) {
                    hmlVar.v(292751231);
                    dipt.a(dipuVar, edp.b(egq.d(icoVar, 1.0f), 1.0f, true).a(new SizeElement(0.0f, 1 == (2 & 1) ? Float.NaN : f, 0.0f, (2 & 2) != 0 ? Float.NaN : 108.0f, false, 5)), 0L, 0L, 3.0f, 7.0f, hmlVar, 221184, 12);
                    dqgj dqgjVar = ((dqiw) dqixVar2).c;
                    if (dqgjVar != null) {
                        dqid.a(((Boolean) hro.a(dqgjVar.a, hmlVar).a()).booleanValue(), dqgjVar.b, hmlVar, 0);
                    }
                    hmlVar.o();
                } else {
                    if (!(dqixVar2 instanceof dqiv)) {
                        hmlVar.v(-1098939053);
                        hmlVar.o();
                        throw new fctg();
                    }
                    hmlVar.v(-1098917644);
                    dqid.c(hmlVar, 0);
                    hmlVar.o();
                }
                hmlVar.n();
            } else {
                if (!(dqixVar3 instanceof dqiu)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                dqbw dqbwVar = ((dqiu) dqixVar3).g;
                if (dqct.c(dqbwVar)) {
                    dqcs dqcsVar = dqbwVar.c;
                    if (dqcsVar == null) {
                        dqcsVar = dqcs.a;
                    }
                    Uri uriA = dqct.a(dqcsVar);
                    if (uriA != null) {
                        dqixVar = dqixVar3;
                        i = 1;
                        f = 0.0f;
                        djrv.a(uriA, null, edeVar.b(idb.a(ics.e, 0.0f)), null, null, ibw.g, iuz.d, null, 0.0f, null, null, null, "mood_background", null, null, null, hmlVar, 14155824, 196608, 491320);
                        hmlVar = hmlVar;
                    }
                    hmlVar.o();
                    ico icoVar2 = ics.e;
                    ics icsVarI2 = efy.i(egq.c(icoVar2, 1.0f), f, 16.0f, i);
                    final icc iccVar2 = ibw.n;
                    ecn ecnVar2 = new ecn(16.0f, false, new fdat() { // from class: eca
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdat
                        public final Object a(Object obj4, Object obj5) {
                            return Integer.valueOf(iccVar2.a(0, ((Integer) obj4).intValue()));
                        }
                    });
                    dipu dipuVar2 = this.c;
                    ixm ixmVarA2 = edl.a(ecnVar2, ibw.k, hmlVar, 54);
                    long jB2 = hmg.b(hmlVar);
                    long j2 = jB2 ^ (jB2 >>> 32);
                    hxi hxiVarN2 = hmlVar.N();
                    ics icsVarB2 = icj.b(hmlVar, icsVarI2);
                    fdae fdaeVar2 = jbb.a;
                    hmlVar.M();
                    hmlVar.x();
                    if (hmlVar.H()) {
                    }
                    i2 = (int) j2;
                    hsk.b(hmlVar, ixmVarA2, jbb.e);
                    hsk.b(hmlVar, hxiVarN2, jbb.d);
                    fdatVar = jbb.f;
                    if (!hmlVar.H()) {
                        Integer numValueOf2 = Integer.valueOf(i2);
                        hmlVar.y(numValueOf2);
                        hmlVar.h(numValueOf2, fdatVar);
                        hsk.b(hmlVar, icsVarB2, jbb.c);
                        hmlVar.v(-1098944128);
                        dqixVar2 = dqixVar;
                        z = dqixVar2 instanceof dqiw;
                        if (z) {
                        }
                        hmlVar.o();
                        if (!(dqixVar2 instanceof dqiu)) {
                        }
                        hmlVar.n();
                    }
                }
            }
        }
        return fctx.a;
    }
}
