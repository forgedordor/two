package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxrv implements bxrp {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/search/appsearch/AppSearchIndexerImpl");
    public final fcsu b;
    public final fcsu c;
    private final fdjx d;
    private final fcsu e;
    private final eizx f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxrv(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.d = fdjxVar;
        this.e = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.f = new eizx();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int f(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1859676397) {
            if (iHashCode != -1675388953) {
                if (iHashCode == 904474787 && str.equals("Conversation")) {
                    return 2;
                }
            } else if (str.equals("Message")) {
                return 1;
            }
        } else if (str.equals("Participant")) {
            return 3;
        }
        throw new IllegalStateException("Unsupported namespace: ".concat(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxrp
    public final eiju a(bxsi bxsiVar) {
        if (!craf.f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        fdjx fdjxVar = this.d;
        return auvw.a(ejaa.a(fdjy.b(eicg.a(fdjxVar.hE())), this.f, new bxrq(null, this, bxsiVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxrp
    public final eiju b(bxsh bxshVar) {
        if (!craf.f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        fdjx fdjxVar = this.d;
        return auvw.a(ejaa.a(fdjy.b(eicg.a(fdjxVar.hE())), this.f, new bxrs(null, this, bxshVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxrp
    public final eiju c() {
        if (!craf.f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        fdjx fdjxVar = this.d;
        return auvw.a(ejaa.a(fdjy.b(eicg.a(fdjxVar.hE())), this.f, new bxrt(null, this)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a9, code lost:
    
        if (r9 == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Collection collection, fcxy fcxyVar) {
        bxrr bxrrVar;
        agh aghVarA;
        dzub dzubVarA;
        if (fcxyVar instanceof bxrr) {
            bxrrVar = (bxrr) fcxyVar;
            int i = bxrrVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bxrrVar.d = i - Integer.MIN_VALUE;
            } else {
                bxrrVar = new bxrr(this, fcxyVar);
            }
        }
        Object objA = bxrrVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = bxrrVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            agg aggVar = new agg();
            lcg.i(collection);
            aggVar.b();
            ArrayList arrayList = new ArrayList(collection.size());
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(afv.f(it.next()));
            }
            aggVar.c(arrayList);
            aghVarA = aggVar.a();
            dzubVarA = ((byav) this.e.b()).a();
            bxtq bxtqVar = (bxtq) this.b.b();
            bxrrVar.a = aghVarA;
            bxrrVar.e = dzubVarA;
            bxrrVar.d = 1;
            objA = bxtqVar.a(bxrrVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dzubVarA = (dzub) bxrrVar.a;
            fctl.b(objA);
            aet aetVar = (aet) objA;
            byav byavVar = (byav) this.e.b();
            dzubVarA.getClass();
            byavVar.a.f(dzubVarA, new dzfh("AppSearchIndexablesUpdateLatency"), null, dzua.SUCCESS);
            aetVar.getClass();
            return aetVar;
        }
        dzubVarA = bxrrVar.e;
        aghVarA = (agh) bxrrVar.a;
        fctl.b(objA);
        ListenableFuture listenableFutureA = ((dvbf) objA).a(aghVarA);
        listenableFutureA.getClass();
        bxrrVar.a = dzubVarA;
        bxrrVar.e = null;
        bxrrVar.d = 2;
        objA = fdxs.c(listenableFutureA, bxrrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0084, code lost:
    
        if (r8 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(bxsh bxshVar, fcxy fcxyVar) {
        bxru bxruVar;
        agj agjVarA;
        dzub dzubVarA;
        if (fcxyVar instanceof bxru) {
            bxruVar = (bxru) fcxyVar;
            int i = bxruVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bxruVar.d = i - Integer.MIN_VALUE;
            } else {
                bxruVar = new bxru(this, fcxyVar);
            }
        }
        Object objA = bxruVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = bxruVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            agi agiVar = new agi(bxshVar.a);
            agiVar.b(bxshVar.b);
            agjVarA = agiVar.a();
            dzubVarA = ((byav) this.e.b()).a();
            bxtq bxtqVar = (bxtq) this.b.b();
            bxruVar.a = agjVarA;
            bxruVar.e = dzubVarA;
            bxruVar.d = 1;
            objA = bxtqVar.a(bxruVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dzubVarA = (dzub) bxruVar.a;
            fctl.b(objA);
            aet aetVar = (aet) objA;
            byav byavVar = (byav) this.e.b();
            dzubVarA.getClass();
            byavVar.a.f(dzubVarA, new dzfh("AppSearchIndexablesRemoveLatency"), null, dzua.SUCCESS);
            aetVar.getClass();
            return aetVar;
        }
        dzubVarA = bxruVar.e;
        agjVarA = (agj) bxruVar.a;
        fctl.b(objA);
        ListenableFuture listenableFutureB = ((dvbf) objA).b(agjVarA);
        bxruVar.a = dzubVarA;
        bxruVar.e = null;
        bxruVar.d = 2;
        objA = fdxs.c(listenableFutureB, bxruVar);
    }
}
