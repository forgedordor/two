package defpackage;

import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awox extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    Object g;
    int h;
    final /* synthetic */ awpo i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awox(awpo awpoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.i = awpoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((awox) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v18, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v26, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v27, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v29, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v22, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v25, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01ce A[LOOP:2: B:40:0x01c8->B:42:0x01ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0222 A[LOOP:0: B:47:0x021c->B:49:0x0222, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0242 A[LOOP:1: B:51:0x023c->B:53:0x0242, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x012a -> B:28:0x012b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0201 -> B:8:0x002f). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objH;
        Iterator it;
        Object obj2;
        Map map;
        Object obj3;
        LinkedHashMap linkedHashMap;
        Iterator it2;
        Object obj4;
        Object objN;
        Iterator it3;
        Set<awpx> set;
        Map map2;
        Object obj5;
        Object objN2;
        fcyl fcylVar = fcyl.a;
        int i = this.h;
        int i2 = 16;
        Object obj6 = null;
        int i3 = 3;
        if (i == 0) {
            fctl.b(obj);
            awpo awpoVar = this.i;
            if (!awpoVar.d.a()) {
                return new awow((byte[]) null);
            }
            this.h = 1;
            objH = awpoVar.h(true, this);
            if (objH == fcylVar) {
                return fcylVar;
            }
        } else if (i == 1) {
            fctl.b(obj);
            objH = obj;
        } else if (i == 2) {
            map = (Map) this.f;
            awyu awyuVar = (awyu) this.e;
            Object next = this.d;
            Object obj7 = this.c;
            Object obj8 = this.b;
            obj2 = this.a;
            fctl.b(obj);
            awyu awyuVar2 = awyuVar;
            Object objG = obj;
            Iterator it4 = obj7;
            Map map3 = obj8;
            Optional optionalD = awyuVar2.a((awxn) objG).d();
            optionalD.getClass();
            Object objB = fdct.b(optionalD);
            if (objB == null) {
                map.put(new Integer(((Number) objB).intValue()), ((Map.Entry) next).getValue());
                map = map3;
                it = it4;
                if (it.hasNext()) {
                    obj3 = this.i;
                    linkedHashMap = new LinkedHashMap(fcwa.a(map.size()));
                    it2 = map.entrySet().iterator();
                    if (it2.hasNext()) {
                    }
                } else {
                    next = it.next();
                    axcm axcmVar = (axcm) ((Map.Entry) next).getKey();
                    awpo awpoVar2 = (awpo) obj2;
                    awyuVar2 = awpoVar2.h;
                    awzf awzfVar = awpoVar2.g;
                    this.a = obj2;
                    this.b = map;
                    this.c = it;
                    this.d = next;
                    this.e = awyuVar2;
                    this.f = map;
                    this.h = 2;
                    objG = awzfVar.g(axcmVar, this);
                    if (objG == fcylVar) {
                        return fcylVar;
                    }
                    map3 = map;
                    it4 = it;
                    Optional optionalD2 = awyuVar2.a((awxn) objG).d();
                    optionalD2.getClass();
                    Object objB2 = fdct.b(optionalD2);
                    if (objB2 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                }
            }
        } else if (i != 3) {
            obj5 = this.g;
            map2 = (Map) this.f;
            Map map4 = (Map) this.e;
            set = (Set) this.d;
            Object obj9 = this.c;
            Object obj10 = this.b;
            Object obj11 = this.a;
            fctl.b(obj);
            objN2 = obj;
            Iterator it5 = obj9;
            LinkedHashMap linkedHashMap2 = obj10;
            Object obj12 = obj11;
            Object obj13 = obj5;
            it2 = it5;
            Iterable iterable = (Iterable) objN2;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable, 10)), i2));
            for (Object obj14 : iterable) {
                linkedHashMap3.put(((awmp) obj14).a, obj14);
            }
            ArrayList arrayList = new ArrayList(fcva.p(set, 10));
            for (awpx awpxVar : set) {
                arrayList.add(new fcti(fcwa.e(map4, awpxVar), fcwa.e(linkedHashMap3, awpxVar)));
            }
            map2.put(obj13, arrayList);
            linkedHashMap = linkedHashMap2;
            obj3 = obj12;
            i2 = 16;
            obj6 = null;
            i3 = 3;
            if (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                Object key = entry.getKey();
                set = (Set) entry.getValue();
                awnf awnfVar = ((awpo) obj3).c;
                List listAo = fcva.ao(set);
                this.a = obj3;
                this.b = linkedHashMap;
                this.c = it2;
                this.d = set;
                this.e = linkedHashMap;
                this.f = key;
                this.g = obj6;
                this.h = i3;
                objN = awnfVar.n(listAo, true, this);
                if (objN == fcylVar) {
                    return fcylVar;
                }
                it3 = it2;
                obj5 = key;
                obj4 = obj3;
                map2 = linkedHashMap;
                Iterable iterable2 = (Iterable) objN;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable2, 10)), i2));
                for (Object obj15 : iterable2) {
                    linkedHashMap4.put(((awmp) obj15).a, obj15);
                }
                awnf awnfVar2 = ((awpo) obj4).c;
                List listAo2 = fcva.ao(set);
                this.a = obj4;
                this.b = linkedHashMap;
                this.c = it3;
                this.d = set;
                this.e = linkedHashMap4;
                this.f = map2;
                this.g = obj5;
                this.h = 4;
                objN2 = awnfVar2.n(listAo2, false, this);
                if (objN2 != fcylVar) {
                    return fcylVar;
                }
                linkedHashMap2 = linkedHashMap;
                map4 = linkedHashMap4;
                it5 = it3;
                obj12 = obj4;
                Object obj132 = obj5;
                it2 = it5;
                Iterable iterable3 = (Iterable) objN2;
                LinkedHashMap linkedHashMap32 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable3, 10)), i2));
                while (r4.hasNext()) {
                }
                ArrayList arrayList2 = new ArrayList(fcva.p(set, 10));
                while (r10.hasNext()) {
                }
                map2.put(obj132, arrayList2);
                linkedHashMap = linkedHashMap2;
                obj3 = obj12;
                i2 = 16;
                obj6 = null;
                i3 = 3;
                if (it2.hasNext()) {
                    return new awow(linkedHashMap);
                }
            }
        } else {
            obj5 = this.f;
            map2 = (Map) this.e;
            Set set2 = (Set) this.d;
            Object obj16 = this.c;
            Object obj17 = this.b;
            Object obj18 = this.a;
            fctl.b(obj);
            set = set2;
            linkedHashMap = obj17;
            it3 = obj16;
            obj4 = obj18;
            objN = obj;
            Iterable iterable22 = (Iterable) objN;
            LinkedHashMap linkedHashMap42 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable22, 10)), i2));
            while (r12.hasNext()) {
            }
            awnf awnfVar22 = ((awpo) obj4).c;
            List listAo22 = fcva.ao(set);
            this.a = obj4;
            this.b = linkedHashMap;
            this.c = it3;
            this.d = set;
            this.e = linkedHashMap42;
            this.f = map2;
            this.g = obj5;
            this.h = 4;
            objN2 = awnfVar22.n(listAo22, false, this);
            if (objN2 != fcylVar) {
            }
        }
        Map map5 = (Map) objH;
        ekrw ekrwVarH = awpo.a.h();
        ekrwVarH.X(eksq.a, "BugleCME");
        ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/core/group/GroupSyncTrigger$forceTriggerGroupSync$1", "invokeSuspend", 135, "GroupSyncTrigger.kt");
        LinkedHashMap linkedHashMap5 = new LinkedHashMap(fcwa.a(map5.size()));
        for (Map.Entry entry2 : map5.entrySet()) {
            linkedHashMap5.put(entry2.getKey(), new Integer(((Set) entry2.getValue()).size()));
        }
        ekrdVar.t("Force group sync succeeded. Result=%s", linkedHashMap5);
        awpo awpoVar3 = this.i;
        LinkedHashMap linkedHashMap6 = new LinkedHashMap(fcwa.a(map5.size()));
        it = map5.entrySet().iterator();
        obj2 = awpoVar3;
        map = linkedHashMap6;
        if (it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new awox(this.i, fcxyVar);
    }
}
