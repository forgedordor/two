package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwqm implements egyi {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/info/E2eeInfoDataSource");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final bwvf g;
    private final fdjx h;
    private final fcyh i;
    private final cogw j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwqm(fdjx fdjxVar, fcyh fcyhVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, cogw cogwVar, fcsu fcsuVar5, bwvf bwvfVar) {
        this.h = fdjxVar;
        this.i = fcyhVar;
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.j = cogwVar;
        this.f = fcsuVar5;
        this.g = bwvfVar;
        if ((bwvfVar.b & 2) == 0) {
            throw new IllegalArgumentException("Fetching e2ee capabilities should not have been triggered without providing self identity.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egyi
    public final eopy a() {
        return auvw.j(this.h, new bwql(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egyi
    public final /* bridge */ /* synthetic */ ListenableFuture b() {
        return auvw.c(this.h, fcyi.a, fdjz.a, new bwqe(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egyi
    public final /* bridge */ /* synthetic */ Object c() {
        return bwuu.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(List list, fcxy fcxyVar) throws Throwable {
        bwqh bwqhVar;
        if (fcxyVar instanceof bwqh) {
            bwqhVar = (bwqh) fcxyVar;
            int i = bwqhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwqhVar.c = i - Integer.MIN_VALUE;
            } else {
                bwqhVar = new bwqh(this, fcxyVar);
            }
        }
        Object objA = bwqhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwqhVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.i);
            bwqg bwqgVar = new bwqg(null, this, list);
            bwqhVar.c = 1;
            objA = fdin.a(fcyhVarA, bwqgVar, bwqhVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object e(fcxy fcxyVar) {
        bwvf bwvfVar = this.g;
        int i = bwvfVar.c;
        if (i == 2) {
            return fdin.a(eicg.a(this.i), new bwqi(null, this), fcxyVar);
        }
        if (i != 1) {
            throw new IllegalArgumentException("Request should have either conversationId or a list of MessagingIdentity.");
        }
        evtg evtgVar = ((bwve) bwvfVar.d).b;
        evtgVar.getClass();
        return evtgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(List list, fcxy fcxyVar) throws Throwable {
        bwqj bwqjVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof bwqj) {
            bwqjVar = (bwqj) fcxyVar;
            int i = bwqjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwqjVar.c = i - Integer.MIN_VALUE;
            } else {
                bwqjVar = new bwqj(this, fcxyVar);
            }
        }
        Object obj = bwqjVar.a;
        Object obj2 = fcyl.a;
        int i2 = bwqjVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!eicg.b(bwqjVar.u())) {
                throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
            }
            eieu eieuVarH = eiiy.h("E2eeInfoDataSource#getRegistrations");
            try {
                bwqjVar.d = eieuVarH;
                bwqjVar.c = 1;
                Object objG = g(list, bwqjVar);
                if (objG == obj2) {
                    return obj2;
                }
                obj = objG;
                eieuVar = eieuVarH;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = bwqjVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        egyh egyhVar = (egyh) obj;
        fczl.a(eieuVar, null);
        return egyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r15v23. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v1. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r2v17. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r5v1. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010a A[LOOP:0: B:33:0x0104->B:35:0x010a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v0, types: [bwqm] */
    /* JADX WARN: Type inference failed for: r14v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.Iterable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(List list, fcxy fcxyVar) throws Throwable {
        bwqk bwqkVar;
        Object obj;
        ArrayList arrayList;
        ?? r14;
        evtg evtgVar;
        if (fcxyVar instanceof bwqk) {
            bwqkVar = (bwqk) fcxyVar;
            int i = bwqkVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwqkVar.e = i - Integer.MIN_VALUE;
            } else {
                bwqkVar = new bwqk(this, fcxyVar);
            }
        }
        Object objA = bwqkVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = bwqkVar.e;
        if (i2 == 0) {
            fctl.b(objA);
            ArrayList arrayList2 = new ArrayList(fcva.p(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((aubq) it.next()).d);
            }
            bwqkVar.a = list;
            bwqkVar.b = arrayList2;
            bwqkVar.e = 1;
            Object objD = d(arrayList2, bwqkVar);
            if (objD != fcylVar) {
                obj = list;
                arrayList = arrayList2;
                objA = objD;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = bwqkVar.a;
            fctl.b(objA);
            r14 = obj2;
            Map map = (Map) objA;
            bwvg bwvgVar = (bwvg) bwvh.a.createBuilder();
            bwvgVar.getClass();
            DesugarCollections.unmodifiableList(((bwvh) bwvgVar.instance).b).getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p((Iterable) r14, 10)), 16));
            for (Object obj3 : r14) {
                linkedHashMap.put(obj3, (bkvw) map.get(((aubq) obj3).d));
            }
            ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                aubq aubqVar = (aubq) entry.getKey();
                bkvw bkvwVar = (bkvw) entry.getValue();
                bwuy bwuyVar = (bwuy) bwvb.b.createBuilder();
                bwuyVar.getClass();
                aubqVar.getClass();
                bwuyVar.copyOnWrite();
                bwvb bwvbVar = (bwvb) bwuyVar.instance;
                bwvbVar.d = aubqVar;
                bwvbVar.c |= 1;
                new evsz(bwvbVar.e, bwvb.a);
                fcww fcwwVar = new fcww((byte[]) null);
                if (bkvwVar != null) {
                    if (bkvwVar.j()) {
                        fcwwVar.add(bwva.ONE_ON_ONE_ENCRYPTION);
                    }
                    if (bkvwVar.k()) {
                        fcwwVar.add(bwva.GROUP_ENCRYPTION);
                    }
                }
                if (fcwwVar.isEmpty()) {
                    fcwwVar.add(bwva.NONE);
                }
                List listA = fcva.a(fcwwVar);
                listA.getClass();
                bwuyVar.copyOnWrite();
                bwvb bwvbVar2 = (bwvb) bwuyVar.instance;
                evsx evsxVar = bwvbVar2.e;
                if (!evsxVar.c()) {
                    bwvbVar2.e = evsn.mutableCopy(evsxVar);
                }
                Iterator it2 = listA.iterator();
                while (it2.hasNext()) {
                    bwvbVar2.e.h(((bwva) it2.next()).e);
                }
                evsn evsnVarBuild = bwuyVar.build();
                evsnVarBuild.getClass();
                arrayList3.add((bwvb) evsnVarBuild);
            }
            bwvgVar.copyOnWrite();
            bwvh bwvhVar = (bwvh) bwvgVar.instance;
            evtgVar = bwvhVar.b;
            if (!evtgVar.c()) {
                bwvhVar.b = evsn.mutableCopy(evtgVar);
            }
            evpz.addAll(arrayList3, bwvhVar.b);
            evsn evsnVarBuild2 = bwvgVar.build();
            evsnVarBuild2.getClass();
            return egyh.a((bwvh) evsnVarBuild2, this.j.f());
        }
        ?? r142 = bwqkVar.b;
        obj = bwqkVar.a;
        fctl.b(objA);
        arrayList = r142;
        List list2 = (List) objA;
        ArrayList arrayList4 = new ArrayList(fcva.p(list2, 10));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((btmj) it3.next()).m());
        }
        if (!arrayList4.containsAll(arrayList)) {
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleE2eeEtouffee");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/info/E2eeInfoDataSource", "getRegistrationsInSpan", 166, "E2eeInfoDataSource.kt")).q("E2eeInfoDataSource#getRegistrations CacheMiss");
            return egyh.a;
        }
        ekrw ekrwVarE2 = a.e();
        ekrwVarE2.X(eksq.a, "BugleE2eeEtouffee");
        ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/info/E2eeInfoDataSource", "getRegistrationsInSpan", 157, "E2eeInfoDataSource.kt")).q("E2eeInfoDataSource#getRegistrations CacheHit");
        bwqkVar.a = obj;
        bwqkVar.b = null;
        bwqkVar.e = 2;
        objA = fdin.a(eicg.a(this.i), new bwqf(null, this, arrayList), bwqkVar);
        if (objA != fcylVar) {
            r14 = obj;
            Map map2 = (Map) objA;
            bwvg bwvgVar2 = (bwvg) bwvh.a.createBuilder();
            bwvgVar2.getClass();
            DesugarCollections.unmodifiableList(((bwvh) bwvgVar2.instance).b).getClass();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p((Iterable) r14, 10)), 16));
            while (r14.hasNext()) {
            }
            ArrayList arrayList32 = new ArrayList(linkedHashMap2.size());
            while (r15.hasNext()) {
            }
            bwvgVar2.copyOnWrite();
            bwvh bwvhVar2 = (bwvh) bwvgVar2.instance;
            evtgVar = bwvhVar2.b;
            if (!evtgVar.c()) {
            }
            evpz.addAll(arrayList32, bwvhVar2.b);
            evsn evsnVarBuild22 = bwvgVar2.build();
            evsnVarBuild22.getClass();
            return egyh.a((bwvh) evsnVarBuild22, this.j.f());
        }
        return fcylVar;
    }
}
