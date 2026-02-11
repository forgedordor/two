package defpackage;

import j$.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class coca implements coby {
    public static final fctc a = fctd.a(new fdae() { // from class: cobz
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            fctc fctcVar = coca.a;
            return fcwm.d((cocp) codb.a.a(), (cocp) cocg.a.a(), (cocp) cock.a.a(), (cocp) cocw.a.a(), (cocp) cocw.b.a(), (cocp) coco.b.a());
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b0  */
    @Override // defpackage.coby
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cobw a(cnyk cnykVar, Collection collection) {
        evvp evvpVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        boolean z3;
        cnykVar.getClass();
        cnyz cnyzVar = cnykVar.c;
        if (cnyzVar == null) {
            cnyzVar = cnyz.a;
        }
        cnyzVar.getClass();
        if (!cobt.e(cnyzVar)) {
            cnyz cnyzVar2 = cnykVar.c;
            if (cnyzVar2 == null) {
                cnyzVar2 = cnyz.a;
            }
            cnyzVar2.getClass();
            if (!cobt.f(cnyzVar2)) {
                return null;
            }
        }
        if ((cnykVar.b & 4) == 0) {
            throw new IllegalStateException("Attempting to merge ActiveSync before it has completed at least one batch");
        }
        cnyz cnyzVar3 = cnykVar.c;
        if (cnyzVar3 == null) {
            cnyzVar3 = cnyz.a;
        }
        cnyzVar3.getClass();
        if (!cobt.e(cnyzVar3)) {
            cnyz cnyzVar4 = cnykVar.c;
            if (cnyzVar4 == null) {
                cnyzVar4 = cnyz.a;
            }
            cnyzVar4.getClass();
            if (!cobt.f(cnyzVar4)) {
                throw new IllegalStateException("Attempting to merge ActiveSync that is not a full sync or partial sync.");
            }
        }
        cnyz cnyzVar5 = cnykVar.c;
        if (cnyzVar5 == null) {
            cnyzVar5 = cnyz.a;
        }
        evqs evqsVar = cnyzVar5.e;
        evqsVar.getClass();
        evvp evvpVar2 = cnykVar.e;
        if (evvpVar2 == null) {
            evvpVar2 = evvp.a;
        }
        evvpVar2.getClass();
        cnyz cnyzVar6 = cnykVar.c;
        if (cnyzVar6 == null) {
            cnyzVar6 = cnyz.a;
        }
        cnyzVar6.getClass();
        if (cobt.e(cnyzVar6)) {
            evvpVar = evxc.c;
        } else {
            cnyz cnyzVar7 = cnykVar.c;
            if (cnyzVar7 == null) {
                cnyzVar7 = cnyz.a;
            }
            evvpVar = (cnyzVar7.c == 4 ? (cnyr) cnyzVar7.d : cnyr.a).c;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
        }
        evvpVar.getClass();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        if (cobt.d(collection)) {
            boolean z4 = false;
            Object obj = null;
            for (Object obj2 : collection) {
                if (cobt.g((cnyz) obj2)) {
                    if (z4) {
                        throw new IllegalArgumentException("Collection contains more than one matching element.");
                    }
                    obj = obj2;
                    z4 = true;
                }
            }
            if (!z4) {
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            cnyz cnyzVar8 = (cnyz) obj;
            z = true;
            evvp evvpVar3 = (cnyzVar8.c == 5 ? (cnyt) cnyzVar8.d : cnyt.a).f;
            if (evvpVar3 == null) {
                evvpVar3 = evvp.a;
            }
            evvpVar3.getClass();
            evvp evvpVar4 = evxc.a;
            if (evxb.a(evvpVar3, evvpVar) >= 0) {
                evvp evvpVar5 = (cnyzVar8.c == 5 ? (cnyt) cnyzVar8.d : cnyt.a).e;
                if (evvpVar5 == null) {
                    evvpVar5 = evvp.a;
                }
                evvpVar5.getClass();
                if (evxb.a(evvpVar5, evvpVar2) <= 0) {
                    Collection collectionA = cobt.a(cnyzVar8);
                    z2 = false;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it = collectionA.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        cnyz cnyzVar9 = (cnyz) next;
                        Iterator it2 = it;
                        evvp evvpVar6 = (cnyzVar9.c == 5 ? (cnyt) cnyzVar9.d : cnyt.a).d;
                        if (evvpVar6 == null) {
                            evvpVar6 = evvp.a;
                        }
                        evvpVar6.getClass();
                        Boolean boolValueOf = Boolean.valueOf(cocc.a(evvpVar6, evvpVar, evvpVar2));
                        Object arrayList10 = linkedHashMap.get(boolValueOf);
                        if (arrayList10 == null) {
                            arrayList10 = new ArrayList();
                            linkedHashMap.put(boolValueOf, arrayList10);
                        }
                        ((List) arrayList10).add(next);
                        it = it2;
                    }
                    List list = (List) linkedHashMap.get(true);
                    if (list != null) {
                        fcva.y(arrayList6, list);
                        arrayList7.add(cnyzVar8);
                        fcva.y(arrayList8, fcva.h(cocb.a((Collection) Map.EL.getOrDefault(linkedHashMap, false, fcvo.a))));
                        ArrayList arrayList11 = new ArrayList(fcva.p(list, 10));
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList11.add(new cobv((cnyz) it3.next(), evqsVar));
                        }
                        fcva.y(arrayList9, arrayList11);
                    }
                }
            }
            new ArrayList();
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            arrayList3 = new ArrayList();
            if (cobt.c(collection)) {
                boolean z5 = z2;
                Object obj3 = null;
                for (Object obj4 : collection) {
                    if (cobt.f((cnyz) obj4)) {
                        if (z5) {
                            throw new IllegalArgumentException("Collection contains more than one matching element.");
                        }
                        obj3 = obj4;
                        z5 = z;
                    }
                }
                if (!z5) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                cnyz cnyzVar10 = (cnyz) obj3;
                evvp evvpVar7 = (cnyzVar10.c == 4 ? (cnyr) cnyzVar10.d : cnyr.a).c;
                if (evvpVar7 == null) {
                    evvpVar7 = evvp.a;
                }
                evvpVar7.getClass();
                if (cocc.a(evvpVar7, evvpVar, evvpVar2)) {
                    cnyu cnyuVar = (cnyu) cnyzVar10.toBuilder();
                    cnyuVar.getClass();
                    cnyq cnyqVar = (cnyq) cnzi.a(cnyuVar).toBuilder();
                    cnyqVar.getClass();
                    cnzg.b(evvpVar2, cnyqVar);
                    cnzi.e(cnzg.a(cnyqVar), cnyuVar);
                    cnyz cnyzVarC = cnzi.c(cnyuVar);
                    arrayList.add(cnyzVar10);
                    arrayList2.add(cnyzVarC);
                    arrayList3.add(new cobv(cnyzVar10, evqsVar, cnyzVarC));
                }
            }
            new ArrayList();
            arrayList4 = new ArrayList();
            ArrayList arrayList12 = new ArrayList();
            arrayList5 = new ArrayList();
            if (cobt.b(collection) && fdbq.f(evvpVar, evxc.c)) {
                z3 = z2;
                Object obj5 = null;
                for (Object obj6 : collection) {
                    if (cobt.e((cnyz) obj6)) {
                        if (z3) {
                            throw new IllegalArgumentException("Collection contains more than one matching element.");
                        }
                        z3 = z;
                        obj5 = obj6;
                    }
                }
                if (z3) {
                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                }
                cnyz cnyzVar11 = (cnyz) obj5;
                arrayList4.add(cnyzVar11);
                arrayList5.add(new cobv(cnyzVar11, evqsVar, null));
            }
            if (!arrayList7.isEmpty() && arrayList.isEmpty() && arrayList4.isEmpty()) {
                return null;
            }
            return new cobw(fcva.ah(fcva.af(fcva.ah(fcva.af(fcva.ah(fcva.af(collection, arrayList7), arrayList8), arrayList), arrayList2), arrayList4), arrayList12), cnykVar, fcva.av(fcva.ah(fcva.ah(arrayList9, arrayList3), arrayList5)));
        }
        z = true;
        z2 = false;
        new ArrayList();
        arrayList = new ArrayList();
        arrayList2 = new ArrayList();
        arrayList3 = new ArrayList();
        if (cobt.c(collection)) {
        }
        new ArrayList();
        arrayList4 = new ArrayList();
        ArrayList arrayList122 = new ArrayList();
        arrayList5 = new ArrayList();
        if (cobt.b(collection)) {
            z3 = z2;
            Object obj52 = null;
            while (r5.hasNext()) {
            }
            if (z3) {
            }
        }
        if (!arrayList7.isEmpty()) {
        }
        return new cobw(fcva.ah(fcva.af(fcva.ah(fcva.af(fcva.ah(fcva.af(collection, arrayList7), arrayList8), arrayList), arrayList2), arrayList4), arrayList122), cnykVar, fcva.av(fcva.ah(fcva.ah(arrayList9, arrayList3), arrayList5)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.coby
    public final cobx b(cnyz cnyzVar, Collection collection) {
        Object next;
        cnyzVar.getClass();
        Iterator it = ((Set) a.a()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Boolean) ((cocp) next).a.a(cnyzVar, collection)).booleanValue()) {
                break;
            }
        }
        cocp cocpVar = (cocp) next;
        if (cocpVar == null) {
            return null;
        }
        if (((Boolean) cocpVar.a.a(cnyzVar, collection)).booleanValue()) {
            return (cobx) cocpVar.b.a(cnyzVar, collection);
        }
        Class<?> cls = cocpVar.getClass();
        int i = fdcj.a;
        throw new IllegalStateException("MergeCase " + new fdbi(cls).c() + " is not applicable fornewRequest: " + cnyzVar + " and queuedSyncs " + collection);
    }
}
