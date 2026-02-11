package defpackage;

import j$.util.function.Consumer$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class awmi extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    Object g;
    Object h;
    int i;
    final /* synthetic */ awmk j;
    final /* synthetic */ Map k;
    final /* synthetic */ Map l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awmi(awmk awmkVar, Map map, Map map2, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.j = awmkVar;
        this.k = map;
        this.l = map2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((awmi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0076, code lost:
    
        if (r13 != r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00f3, code lost:
    
        if (r13 != r0) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0252 A[LOOP:2: B:59:0x024c->B:61:0x0252, LOOP_END] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v2, types: [awgx] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00cd -> B:21:0x00d0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0151 -> B:34:0x0154). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        awmk awmkVar;
        Map map;
        Map linkedHashMap;
        Iterator it;
        Map map2;
        Iterator it2;
        Map map3;
        Map map4;
        awmk awmkVar2;
        LinkedHashMap linkedHashMap2;
        ?? r0;
        Iterator it3;
        fcyl fcylVar = fcyl.a;
        int i = this.i;
        if (i == 0) {
            fctl.b(obj);
            awmk awmkVar3 = this.j;
            List listAo = fcva.ao(this.k.keySet());
            this.i = 1;
            obj = awmkVar3.g.a(listAo, this);
        } else {
            if (i != 1) {
                if (i == 2) {
                    Object obj2 = this.f;
                    ?? r5 = this.e;
                    it = (Iterator) this.d;
                    Map map5 = (Map) this.c;
                    ?? r9 = this.b;
                    awmkVar = (awmk) this.a;
                    fctl.b(obj);
                    Map map6 = r5;
                    Map map7 = r9;
                    map6.put(obj2, (awmp) obj);
                    linkedHashMap = map5;
                    map = map7;
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        Object key = entry.getKey();
                        awpx awpxVar = (awpx) entry.getKey();
                        awmr awmrVar = (awmr) entry.getValue();
                        awnc awncVar = (awnc) fcwa.e(map, awpxVar);
                        this.a = awmkVar;
                        this.b = map;
                        this.c = linkedHashMap;
                        this.d = it;
                        this.e = linkedHashMap;
                        this.f = key;
                        this.i = 2;
                        obj = awmkVar.b(awpxVar, awncVar, awmrVar, this);
                        if (obj != fcylVar) {
                            map5 = linkedHashMap;
                            obj2 = key;
                            map6 = map5;
                            map7 = map;
                            map6.put(obj2, (awmp) obj);
                            linkedHashMap = map5;
                            map = map7;
                            if (it.hasNext()) {
                                awmk awmkVar4 = this.j;
                                if (awmkVar4.l.a()) {
                                    this.a = linkedHashMap;
                                    this.b = null;
                                    this.c = null;
                                    this.d = null;
                                    this.e = null;
                                    this.f = null;
                                    this.i = 3;
                                    obj = awmkVar4.f(this);
                                } else {
                                    map2 = fcvp.a;
                                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(fcwa.a(linkedHashMap.size()));
                                    it2 = linkedHashMap.entrySet().iterator();
                                    awmk awmkVar5 = this.j;
                                    map3 = this.k;
                                    map4 = map2;
                                    awmkVar2 = awmkVar5;
                                    linkedHashMap2 = linkedHashMap3;
                                    if (!it2.hasNext()) {
                                    }
                                }
                            }
                        }
                    }
                    return fcylVar;
                }
                if (i == 3) {
                    linkedHashMap = (Map) this.a;
                    fctl.b(obj);
                    map2 = (Map) obj;
                    LinkedHashMap linkedHashMap32 = new LinkedHashMap(fcwa.a(linkedHashMap.size()));
                    it2 = linkedHashMap.entrySet().iterator();
                    awmk awmkVar52 = this.j;
                    map3 = this.k;
                    map4 = map2;
                    awmkVar2 = awmkVar52;
                    linkedHashMap2 = linkedHashMap32;
                    if (!it2.hasNext()) {
                    }
                    return fcylVar;
                }
                if (i != 4) {
                    Object obj3 = this.b;
                    linkedHashMap = (Map) this.a;
                    fctl.b(obj);
                    r0 = obj3;
                    awmk awmkVar6 = this.j;
                    awmkVar6.c.g(r0);
                    Map map8 = this.l;
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap(fcwa.a(map8.size()));
                    for (Map.Entry entry2 : map8.entrySet()) {
                        Object key2 = entry2.getKey();
                        awpx awpxVar2 = (awpx) entry2.getKey();
                        awnc awncVar2 = (awnc) entry2.getValue();
                        awmp awmpVar = (awmp) linkedHashMap.get(awpxVar2);
                        if (awmpVar == null) {
                            awmpVar = new awmp(awpxVar2, awncVar2, awnn.a, awmt.a);
                        }
                        awmp awmpVar2 = (awmp) r0.get(awpxVar2);
                        if (awmpVar2 == null) {
                            awmpVar2 = new awmp(awpxVar2, awncVar2, awnn.a, awmt.a);
                        }
                        linkedHashMap4.put(key2, new awpz(awmpVar, awmpVar2));
                    }
                    Collection collectionValues = linkedHashMap4.values();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : collectionValues) {
                        if (awmk.t((awpz) obj4)) {
                            arrayList.add(obj4);
                        }
                    }
                    final ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
                    it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(((awpz) it3.next()).b);
                    }
                    awmkVar6.k.d(new Consumer() { // from class: awmh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj5) {
                            ((akgn) obj5).a(arrayList2);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    return linkedHashMap4;
                }
                Object obj5 = this.h;
                ?? r3 = this.g;
                it2 = (Iterator) this.f;
                ?? r52 = this.e;
                map3 = (Map) this.d;
                awmkVar2 = (awmk) this.c;
                ?? r92 = this.b;
                Map map9 = (Map) this.a;
                fctl.b(obj);
                LinkedHashMap linkedHashMap5 = r3;
                Map map10 = r92;
                linkedHashMap5.put(obj5, (awmp) obj);
                linkedHashMap2 = r52;
                linkedHashMap = map9;
                map4 = map10;
                if (!it2.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it2.next();
                    Object key3 = entry3.getKey();
                    awpx awpxVar3 = (awpx) entry3.getKey();
                    awmp awmpVar3 = (awmp) entry3.getValue();
                    awnb awnbVar = awmkVar2.j;
                    audc audcVar = (audc) fcwa.e(map3, awpxVar3);
                    this.a = linkedHashMap;
                    this.b = map4;
                    this.c = awmkVar2;
                    this.d = map3;
                    this.e = linkedHashMap2;
                    this.f = it2;
                    this.g = linkedHashMap2;
                    this.h = key3;
                    this.i = 4;
                    obj = awnbVar.e(awmpVar3, audcVar, map4, this);
                    if (obj != fcylVar) {
                        map9 = linkedHashMap;
                        obj5 = key3;
                        r52 = linkedHashMap2;
                        linkedHashMap5 = linkedHashMap2;
                        map10 = map4;
                        linkedHashMap5.put(obj5, (awmp) obj);
                        linkedHashMap2 = r52;
                        linkedHashMap = map9;
                        map4 = map10;
                        if (!it2.hasNext()) {
                            awmk awmkVar7 = this.j;
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap(fcwa.a(linkedHashMap2.size()));
                            for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                                Object key4 = entry4.getKey();
                                awmp awmpVar4 = (awmp) entry4.getValue();
                                linkedHashMap6.put(key4, new awmr(awmpVar4.d, awmpVar4.c.b));
                            }
                            awms awmsVar = awmkVar7.g;
                            this.a = linkedHashMap;
                            this.b = linkedHashMap2;
                            this.c = null;
                            this.d = null;
                            this.e = null;
                            this.f = null;
                            this.g = null;
                            this.h = null;
                            this.i = 5;
                            if (awmsVar.b(linkedHashMap6, this) != fcylVar) {
                                r0 = linkedHashMap2;
                                awmk awmkVar62 = this.j;
                                awmkVar62.c.g(r0);
                                Map map82 = this.l;
                                LinkedHashMap linkedHashMap42 = new LinkedHashMap(fcwa.a(map82.size()));
                                while (r2.hasNext()) {
                                }
                                Collection collectionValues2 = linkedHashMap42.values();
                                ArrayList arrayList3 = new ArrayList();
                                while (r0.hasNext()) {
                                }
                                final List arrayList22 = new ArrayList(fcva.p(arrayList3, 10));
                                it3 = arrayList3.iterator();
                                while (it3.hasNext()) {
                                }
                                awmkVar62.k.d(new Consumer() { // from class: awmh
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Consumer
                                    /* renamed from: accept */
                                    public final void z(Object obj52) {
                                        ((akgn) obj52).a(arrayList22);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                });
                                return linkedHashMap42;
                            }
                        }
                    }
                }
                return fcylVar;
            }
            fctl.b(obj);
        }
        awmk awmkVar8 = this.j;
        Map map11 = this.l;
        Map map12 = (Map) obj;
        awmkVar = awmkVar8;
        map = map11;
        linkedHashMap = new LinkedHashMap(fcwa.a(map12.size()));
        it = map12.entrySet().iterator();
        if (it.hasNext()) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new awmi(this.j, this.k, this.l, fcxyVar);
    }
}
