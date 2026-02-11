package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dkjd implements fdau {
    final /* synthetic */ dkkr a;
    final /* synthetic */ fdau b;
    final /* synthetic */ boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkjd(dkkr dkkrVar, fdau fdauVar, boolean z) {
        this.a = dkkrVar;
        this.b = fdauVar;
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0129  */
    @Override // defpackage.fdau
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        evya evyaVar;
        evya evyaVar2;
        eve eveVarG;
        int i;
        boolean z;
        ico icoVar;
        dkgu dkguVar;
        evxp evxpVarB;
        evxh evxhVarA;
        edp edpVar = (edp) obj;
        hml hmlVar = (hml) obj2;
        int iIntValue = ((Number) obj3).intValue();
        edpVar.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= true != hmlVar.D(edpVar) ? 2 : 4;
        }
        int i2 = iIntValue;
        if ((i2 & 19) == 18 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dkkr dkkrVar = this.a;
            evxl evxlVar = dkkrVar.q;
            if (evxlVar == null || (evxhVarA = evxm.a(evxlVar)) == null || (evxhVarA.b & 1) == 0) {
                evyaVar = null;
            } else {
                evyaVar = evxhVarA.c;
                if (evyaVar == null) {
                    evyaVar = evya.a;
                }
            }
            if (evxlVar == null || (evxpVarB = evxm.b(evxlVar)) == null || (evxpVarB.b & 1) == 0) {
                evyaVar2 = null;
            } else {
                evya evyaVar3 = evxpVarB.c;
                if (evyaVar3 == null) {
                    evyaVar3 = evya.a;
                }
                evyaVar2 = evyaVar3;
            }
            fdau fdauVar = this.b;
            boolean z2 = this.c;
            ico icoVar2 = ics.e;
            ixm ixmVarA = ecz.a(ibw.a, false);
            long jB = hmg.b(hmlVar);
            long j = jB ^ (jB >>> 32);
            hxi hxiVarN = hmlVar.N();
            ics icsVarB = icj.b(hmlVar, icoVar2);
            fdae fdaeVar = jbb.a;
            hmlVar.M();
            hmlVar.x();
            if (hmlVar.H()) {
                hmlVar.j(fdaeVar);
            } else {
                hmlVar.z();
            }
            int i3 = (int) j;
            hsk.b(hmlVar, ixmVarA, jbb.e);
            hsk.b(hmlVar, hxiVarN, jbb.d);
            fdat fdatVar = jbb.f;
            if (hmlVar.H() || !fdbq.f(hmlVar.f(), Integer.valueOf(i3))) {
                Integer numValueOf = Integer.valueOf(i3);
                hmlVar.y(numValueOf);
                hmlVar.h(numValueOf, fdatVar);
            }
            hsk.b(hmlVar, icsVarB, jbb.c);
            edf edfVar = edf.a;
            dkke.h(edfVar, evyaVar, evyaVar2 == null ? dkkrVar.r : null, hmlVar, 6);
            dkgu dkguVar2 = dkkrVar.y;
            hmlVar.v(264996849);
            if (dkguVar2.h != null) {
                eveVarG = dkgo.b(dkks.g(dkguVar2));
            } else {
                dkly dklyVar = dkguVar2.f;
                if (dklyVar != null) {
                    List list = ((dkku) dklyVar).a;
                    if (list.isEmpty()) {
                        eveVarG = dkks.g(dkguVar2);
                    } else {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((dkky) it.next()) instanceof dklq) {
                                eveVarG = eve.d(dkks.g(dkguVar2), new evi(4.0f), null, null, null, 14);
                                break;
                            }
                        }
                        eveVarG = dkks.g(dkguVar2);
                    }
                }
            }
            if (dkguVar2.d) {
                evf evfVar = eveVarG.d;
                hpt hptVar = jmh.e;
                float fA = evfVar.a(9205357640488583168L, (kio) hmlVar.e(hptVar));
                eve eveVar = eveVarG;
                hmlVar = hmlVar;
                i = i2;
                z = z2;
                icoVar = icoVar2;
                eveVarG = eve.d(eveVar, null, null, new evl(((Number) ddu.c(eveVar.c.a(9205357640488583168L, (kio) hmlVar.e(hptVar)), null, null, hmlVar, 3072, 22).a()).floatValue()), new evl(((Number) ddu.c(fA, null, null, hmlVar, 3072, 22).a()).floatValue()), 3);
            } else {
                i = i2;
                z = z2;
                icoVar = icoVar2;
            }
            hmlVar.o();
            fdauVar.a(eveVarG, hmlVar, 0);
            dkpc dkpcVar = dkkrVar.w;
            hmlVar.v(-1036030468);
            if (dkpcVar == null) {
                dkguVar = dkguVar2;
            } else {
                dkguVar = dkguVar2;
                ico icoVar3 = icoVar;
                ics icsVarK = egq.k(edfVar.a(efy.j(icoVar3, 0.0f, 0.0f, 8.0f, 8.0f, 3), ibw.i), 16.0f);
                hmlVar.v(-1036017607);
                boolean z3 = dkkrVar.v.c && ((((Boolean) dljt.b(hmlVar).d.invoke()).booleanValue() && z) || (!((Boolean) dljt.b(hmlVar).d.invoke()).booleanValue() && diho.b(hmlVar)));
                hmlVar.o();
                if (z3) {
                    icsVarK = icsVarK.a(joj.a(dihi.c(icoVar3), dkpcVar.toString()));
                }
                dkpa.e(dkpcVar, icsVarK, hmlVar, 0);
            }
            hmlVar.o();
            dkke.h(edfVar, evyaVar2, dkkrVar.r, hmlVar, 6);
            hmlVar.n();
            hmlVar.v(492439724);
            boolean zB = diho.b(hmlVar);
            hmlVar.o();
            if (zB) {
                dkke.p(edpVar, dkguVar.g, dkkrVar.v.d, hmlVar, i & 14);
            }
        }
        return fctx.a;
    }
}
