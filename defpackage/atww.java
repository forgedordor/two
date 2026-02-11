package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atww extends cayv {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/incoming/IncomingGroupNotificationListRequestHandler");
    private final atuz b;
    private final aika c;
    private final fdjx d;
    private final awnf e;
    private final ains f;
    private final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atww(atuz atuzVar, aika aikaVar, fdjx fdjxVar, awnf awnfVar, ains ainsVar, fcsu fcsuVar) {
        aikaVar.getClass();
        fdjxVar.getClass();
        awnfVar.getClass();
        ainsVar.getClass();
        fcsuVar.getClass();
        this.b = atuzVar;
        this.c = aikaVar;
        this.d = fdjxVar;
        this.e = awnfVar;
        this.f = ainsVar;
        this.g = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final cbog m(String str) {
        caxr caxrVar = new caxr();
        caxrVar.a = String.valueOf(this.c.c(str));
        return caxrVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("IncomingGroupNotificationListRequestHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = aufr.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final String f() {
        return "incoming_chat_api_queue";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        aufr aufrVar = (aufr) evuhVar;
        aufrVar.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new atwv(this, aufrVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v15, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r10v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v19, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v12, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0 A[LOOP:0: B:33:0x00ca->B:35:0x00d0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0194 A[LOOP:3: B:57:0x018e->B:59:0x0194, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(List list, boolean z, List list2, fcxy fcxyVar) throws Throwable {
        atwt atwtVar;
        List list3;
        List list4;
        List<awpx> list5;
        boolean z2;
        LinkedHashMap linkedHashMap;
        List list6;
        LinkedHashMap linkedHashMap2;
        Iterator it;
        awos awosVarA;
        if (fcxyVar instanceof atwt) {
            atwtVar = (atwt) fcxyVar;
            int i = atwtVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                atwtVar.g = i - Integer.MIN_VALUE;
            } else {
                atwtVar = new atwt(this, fcxyVar);
            }
        }
        Object objN = atwtVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = atwtVar.g;
        if (i2 == 0) {
            fctl.b(objN);
            if (z && list2 == null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            awnf awnfVar = this.e;
            atwtVar.a = list;
            atwtVar.b = list2;
            atwtVar.d = z;
            atwtVar.g = 1;
            objN = awnfVar.n(list, true, atwtVar);
            list4 = list;
            list3 = list2;
            if (objN != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = atwtVar.d;
            Object obj = atwtVar.c;
            Object obj2 = atwtVar.b;
            Object obj3 = atwtVar.a;
            fctl.b(objN);
            list5 = obj3;
            linkedHashMap = obj;
            list6 = obj2;
            Iterable iterable = (Iterable) objN;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable, 10)), 16));
            for (Object obj4 : iterable) {
                linkedHashMap3.put(((awmp) obj4).a, obj4);
            }
            if (list6 == null) {
                linkedHashMap2 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list6, 10)), 16));
                for (Object obj5 : list6) {
                    awso awsoVar = ((audk) obj5).e;
                    if (awsoVar == null) {
                        awsoVar = awso.a;
                    }
                    awsoVar.getClass();
                    linkedHashMap2.put(awou.a(awsoVar), obj5);
                }
            } else {
                linkedHashMap2 = null;
            }
            ArrayList arrayList = new ArrayList(fcva.p(list5, 10));
            for (awpx awpxVar : list5) {
                awmp awmpVar = (awmp) fcwa.e(linkedHashMap, awpxVar);
                awmp awmpVar2 = (awmp) fcwa.e(linkedHashMap3, awpxVar);
                if (!z2) {
                    awmpVar.getClass();
                    awmpVar2.getClass();
                    awosVarA = awot.a(awmpVar, awmpVar2, false);
                } else {
                    if (linkedHashMap2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    awosVarA = awot.b(awmpVar, awmpVar2, (audk) linkedHashMap2.get(awpxVar));
                }
                arrayList.add(awosVarA);
            }
            Map mapA = fcvs.a(new atws(arrayList));
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/chatapi/incoming/IncomingGroupNotificationListRequestHandler", "checkParityForUpdatedGroups", 173, "IncomingGroupNotificationListRequestHandler.kt")).t("Comparing between legacy and group primitive result: %s", mapA);
            it = mapA.entrySet().iterator();
            while (it.hasNext()) {
                this.f.f("Bugle.Rcs.Groups.GroupPrimitive.GroupParityCheckResult.Counts", ((awos) ((Map.Entry) it.next()).getKey()).A, ((Number) r11.getValue()).intValue());
            }
            return fctx.a;
        }
        z = atwtVar.d;
        Object obj6 = atwtVar.b;
        Object obj7 = atwtVar.a;
        fctl.b(objN);
        list4 = obj7;
        list3 = obj6;
        Iterable iterable2 = (Iterable) objN;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable2, 10)), 16));
        for (Object obj8 : iterable2) {
            linkedHashMap4.put(((awmp) obj8).a, obj8);
        }
        awnf awnfVar2 = this.e;
        atwtVar.a = list4;
        atwtVar.b = list3;
        atwtVar.c = linkedHashMap4;
        atwtVar.d = z;
        atwtVar.g = 2;
        objN = awnfVar2.n(list4, false, atwtVar);
        if (objN != fcylVar) {
            list5 = list4;
            z2 = z;
            linkedHashMap = linkedHashMap4;
            list6 = list3;
            Iterable iterable3 = (Iterable) objN;
            LinkedHashMap linkedHashMap32 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable3, 10)), 16));
            while (r13.hasNext()) {
            }
            if (list6 == null) {
            }
            ArrayList arrayList2 = new ArrayList(fcva.p(list5, 10));
            while (r13.hasNext()) {
            }
            Map mapA2 = fcvs.a(new atws(arrayList2));
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "BugleGroupManagement");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/chatapi/incoming/IncomingGroupNotificationListRequestHandler", "checkParityForUpdatedGroups", 173, "IncomingGroupNotificationListRequestHandler.kt")).t("Comparing between legacy and group primitive result: %s", mapA2);
            it = mapA2.entrySet().iterator();
            while (it.hasNext()) {
            }
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r15v3. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r7v1. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0320, code lost:
    
        if (k(r5, false, null, r1) == r3) goto L98;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0389  */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r17v0, types: [atww] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x014b -> B:28:0x0150). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x01db -> B:38:0x01de). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0290 -> B:55:0x0292). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(List list, List list2, fcxy fcxyVar) {
        atwu atwuVar;
        List list3;
        Map linkedHashMap;
        Iterator it;
        atwu atwuVar2;
        List list4;
        List list5;
        List list6;
        Iterator it2;
        Collection collection;
        Map map;
        List list7;
        Map map2;
        atwu atwuVar3;
        awpx awpxVar;
        Map mapK;
        List list8;
        Map map3;
        List list9;
        awpx awpxVarA;
        List list10;
        Collection collection2;
        Object objS;
        Map map4;
        LinkedHashMap linkedHashMap2;
        Map map5;
        List list11;
        Iterator it3;
        Map map6;
        int i;
        Map map7;
        atwu atwuVar4;
        Object key;
        Map map8;
        Map map9;
        Collection<cbcw> collectionValues;
        int i2;
        if (fcxyVar instanceof atwu) {
            atwuVar = (atwu) fcxyVar;
            int i3 = atwuVar.j;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                atwuVar.j = i3 - Integer.MIN_VALUE;
            } else {
                atwuVar = new atwu(this, fcxyVar);
            }
        }
        Object objC = atwuVar.h;
        fcyl fcylVar = fcyl.a;
        switch (atwuVar.j) {
            case 0:
                fctl.b(objC);
                list3 = list;
                linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list3, 10)), 16));
                it = list3.iterator();
                atwuVar2 = atwuVar;
                list4 = list2;
                if (it.hasNext()) {
                    audk audkVar = (audk) it.next();
                    awso awsoVar = audkVar.e;
                    if (awsoVar == null) {
                        awsoVar = awso.a;
                    }
                    awsoVar.getClass();
                    atuz atuzVar = this.b;
                    awpx awpxVarA2 = awou.a(awsoVar);
                    aufm aufmVar = (aufm) aufo.a.createBuilder();
                    aufmVar.getClass();
                    audkVar.getClass();
                    aufmVar.copyOnWrite();
                    aufo aufoVar = (aufo) aufmVar.instance;
                    aufoVar.c = audkVar;
                    aufoVar.b = 2;
                    aufo aufoVarA = aufp.a(aufmVar);
                    String str = audkVar.d;
                    str.getClass();
                    eiju eijuVarB = atuzVar.b(aufoVarA, m(str));
                    atwuVar2.a = list3;
                    atwuVar2.b = list4;
                    atwuVar2.c = linkedHashMap;
                    atwuVar2.d = it;
                    atwuVar2.e = linkedHashMap;
                    atwuVar2.f = awpxVarA2;
                    atwuVar2.j = 1;
                    Object objC2 = fdxs.c(eijuVarB, atwuVar2);
                    if (objC2 != fcylVar) {
                        list7 = list3;
                        objC = objC2;
                        map2 = linkedHashMap;
                        atwuVar3 = atwuVar2;
                        awpxVar = awpxVarA2;
                        eiju eijuVarA = ((cazi) objC).a();
                        eijuVarA.getClass();
                        fcti fctiVar = new fcti(awpxVar, auvw.e(eijuVarA));
                        linkedHashMap.put(fctiVar.a, fctiVar.b);
                        atwuVar2 = atwuVar3;
                        linkedHashMap = map2;
                        list3 = list7;
                        if (it.hasNext()) {
                        }
                    }
                    return fcylVar;
                }
                ArrayList arrayList = new ArrayList(fcva.p(list4, 10));
                Iterator it4 = list4.iterator();
                list5 = list3;
                list6 = list4;
                atwuVar = atwuVar2;
                it2 = it4;
                collection = arrayList;
                map = linkedHashMap;
                if (it2.hasNext()) {
                    audc audcVar = (audc) it2.next();
                    awso awsoVar2 = audcVar.f;
                    if (awsoVar2 == null) {
                        awsoVar2 = awso.a;
                    }
                    awsoVar2.getClass();
                    atuz atuzVar2 = this.b;
                    awpxVarA = awou.a(awsoVar2);
                    aufm aufmVar2 = (aufm) aufo.a.createBuilder();
                    aufmVar2.getClass();
                    audcVar.getClass();
                    aufmVar2.copyOnWrite();
                    aufo aufoVar2 = (aufo) aufmVar2.instance;
                    aufoVar2.c = audcVar;
                    aufoVar2.b = 1;
                    aufo aufoVarA2 = aufp.a(aufmVar2);
                    String str2 = audcVar.e;
                    str2.getClass();
                    eiju eijuVarB2 = atuzVar2.b(aufoVarA2, m(str2));
                    atwuVar.a = list5;
                    atwuVar.b = list6;
                    atwuVar.c = collection;
                    atwuVar.d = it2;
                    atwuVar.e = awpxVarA;
                    atwuVar.f = map;
                    atwuVar.g = collection;
                    atwuVar.j = 2;
                    Object objC3 = fdxs.c(eijuVarB2, atwuVar);
                    if (objC3 != fcylVar) {
                        list10 = list6;
                        collection2 = collection;
                        objC = objC3;
                        eiju eijuVarA2 = ((cazi) objC).a();
                        eijuVarA2.getClass();
                        collection.add(new fcti(awpxVarA, auvw.e(eijuVarA2)));
                        collection = collection2;
                        list6 = list10;
                        if (it2.hasNext()) {
                        }
                    }
                } else {
                    List list12 = (List) collection;
                    map.getClass();
                    list12.getClass();
                    if (map.isEmpty()) {
                        mapK = fcwa.k(list12);
                    } else {
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap(map);
                        fcwa.n(linkedHashMap3, list12);
                        mapK = linkedHashMap3;
                    }
                    awnf awnfVar = this.e;
                    atwuVar.a = list5;
                    atwuVar.b = list6;
                    atwuVar.c = mapK;
                    atwuVar.d = null;
                    atwuVar.e = null;
                    atwuVar.f = null;
                    atwuVar.g = null;
                    atwuVar.j = 3;
                    Object objE = awnfVar.e(list5, atwuVar);
                    if (objE != fcylVar) {
                        Map map10 = mapK;
                        list8 = list6;
                        objC = objE;
                        map3 = map10;
                        list9 = list5;
                        Map map11 = (Map) objC;
                        atwuVar.a = list9;
                        atwuVar.b = map3;
                        atwuVar.c = map11;
                        atwuVar.j = 4;
                        objS = this.e.s(list8, atwuVar);
                        if (objS != fcylVar) {
                            map4 = map11;
                            objC = objS;
                            linkedHashMap2 = new LinkedHashMap(fcwa.a(map3.size()));
                            map5 = map4;
                            list11 = list9;
                            it3 = map3.entrySet().iterator();
                            map6 = (Map) objC;
                            if (!it3.hasNext()) {
                                Map.Entry entry = (Map.Entry) it3.next();
                                key = entry.getKey();
                                fdkf fdkfVar = (fdkf) entry.getValue();
                                atwuVar.a = list11;
                                atwuVar.b = map5;
                                atwuVar.c = map6;
                                atwuVar.d = linkedHashMap2;
                                atwuVar.e = it3;
                                atwuVar.f = linkedHashMap2;
                                atwuVar.g = key;
                                atwuVar.j = 5;
                                objC = fdkfVar.c(atwuVar);
                                if (objC != fcylVar) {
                                    map8 = map6;
                                    map9 = linkedHashMap2;
                                    map9.put(key, (cbcw) objC);
                                    map6 = map8;
                                    if (!it3.hasNext()) {
                                        if (!((Boolean) this.g.b()).booleanValue()) {
                                            i = 0;
                                            map7 = linkedHashMap2;
                                            collectionValues = map7.values();
                                            if ((collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                                                i2 = i;
                                                for (cbcw cbcwVar : collectionValues) {
                                                    if (cbcwVar.e() || cbcwVar.f()) {
                                                        i2++;
                                                        if (i2 < 0) {
                                                            fcva.l();
                                                        }
                                                    }
                                                }
                                            } else {
                                                i2 = i;
                                            }
                                            ekrw ekrwVarH = a.h();
                                            ekrwVarH.X(eksq.a, "BugleGroupManagement");
                                            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/chatapi/incoming/IncomingGroupNotificationListRequestHandler", "processGroupNotifications", 130, "IncomingGroupNotificationListRequestHandler.kt")).u("%d out of %d individual requests succeeded.", i2, map7.size());
                                            return i2 != map7.size() ? cbcw.i() : cbcw.k();
                                        }
                                        Set setKeySet = map5.keySet();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj : setKeySet) {
                                            if (((cbcw) fcwa.e(linkedHashMap2, (awpx) obj)).e()) {
                                                arrayList2.add(obj);
                                            }
                                        }
                                        atwuVar.a = map6;
                                        atwuVar.b = linkedHashMap2;
                                        atwuVar.c = null;
                                        atwuVar.d = null;
                                        atwuVar.e = null;
                                        atwuVar.f = null;
                                        atwuVar.g = null;
                                        atwuVar.j = 6;
                                        if (k(arrayList2, true, list11, atwuVar) != fcylVar) {
                                            atwuVar4 = atwuVar;
                                            map7 = linkedHashMap2;
                                            Set setKeySet2 = map6.keySet();
                                            ArrayList arrayList3 = new ArrayList();
                                            for (Object obj2 : setKeySet2) {
                                                if (((cbcw) fcwa.e(map7, (awpx) obj2)).e()) {
                                                    arrayList3.add(obj2);
                                                }
                                            }
                                            atwuVar4.a = map7;
                                            atwuVar4.b = null;
                                            atwuVar4.j = 7;
                                            i = 0;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                awpxVar = (awpx) atwuVar.f;
                linkedHashMap = (Map) atwuVar.e;
                it = (Iterator) atwuVar.d;
                map2 = (Map) atwuVar.c;
                List list13 = (List) atwuVar.b;
                list7 = (List) atwuVar.a;
                fctl.b(objC);
                atwuVar3 = atwuVar;
                list4 = list13;
                eiju eijuVarA3 = ((cazi) objC).a();
                eijuVarA3.getClass();
                fcti fctiVar2 = new fcti(awpxVar, auvw.e(eijuVarA3));
                linkedHashMap.put(fctiVar2.a, fctiVar2.b);
                atwuVar2 = atwuVar3;
                linkedHashMap = map2;
                list3 = list7;
                if (it.hasNext()) {
                }
                break;
            case 2:
                collection = (Collection) atwuVar.g;
                map = (Map) atwuVar.f;
                awpxVarA = (awpx) atwuVar.e;
                it2 = (Iterator) atwuVar.d;
                collection2 = (Collection) atwuVar.c;
                list10 = (List) atwuVar.b;
                list5 = (List) atwuVar.a;
                fctl.b(objC);
                eiju eijuVarA22 = ((cazi) objC).a();
                eijuVarA22.getClass();
                collection.add(new fcti(awpxVarA, auvw.e(eijuVarA22)));
                collection = collection2;
                list6 = list10;
                if (it2.hasNext()) {
                }
                return fcylVar;
            case 3:
                Map map12 = (Map) atwuVar.c;
                List list14 = (List) atwuVar.b;
                list9 = (List) atwuVar.a;
                fctl.b(objC);
                map3 = map12;
                list8 = list14;
                Map map112 = (Map) objC;
                atwuVar.a = list9;
                atwuVar.b = map3;
                atwuVar.c = map112;
                atwuVar.j = 4;
                objS = this.e.s(list8, atwuVar);
                if (objS != fcylVar) {
                }
                return fcylVar;
            case 4:
                map4 = (Map) atwuVar.c;
                map3 = (Map) atwuVar.b;
                list9 = (List) atwuVar.a;
                fctl.b(objC);
                linkedHashMap2 = new LinkedHashMap(fcwa.a(map3.size()));
                map5 = map4;
                list11 = list9;
                it3 = map3.entrySet().iterator();
                map6 = (Map) objC;
                if (!it3.hasNext()) {
                }
                return fcylVar;
            case 5:
                key = atwuVar.g;
                map9 = (Map) atwuVar.f;
                it3 = (Iterator) atwuVar.e;
                ?? r10 = (Map) atwuVar.d;
                map8 = (Map) atwuVar.c;
                map5 = (Map) atwuVar.b;
                list11 = (List) atwuVar.a;
                fctl.b(objC);
                linkedHashMap2 = r10;
                map9.put(key, (cbcw) objC);
                map6 = map8;
                if (!it3.hasNext()) {
                }
                return fcylVar;
            case 6:
                Map map13 = (Map) atwuVar.b;
                map6 = (Map) atwuVar.a;
                fctl.b(objC);
                atwuVar4 = atwuVar;
                map7 = map13;
                Set setKeySet22 = map6.keySet();
                ArrayList arrayList32 = new ArrayList();
                while (r4.hasNext()) {
                }
                atwuVar4.a = map7;
                atwuVar4.b = null;
                atwuVar4.j = 7;
                i = 0;
                break;
            case 7:
                map7 = (Map) atwuVar.a;
                fctl.b(objC);
                i = 0;
                collectionValues = map7.values();
                if (collectionValues instanceof Collection) {
                    i2 = i;
                    while (r1.hasNext()) {
                    }
                    break;
                }
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleGroupManagement");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/chatapi/incoming/IncomingGroupNotificationListRequestHandler", "processGroupNotifications", 130, "IncomingGroupNotificationListRequestHandler.kt")).u("%d out of %d individual requests succeeded.", i2, map7.size());
                if (i2 != map7.size()) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
