package defpackage;

import j$.time.Duration;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbkq {
    public final cogw d;
    public final cbhp e;
    public final egsh f;
    public final cbbl g;
    public final fdjx h;
    private final cbcz j;
    private final fcsu k;
    public static final cbjv a = new cbjv();
    private static final cqce i = cqce.g("BugleWorkQueue", "WorkQueueWorkManagerTableJanitorTask");
    public static final cczv b = cdag.i(cdag.b, "thorough_pwq_check_frequency", 0.0f);
    public static final Set c = fcwm.d(qbo.a, qbo.b, qbo.e);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbkq(cogw cogwVar, cbcz cbczVar, cbhp cbhpVar, egsh egshVar, cbbl cbblVar, fcsu fcsuVar, fdjx fdjxVar, fdjx fdjxVar2) {
        cogwVar.getClass();
        cbczVar.getClass();
        cbhpVar.getClass();
        egshVar.getClass();
        cbblVar.getClass();
        fcsuVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        this.d = cogwVar;
        this.j = cbczVar;
        this.e = cbhpVar;
        this.f = egshVar;
        this.g = cbblVar;
        this.k = fcsuVar;
        this.h = fdjxVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cbka cbkaVar;
        if (fcxyVar instanceof cbka) {
            cbkaVar = (cbka) fcxyVar;
            int i2 = cbkaVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cbkaVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cbkaVar = new cbka(this, fcxyVar);
            }
        }
        Object objA = cbkaVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = cbkaVar.c;
        if (i3 == 0) {
            fctl.b(objA);
            cbjv cbjvVar = a;
            cbkd cbkdVar = new cbkd(this, null);
            cbkaVar.c = 1;
            objA = cbjvVar.a(cbkdVar, cbkaVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        Set set = ((cbjx) objA).a;
        if (set.isEmpty()) {
            i.p("No queues have failed workmanager tasks");
            return objA;
        }
        cqbd cqbdVarB = i.b();
        cqbdVarB.I("Identified queues with failed workmanager tasks");
        cqbdVarB.y("count", set.size());
        cqbdVarB.r();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        cbke cbkeVar;
        if (fcxyVar instanceof cbke) {
            cbkeVar = (cbke) fcxyVar;
            int i2 = cbkeVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cbkeVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cbkeVar = new cbke(this, fcxyVar);
            }
        }
        Object objA = cbkeVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = cbkeVar.c;
        if (i3 == 0) {
            fctl.b(objA);
            cbjv cbjvVar = a;
            cbkg cbkgVar = new cbkg(this, null);
            cbkeVar.c = 1;
            objA = cbjvVar.a(cbkgVar, cbkeVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        Set set = ((cbjx) objA).a;
        if (set.isEmpty()) {
            i.p("No queues are missing from the work_queue_work_manager table");
            return objA;
        }
        cqbd cqbdVarB = i.b();
        cqbdVarB.I("Identified queues missing from the work_queue_work_manager table");
        cqbdVarB.y("count", set.size());
        cqbdVarB.r();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        cbkh cbkhVar;
        if (fcxyVar instanceof cbkh) {
            cbkhVar = (cbkh) fcxyVar;
            int i2 = cbkhVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cbkhVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cbkhVar = new cbkh(this, fcxyVar);
            }
        }
        Object objA = cbkhVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = cbkhVar.c;
        if (i3 == 0) {
            fctl.b(objA);
            cbjv cbjvVar = a;
            cbkk cbkkVar = new cbkk(this, null);
            cbkhVar.c = 1;
            objA = cbjvVar.a(cbkkVar, cbkhVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        Set set = ((cbjx) objA).a;
        if (set.isEmpty()) {
            i.p("No queues have null workmanager uuids");
            return objA;
        }
        cqbd cqbdVarB = i.b();
        cqbdVarB.I("Identified queues with null workmanager uuids");
        cqbdVarB.y("count", set.size());
        cqbdVarB.r();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r2v18. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r5v41, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(cbjy cbjyVar, fcxy fcxyVar) {
        cbkp cbkpVar;
        long epochMilli;
        Map mapH;
        String str;
        LinkedHashMap linkedHashMap;
        long jNanoTime;
        long j;
        LinkedHashMap linkedHashMap2;
        Iterator it;
        cbjy cbjyVar2 = cbjyVar;
        if (fcxyVar instanceof cbkp) {
            cbkpVar = (cbkp) fcxyVar;
            int i2 = cbkpVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cbkpVar.f = i2 - Integer.MIN_VALUE;
            } else {
                cbkpVar = new cbkp(this, fcxyVar);
            }
        }
        Object obj = cbkpVar.d;
        fcyl fcylVar = fcyl.a;
        int i3 = cbkpVar.f;
        if (i3 == 0) {
            fctl.b(obj);
            epochMilli = this.d.f().toEpochMilli();
            fdjx fdjxVar = this.h;
            fcyi fcyiVar = fcyi.a;
            fdjz fdjzVar = fdjz.a;
            mapH = fcwa.h(new fcti("UnscheduledQueues", fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new cbkm(null, this))));
            if (cbjyVar2 == cbjy.b) {
                mapH.put("UnscheduledWorkItems", fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new cbkn(null, this)));
                mapH.put("FailedWorkManagerTasks", fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new cbko(null, this)));
            }
            Collection collectionValues = mapH.values();
            cbkpVar.a = cbjyVar2;
            cbkpVar.b = mapH;
            cbkpVar.c = epochMilli;
            cbkpVar.f = 1;
            if (fdii.a(collectionValues, cbkpVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = cbkpVar.c;
                it = (Iterator) cbkpVar.b;
                ?? r5 = (Map) cbkpVar.a;
                fctl.b(obj);
                linkedHashMap2 = r5;
                while (it.hasNext()) {
                    eiju eijuVarB = this.j.b((cbdg) it.next());
                    eijuVarB.getClass();
                    cbkpVar.a = linkedHashMap2;
                    cbkpVar.b = it;
                    cbkpVar.c = j;
                    cbkpVar.f = 2;
                    if (fdxs.c(eijuVarB, cbkpVar) == fcylVar) {
                        return fcylVar;
                    }
                }
                linkedHashMap = linkedHashMap2;
                jNanoTime = j;
                Duration durationOfSeconds = Duration.ofSeconds(fdhi.h(fdhk.g(System.nanoTime() - jNanoTime, fdhl.a)), fdhi.d(r2));
                durationOfSeconds.getClass();
                return new cbjw(linkedHashMap, durationOfSeconds);
            }
            epochMilli = cbkpVar.c;
            Map map = (Map) cbkpVar.b;
            cbjy cbjyVar3 = (cbjy) cbkpVar.a;
            fctl.b(obj);
            mapH = map;
            cbjyVar2 = cbjyVar3;
        }
        long epochMilli2 = this.d.f().toEpochMilli();
        fcsu fcsuVar = this.k;
        ains ainsVar = (ains) fcsuVar.b();
        int iOrdinal = cbjyVar2.ordinal();
        if (iOrdinal == 0) {
            str = "Bugle.Pwq.WorkQueueWorkManagerTableJanitorTask.Execution.QuickCheck.Latency";
        } else {
            if (iOrdinal != 1) {
                throw new fctg();
            }
            str = "Bugle.Pwq.WorkQueueWorkManagerTableJanitorTask.Execution.InDepth.Latency";
        }
        ainsVar.g(str, epochMilli2 - epochMilli);
        linkedHashMap = new LinkedHashMap(fcwa.a(mapH.size()));
        for (Map.Entry entry : mapH.entrySet()) {
            linkedHashMap.put(entry.getKey(), (cbjx) ((fdkf) entry.getValue()).d());
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (!((cbjx) entry2.getValue()).a.isEmpty()) {
                ((ains) fcsuVar.b()).e("Bugle.Pwq.WorkQueueWorkManagerTableJanitorTask.Step." + entry2.getKey() + ".Count", ((cbjx) entry2.getValue()).a.size());
            }
        }
        Collection collectionValues2 = linkedHashMap.values();
        ArrayList arrayList = new ArrayList(fcva.p(collectionValues2, 10));
        Iterator it2 = collectionValues2.iterator();
        while (it2.hasNext()) {
            arrayList.add(((cbjx) it2.next()).a);
        }
        final Set setAv = fcva.av(fcva.q(arrayList));
        String[] strArr = cbjq.a;
        cbjf cbjfVar = new cbjf();
        cbjfVar.f("deleteAssociationsForQueues");
        cbjfVar.c(new Function() { // from class: cbjr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                cbjp cbjpVar = (cbjp) obj2;
                cbjv cbjvVar = cbkq.a;
                cbjpVar.c(setAv);
                return cbjpVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int iD = cbjfVar.d();
        if (iD != setAv.size()) {
            cqbd cqbdVarE = i.e();
            cqbdVarE.I("Could not delete all invalid work_queue_work_manager rows");
            cqbdVarE.y("expected", setAv.size());
            cqbdVarE.y("actual", iD);
            cqbdVarE.r();
        }
        cbfd cbfdVarA = cbfi.a();
        cbfdVarA.A("WorkQueueWorkManagerTableJanitorTask#listLatestEntryIdsInQueues");
        cbfdVarA.n(new dqxl("min(_id)", new Object[0]), "min_id");
        cbfdVarA.e(new Function() { // from class: cbjs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                cbfh cbfhVar = (cbfh) obj2;
                cbjv cbjvVar = cbkq.a;
                cbfhVar.h(setAv);
                return cbfhVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        cbfdVarA.w(cbfi.c.f);
        ekgb ekgbVarZ = cbfdVarA.b().z();
        ekgbVarZ.getClass();
        final ArrayList arrayList2 = new ArrayList(fcva.p(ekgbVarZ, 10));
        Iterator it3 = ekgbVarZ.iterator();
        while (it3.hasNext()) {
            String strAz = ((cbdg) it3.next()).az("min_id");
            strAz.getClass();
            arrayList2.add(Long.valueOf(Long.parseLong(strAz)));
        }
        cbfd cbfdVarA2 = cbfi.a();
        cbfdVarA2.A("WorkQueueWorkManagerTableJanitorTask#listLatestEntriesInQueues");
        cbfdVarA2.e(new Function() { // from class: cbjt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                cbfh cbfhVar = (cbfh) obj2;
                cbjv cbjvVar = cbkq.a;
                cbfhVar.d(arrayList2);
                return cbfhVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        ekgb ekgbVarZ2 = cbfdVarA2.b().z();
        ekgbVarZ2.getClass();
        long j2 = fdhi.a;
        jNanoTime = System.nanoTime();
        if (ekgbVarZ2.isEmpty()) {
            i.p("Found no broken work items");
            Duration durationOfSeconds2 = Duration.ofSeconds(fdhi.h(fdhk.g(System.nanoTime() - jNanoTime, fdhl.a)), fdhi.d(r2));
            durationOfSeconds2.getClass();
            return new cbjw(linkedHashMap, durationOfSeconds2);
        }
        i.r("Re-scheduling " + ekgbVarZ2.size() + " broken items");
        j = jNanoTime;
        linkedHashMap2 = linkedHashMap;
        it = ekgbVarZ2.iterator();
        while (it.hasNext()) {
        }
        linkedHashMap = linkedHashMap2;
        jNanoTime = j;
        Duration durationOfSeconds22 = Duration.ofSeconds(fdhi.h(fdhk.g(System.nanoTime() - jNanoTime, fdhl.a)), fdhi.d(r2));
        durationOfSeconds22.getClass();
        return new cbjw(linkedHashMap, durationOfSeconds22);
    }
}
