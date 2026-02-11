package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzfl {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0034 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:63:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018c A[LOOP:2: B:56:0x0186->B:58:0x018c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v0, types: [fdat] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Map map, fdap fdapVar, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        bzfg bzfgVar;
        ?? r12;
        ?? r11;
        fdap fdapVar2;
        LinkedHashMap linkedHashMap;
        Iterator it;
        LinkedHashMap linkedHashMap2;
        Map mapJ;
        if (fcxyVar instanceof bzfg) {
            bzfgVar = (bzfg) fcxyVar;
            int i = bzfgVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzfgVar.f = i - Integer.MIN_VALUE;
            } else {
                bzfgVar = new bzfg(fcxyVar);
            }
        }
        Object obj = bzfgVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = bzfgVar.f;
        if (i2 == 0) {
            fctl.b(obj);
            Set setEntrySet = map.entrySet();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : setEntrySet) {
                if (fctk.d(((fctk) ((Map.Entry) obj2).getValue()).a)) {
                    arrayList.add(obj2);
                } else {
                    arrayList2.add(obj2);
                }
            }
            fcti fctiVar = new fcti(arrayList, arrayList2);
            List<Map.Entry> list = (List) fctiVar.a;
            List<Map.Entry> list2 = (List) fctiVar.b;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list2, 10)), 16));
            for (Map.Entry entry : list2) {
                linkedHashMap3.put(entry.getKey(), new fctk(((fctk) entry.getValue()).a));
            }
            if (list.isEmpty()) {
                return linkedHashMap3;
            }
            try {
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list, 10)), 16));
                for (Map.Entry entry2 : list) {
                    Object key = entry2.getKey();
                    Object obj3 = ((fctk) entry2.getValue()).a;
                    if (true == (obj3 instanceof fctj)) {
                        obj3 = null;
                    }
                    obj3.getClass();
                    linkedHashMap4.put(key, obj3);
                }
                bzfgVar.a = fdapVar;
                bzfgVar.b = list;
                bzfgVar.c = linkedHashMap3;
                bzfgVar.d = linkedHashMap3;
                bzfgVar.f = 1;
                Object objA = fdatVar.a(linkedHashMap4, bzfgVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                fdapVar2 = fdapVar;
                r12 = list;
                obj = objA;
                linkedHashMap = linkedHashMap3;
            } catch (Throwable th) {
                th = th;
                r12 = list;
                r11 = linkedHashMap3;
                LinkedHashMap linkedHashMap5 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p((Iterable) r12, 10)), 16));
                it = r12.iterator();
                while (it.hasNext()) {
                }
                linkedHashMap2 = r11;
                mapJ = linkedHashMap5;
                return fcwa.j(linkedHashMap2, mapJ);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r10 = bzfgVar.d;
            r11 = bzfgVar.c;
            r12 = bzfgVar.b;
            ?? r0 = bzfgVar.a;
            try {
                fctl.b(obj);
                fdapVar2 = r0;
                linkedHashMap = r10;
                r12 = r12;
            } catch (Throwable th2) {
                th = th2;
                LinkedHashMap linkedHashMap52 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p((Iterable) r12, 10)), 16));
                it = r12.iterator();
                while (it.hasNext()) {
                    linkedHashMap52.put(((Map.Entry) it.next()).getKey(), new fctk(fctl.a(th)));
                }
                linkedHashMap2 = r11;
                mapJ = linkedHashMap52;
                return fcwa.j(linkedHashMap2, mapJ);
            }
        }
        Map map2 = (Map) obj;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = r12.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(((Map.Entry) it2.next()).getKey());
        }
        Set setE = fcwm.e(linkedHashSet, map2.keySet());
        LinkedHashMap linkedHashMap6 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(setE, 10)), 16));
        for (Object obj4 : setE) {
            linkedHashMap6.put(obj4, new fctk(fctl.a((Throwable) fdapVar2.invoke(obj4))));
        }
        mapJ = fcwa.j(linkedHashMap6, map2);
        linkedHashMap2 = linkedHashMap;
        return fcwa.j(linkedHashMap2, mapJ);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Map b(Map map, fdat fdatVar) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(fcwa.a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object key2 = entry.getKey();
            Object objA = ((fctk) entry.getValue()).a;
            if (fctk.d(objA)) {
                try {
                    objA = fdatVar.a(key2, objA);
                } catch (Throwable th) {
                    objA = fctl.a(th);
                }
            }
            linkedHashMap.put(key, new fctk(objA));
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object d(Map map, fdau fdauVar, fcxy fcxyVar) {
        return fdjy.a(new bzfk(map, fdauVar, null), fcxyVar);
    }
}
