package defpackage;

import j$.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anyj implements anpj {
    public static final eksp a = eksp.c("BugleRecipients");
    public final Set b;
    public final cqtq c;
    private final awlc d;
    private final aswq e;
    private final cqtp f;
    private final fdjx g;
    private final cogw h;
    private final ekgb i;
    private final Duration j;
    private final awhf k;
    private final aszw l;
    private final aszw m;
    private final asxy n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anyj(awlc awlcVar, aswq aswqVar, cqtp cqtpVar, fdjx fdjxVar, cogw cogwVar, ekgb ekgbVar, Duration duration) {
        awlcVar.getClass();
        cqtpVar.getClass();
        fdjxVar.getClass();
        cogwVar.getClass();
        ekgbVar.getClass();
        this.d = awlcVar;
        this.e = aswqVar;
        this.f = cqtpVar;
        this.g = fdjxVar;
        this.h = cogwVar;
        this.i = ekgbVar;
        this.j = duration;
        this.k = new anyi(this);
        ArrayList arrayList = new ArrayList();
        for (Object obj : ekgbVar) {
            if (((alqm) obj).e().isPresent()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((aubq) ((alqm) it.next()).e().get());
        }
        this.b = fcva.av(arrayList2);
        this.c = this.f.a(new anyd(this.d, this.k));
        aszs aszsVar = new aszs();
        aszsVar.c(this.j);
        aszsVar.b(this.j);
        aszw aszwVarA = aszsVar.a();
        this.l = aszwVarA;
        aszs aszsVar2 = new aszs();
        aszsVar2.c(this.j);
        aszsVar2.b(this.j);
        aszw aszwVarA2 = aszsVar2.a();
        this.m = aszwVarA2;
        aswq aswqVar2 = this.e;
        aszwVarA.getClass();
        this.n = aswqVar2.a(aszwVarA, aszwVarA2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final cquc a(final anpi anpiVar) {
        return this.c.a(new cqtk() { // from class: anya
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqtk
            public final eiju a(Object obj) {
                eksp ekspVar = anyj.a;
                return anpiVar.a();
            }
        }, "BatchRcsCapabilitiesWithValidityWindowSupplierFactory::register", "BatchRcsCapabilitiesWithValidityWindowSupplierFactory::callback", "BatchRcsCapabilitiesWithValidityWindowSupplierFactory::unregister");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final eiju b() {
        return auvw.c(this.g, fcyi.a, fdjz.a, new anye(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final /* bridge */ /* synthetic */ Object c() {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v17, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) {
        anyf anyfVar;
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        if (fcxyVar instanceof anyf) {
            anyfVar = (anyf) fcxyVar;
            int i = anyfVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                anyfVar.e = i - Integer.MIN_VALUE;
            } else {
                anyfVar = new anyf(this, fcxyVar);
            }
        }
        Object objC = anyfVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = anyfVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            eksl ekslVar = (eksl) a.h();
            ekgb ekgbVar = this.i;
            ekslVar.t("Retrieving RCS Capabilities in batch from Storage for identities: %s", fcva.aF(ekgbVar, ", ", null, null, new fdap() { // from class: anyc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    alqm alqmVar = (alqm) obj;
                    alqmVar.getClass();
                    String strC = cqcv.c(alqmVar);
                    strC.getClass();
                    return strC;
                }
            }, 30));
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : ekgbVar) {
                if (((alqm) obj).e().isPresent()) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : ekgbVar) {
                if (((alqm) obj2).e().isEmpty()) {
                    arrayList3.add(obj2);
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(arrayList2, 10)), 16));
            for (Object obj3 : arrayList2) {
                linkedHashMap2.put((aubq) ((alqm) obj3).e().get(), obj3);
            }
            ArrayList arrayList4 = new ArrayList(fcva.p(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList4.add((aubq) ((alqm) it.next()).e().get());
            }
            eiju eijuVarA = this.n.a(arrayList4);
            anyfVar.a = arrayList3;
            anyfVar.b = linkedHashMap2;
            anyfVar.e = 1;
            objC = fdxs.c(eijuVarA, anyfVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            arrayList = arrayList3;
            linkedHashMap = linkedHashMap2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj4 = anyfVar.b;
            Object obj5 = anyfVar.a;
            fctl.b(objC);
            arrayList = obj5;
            linkedHashMap = obj4;
        }
        Set<Map.Entry> setEntrySet = ((Map) objC).entrySet();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            aubq aubqVar = (aubq) entry.getKey();
            asts astsVar = (asts) entry.getValue();
            alqm alqmVar = (alqm) linkedHashMap.get(aubqVar);
            if (alqmVar == null) {
                Objects.toString(aubqVar);
                throw new IllegalStateException("Missing MessagingIdentity for endpoint: ".concat(String.valueOf(aubqVar)));
            }
            fcti fctiVar = new fcti(alqmVar, awhq.c(astsVar, astsVar.b().plus(this.j).compareTo(this.h.f()) > 0));
            linkedHashMap3.put(fctiVar.a, fctiVar.b);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(arrayList, 10)), 16));
        for (Object obj6 : arrayList) {
            linkedHashMap4.put(obj6, awhp.e());
        }
        Map mapJ = fcwa.j(linkedHashMap3, linkedHashMap4);
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(fcwa.a(mapJ.size()));
        for (Map.Entry entry2 : mapJ.entrySet()) {
            linkedHashMap5.put(entry2.getKey(), anzd.a((awhp) entry2.getValue()));
        }
        return ekfv.e(fcwa.l(linkedHashMap5));
    }
}
