package defpackage;

import android.util.SparseArray;
import j$.time.Duration;
import j$.util.Optional;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eimp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0442  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static eimm a(eimo eimoVar) {
        boolean z;
        Optional optionalEmpty;
        float f;
        fejw fejwVar;
        Duration durationOfNanos = Duration.ofNanos(Long.MIN_VALUE);
        int i = ekgb.d;
        ekfw ekfwVar = new ekfw();
        eilz eilzVar = (eilz) eimoVar;
        eiii eiiiVar = eilzVar.a;
        Iterator<E> it = eiiiVar.e.iterator();
        String str = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            eies eiesVar = (eies) it.next();
            SparseArray sparseArray = eilzVar.b;
            fejr fejrVar = (fejr) fejt.a.createBuilder();
            if ((eiesVar.b & 1) != 0) {
                String str2 = eiesVar.c;
                fejrVar.copyOnWrite();
                fejt fejtVar = (fejt) fejrVar.instance;
                str2.getClass();
                fejtVar.b |= 1;
                fejtVar.c = str2;
            }
            if ((eiesVar.b & 2) != 0) {
                int i2 = eiesVar.d;
                fejrVar.copyOnWrite();
                fejt fejtVar2 = (fejt) fejrVar.instance;
                fejtVar2.b |= 2;
                fejtVar2.d = i2;
            }
            if ((eiesVar.b & 4) != 0) {
                int i3 = eiesVar.e;
                fejrVar.copyOnWrite();
                fejt fejtVar3 = (fejt) fejrVar.instance;
                fejtVar3.b |= 4;
                fejtVar3.e = i3;
            }
            int i4 = eiesVar.b;
            if ((i4 & 8) != 0 || (i4 & 16) != 0) {
                evrj evrjVarA = evwz.a(Duration.ofMillis(eiesVar.f).plusNanos(eiesVar.g));
                fejrVar.copyOnWrite();
                fejt fejtVar4 = (fejt) fejrVar.instance;
                evrjVarA.getClass();
                fejtVar4.f = evrjVarA;
                fejtVar4.b |= 8;
            }
            int i5 = eiesVar.b;
            if ((i5 & 32) != 0 || (i5 & 64) != 0) {
                evrj evrjVarA2 = evwz.a(Duration.ofMillis(eiesVar.h).plusNanos(eiesVar.i));
                fejrVar.copyOnWrite();
                fejt fejtVar5 = (fejt) fejrVar.instance;
                evrjVarA2.getClass();
                fejtVar5.g = evrjVarA2;
                fejtVar5.b |= 16;
            }
            if ((eiesVar.b & 128) != 0) {
                evrj evrjVarD = evwy.d(eiesVar.j);
                fejrVar.copyOnWrite();
                fejt fejtVar6 = (fejt) fejrVar.instance;
                evrjVarD.getClass();
                fejtVar6.h = evrjVarD;
                fejtVar6.b |= 32;
            }
            if ((eiesVar.b & 512) != 0) {
                int iA = eier.a(eiesVar.l);
                if (iA == 0) {
                    iA = 1;
                }
                int i6 = iA - 1;
                int i7 = i6 != 0 ? i6 != 1 ? i6 != 2 ? 4 : 3 : 2 : 1;
                fejrVar.copyOnWrite();
                fejt fejtVar7 = (fejt) fejrVar.instance;
                fejtVar7.j = i7 - 1;
                fejtVar7.b |= 128;
            }
            if ((eiesVar.b & 1024) != 0) {
                boolean z2 = eiesVar.m;
                fejrVar.copyOnWrite();
                fejt fejtVar8 = (fejt) fejrVar.instance;
                fejtVar8.b |= 256;
                fejtVar8.k = z2;
            }
            if ((eiesVar.b & 32) != 0) {
                evrj evrjVarA3 = evwz.a(Duration.ofMillis(eiesVar.h).plusNanos(eiesVar.i));
                fejrVar.copyOnWrite();
                fejt fejtVar9 = (fejt) fejrVar.instance;
                evrjVarA3.getClass();
                fejtVar9.g = evrjVarA3;
                fejtVar9.b |= 16;
            }
            if (eiesVar.e == -1) {
                str = eiesVar.c;
            }
            if ((eiesVar.b & 256) != 0) {
                boolean z3 = eiesVar.k;
                fejrVar.copyOnWrite();
                fejt fejtVar10 = (fejt) fejrVar.instance;
                fejtVar10.b |= 64;
                fejtVar10.i = z3;
            }
            eiev eievVarB = b(eiesVar.d, eimf.a, sparseArray);
            if (eievVarB.b()) {
                if (((eime) eievVarB.a()).a().g()) {
                    feeg feegVar = (feeg) ((eime) eievVarB.a()).a().c();
                    fejrVar.copyOnWrite();
                    fejt fejtVar11 = (fejt) fejrVar.instance;
                    fejtVar11.m = feegVar;
                    fejtVar11.b |= 1024;
                }
                if (((eime) eievVarB.a()).b()) {
                    fejrVar.copyOnWrite();
                    fejt fejtVar12 = (fejt) fejrVar.instance;
                    fejtVar12.b |= 512;
                    fejtVar12.l = true;
                }
            }
            eiev eievVarB2 = b(eiesVar.d, dzeg.a, sparseArray);
            if (eievVarB2.b()) {
                long jLongValue = ((Long) eievVarB2.a()).longValue();
                fejrVar.copyOnWrite();
                fejt fejtVar13 = (fejt) fejrVar.instance;
                fejtVar13.b |= 2048;
                fejtVar13.n = jLongValue;
            }
            eiev eievVarB3 = b(eiesVar.d, dzeg.b, sparseArray);
            if (eievVarB3.b()) {
                long jLongValue2 = ((Long) eievVarB3.a()).longValue();
                fejrVar.copyOnWrite();
                fejt fejtVar14 = (fejt) fejrVar.instance;
                fejtVar14.b |= 4096;
                fejtVar14.o = jLongValue2;
            }
            Duration durationOfMillis = Duration.ofMillis(eiesVar.f + eiesVar.h);
            if (durationOfNanos.compareTo(durationOfMillis) < 0) {
                durationOfNanos = durationOfMillis;
            }
            ekhx ekhxVarA = eigw.a((eiez) sparseArray.get(eiesVar.d, eiey.a));
            if (ekhxVarA != null && !ekhxVarA.isEmpty()) {
                fejrVar.copyOnWrite();
                fejt fejtVar15 = (fejt) fejrVar.instance;
                evta evtaVar = fejtVar15.p;
                if (!evtaVar.c()) {
                    fejtVar15.p = evsn.mutableCopy(evtaVar);
                }
                evpz.addAll(ekhxVarA, fejtVar15.p);
            }
            ekfwVar.h((fejt) fejrVar.build());
        }
        feju fejuVar = (feju) fejw.a.createBuilder();
        long jB = eims.b(eiiiVar);
        fejuVar.copyOnWrite();
        fejw fejwVar2 = (fejw) fejuVar.instance;
        fejwVar2.b |= 1;
        fejwVar2.c = jB;
        boolean z4 = eilzVar.c;
        fejuVar.copyOnWrite();
        fejw fejwVar3 = (fejw) fejuVar.instance;
        fejwVar3.b |= 32;
        fejwVar3.i = z4;
        ekgb ekgbVarG = ekfwVar.g();
        fejuVar.copyOnWrite();
        fejw fejwVar4 = (fejw) fejuVar.instance;
        evtg evtgVar = fejwVar4.d;
        if (!evtgVar.c()) {
            fejwVar4.d = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(ekgbVarG, fejwVar4.d);
        if ((eiiiVar.b & 4) != 0) {
            evvp evvpVarC = evxc.c(eiiiVar.f);
            fejuVar.copyOnWrite();
            fejw fejwVar5 = (fejw) fejuVar.instance;
            evvpVarC.getClass();
            fejwVar5.e = evvpVarC;
            fejwVar5.b |= 2;
        }
        int i8 = eiiiVar.b;
        if ((i8 & 8) != 0 || (i8 & 16) != 0) {
            evrj evrjVarA4 = evwz.a(Duration.ofMillis(eiiiVar.g).plusNanos(eiiiVar.h));
            fejuVar.copyOnWrite();
            fejw fejwVar6 = (fejw) fejuVar.instance;
            evrjVarA4.getClass();
            fejwVar6.f = evrjVarA4;
            fejwVar6.b |= 4;
        }
        if ((eiiiVar.b & 64) != 0) {
            int iA2 = eiih.a(eiiiVar.j);
            if (iA2 == 0) {
                iA2 = 1;
            }
            int i9 = iA2 - 1;
            int i10 = i9 != 0 ? i9 != 1 ? 3 : 2 : 1;
            fejuVar.copyOnWrite();
            fejw fejwVar7 = (fejw) fejuVar.instance;
            fejwVar7.h = i10 - 1;
            fejwVar7.b |= 16;
        }
        eice eiceVar = eiiiVar.i;
        if (eiceVar == null) {
            eiceVar = eice.a;
        }
        fejl fejlVar = (fejl) fejq.a.createBuilder();
        if ((eiceVar.b & 1) != 0) {
            fejo fejoVar = (fejo) fejp.a.createBuilder();
            eicd eicdVar = eiceVar.c;
            if (eicdVar == null) {
                eicdVar = eicd.a;
            }
            int i11 = eicdVar.c;
            fejoVar.copyOnWrite();
            fejp fejpVar = (fejp) fejoVar.instance;
            fejpVar.b |= 1;
            fejpVar.c = i11;
            fejp fejpVar2 = (fejp) fejoVar.build();
            fejlVar.copyOnWrite();
            fejq fejqVar = (fejq) fejlVar.instance;
            fejpVar2.getClass();
            fejqVar.c = fejpVar2;
            fejqVar.b |= 1;
            z = true;
        } else {
            z = false;
        }
        if ((eiceVar.b & 2) == 0) {
            if (!z) {
                optionalEmpty = Optional.empty();
            }
            if (optionalEmpty.isPresent()) {
                Object obj = optionalEmpty.get();
                fejuVar.copyOnWrite();
                fejw fejwVar8 = (fejw) fejuVar.instance;
                fejwVar8.g = (fejq) obj;
                fejwVar8.b |= 8;
            }
            f = eilzVar.d;
            if (f > 0.0f) {
                fejuVar.copyOnWrite();
                fejw fejwVar9 = (fejw) fejuVar.instance;
                fejwVar9.b |= 64;
                fejwVar9.j = f;
            }
            fejwVar = (fejw) fejuVar.build();
            if (fejwVar == null) {
                return new eilx(fejwVar, new dzfh(str), eiiiVar.e.size() == 1 && Duration.ofMillis(eiiiVar.g).plusNanos((long) eiiiVar.h).equals(durationOfNanos) && (eiiiVar.b & 32) == 0);
            }
            throw new NullPointerException("Null traceRecord");
        }
        fejm fejmVar = (fejm) fejn.a.createBuilder();
        eicb eicbVar = eiceVar.d;
        if (eicbVar == null) {
            eicbVar = eicb.a;
        }
        evrj evrjVarD2 = evwy.d(eicbVar.c);
        fejmVar.copyOnWrite();
        fejn fejnVar = (fejn) fejmVar.instance;
        evrjVarD2.getClass();
        fejnVar.c = evrjVarD2;
        fejnVar.b |= 1;
        eicb eicbVar2 = eiceVar.d;
        if (eicbVar2 == null) {
            eicbVar2 = eicb.a;
        }
        int i12 = eicbVar2.d;
        fejmVar.copyOnWrite();
        fejn fejnVar2 = (fejn) fejmVar.instance;
        fejnVar2.b |= 2;
        fejnVar2.d = i12;
        fejn fejnVar3 = (fejn) fejmVar.build();
        fejlVar.copyOnWrite();
        fejq fejqVar2 = (fejq) fejlVar.instance;
        fejnVar3.getClass();
        fejqVar2.d = fejnVar3;
        fejqVar2.b |= 2;
        optionalEmpty = Optional.of((fejq) fejlVar.build());
        if (optionalEmpty.isPresent()) {
        }
        f = eilzVar.d;
        if (f > 0.0f) {
        }
        fejwVar = (fejw) fejuVar.build();
        if (fejwVar == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static eiev b(int i, eiew eiewVar, SparseArray sparseArray) {
        return eiez.j(eiewVar, (eiez) sparseArray.get(i, eiey.a));
    }
}
