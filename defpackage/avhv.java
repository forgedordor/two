package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avhv extends cayv {
    public static final eksp a = eksp.c("BugleContacts");
    public final cmfo b;
    public final avgo c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final byeq h;
    private final fdjx i;
    private final avdr j;
    private final avjf k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avhv(fdjx fdjxVar, byeq byeqVar, cmfo cmfoVar, avdr avdrVar, avgo avgoVar, avjf avjfVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        fdjxVar.getClass();
        byeqVar.getClass();
        cmfoVar.getClass();
        avdrVar.getClass();
        avjfVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.i = fdjxVar;
        this.h = byeqVar;
        this.b = cmfoVar;
        this.j = avdrVar;
        this.c = avgoVar;
        this.k = avjfVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        Object objE = avbs.f.e();
        objE.getClass();
        caxzVarL.c(((Number) objE).intValue());
        caxzVarL.f(pza.a);
        Object objE2 = avbs.g.e();
        objE2.getClass();
        caxzVarL.g(((Number) objE2).longValue());
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("ScheduleContactsImportHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = evrl.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        ((evrl) evuhVar).getClass();
        return auvw.c(this.i, fcyi.a, fdjz.a, new avhu(this, cayyVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        if (r9 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00fc, code lost:
    
        if (r9 != r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fcxy fcxyVar) {
        avhr avhrVar;
        List arrayList;
        if (fcxyVar instanceof avhr) {
            avhrVar = (avhr) fcxyVar;
            int i = avhrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avhrVar.c = i - Integer.MIN_VALUE;
            } else {
                avhrVar = new avhr(this, fcxyVar);
            }
        }
        Object objC = avhrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = avhrVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (((Boolean) this.f.b()).booleanValue()) {
                avdr avdrVar = this.j;
                avhrVar.c = 1;
                objC = avdrVar.d(avhrVar);
            } else {
                avdr avdrVar2 = this.j;
                avhrVar.c = 2;
                objC = avdrVar2.c(avhrVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objC);
            List<avge> list = (List) objC;
            ((ains) this.e.b()).e("Bugle.Contacts.Sync.ImportedContacts.Count", list.size());
            ((eksl) a.h()).r("%d contacts to import", list.size());
            Object objE = avbs.i.e();
            objE.getClass();
            int iIntValue = ((Number) objE).intValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (avge avgeVar : list) {
                Long lValueOf = Long.valueOf(avgeVar.b);
                Object arrayList2 = linkedHashMap.get(lValueOf);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(lValueOf, arrayList2);
                }
                ((List) arrayList2).add(Long.valueOf(avgeVar.a));
            }
            arrayList = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                arrayList3.addAll((List) it.next());
                if (arrayList3.size() >= iIntValue) {
                    arrayList.add(arrayList3);
                    arrayList3 = new ArrayList();
                }
            }
            if (fcva.ay(arrayList3)) {
                arrayList.add(arrayList3);
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            List list2 = (List) objC;
            ((ains) this.e.b()).e("Bugle.Contacts.Sync.ImportedContacts.Count", list2.size());
            ((eksl) a.h()).r("%d contacts to import", list2.size());
            Object objE2 = avbs.i.e();
            objE2.getClass();
            arrayList = fcva.aa(list2, ((Number) objE2).intValue());
        }
        ArrayList arrayList4 = new ArrayList(fcva.p(arrayList, 10));
        int i3 = 0;
        for (Object obj : arrayList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                fcva.m();
            }
            List list3 = (List) obj;
            avgm avgmVar = (avgm) avgn.a.createBuilder();
            avgmVar.copyOnWrite();
            avgn avgnVar = (avgn) avgmVar.instance;
            evta evtaVar = avgnVar.b;
            if (!evtaVar.c()) {
                avgnVar.b = evsn.mutableCopy(evtaVar);
            }
            evpz.addAll(list3, avgnVar.b);
            avgmVar.copyOnWrite();
            ((avgn) avgmVar.instance).c = i4;
            int size = arrayList.size();
            avgmVar.copyOnWrite();
            ((avgn) avgmVar.instance).d = size;
            arrayList4.add((avgn) avgmVar.build());
            i3 = i4;
        }
        return arrayList4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(fcxy fcxyVar) throws Throwable {
        avhs avhsVar;
        if (fcxyVar instanceof avhs) {
            avhsVar = (avhs) fcxyVar;
            int i = avhsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avhsVar.c = i - Integer.MIN_VALUE;
            } else {
                avhsVar = new avhs(this, fcxyVar);
            }
        }
        Object obj = avhsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = avhsVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cmfo cmfoVar = this.b;
            final fdap fdapVar = new fdap() { // from class: avhp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    avde avdeVar = (avde) obj2;
                    eksp ekspVar = avhv.a;
                    avda avdaVar = (avda) avdeVar.toBuilder();
                    avdd avddVar = avdeVar.d;
                    if (avddVar == null) {
                        avddVar = avdd.a;
                    }
                    avdb avdbVar = (avdb) avddVar.toBuilder();
                    avdbVar.copyOnWrite();
                    ((avdd) avdbVar.instance).c = avdc.a(5);
                    avdaVar.copyOnWrite();
                    avde avdeVar2 = (avde) avdaVar.instance;
                    avdd avddVar2 = (avdd) avdbVar.build();
                    avddVar2.getClass();
                    avdeVar2.d = avddVar2;
                    avdeVar2.b |= 1;
                    return (avde) avdaVar.build();
                }
            };
            eiju eijuVarJ = cmfoVar.j(new ejvr() { // from class: avhq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj2) {
                    eksp ekspVar = avhv.a;
                    return fdapVar.invoke(obj2);
                }
            });
            avhsVar.c = 1;
            if (fdxs.c(eijuVarJ, avhsVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        this.k.b();
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        fcsu fcsuVar = this.d;
        ajfo ajfoVar = (ajfo) fcsuVar.b();
        dzfh dzfhVar = avbv.g;
        dzua dzuaVar = dzua.ERROR;
        ajfoVar.f(dzfhVar, dzuaVar);
        ((ajfo) fcsuVar.b()).f(avbv.h, dzuaVar);
        ((awlc) this.g.b()).d(new Consumer() { // from class: avhm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                avhc avhcVar = (avhc) obj;
                eksp ekspVar = avhv.a;
                avhcVar.getClass();
                avhcVar.b();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }
}
