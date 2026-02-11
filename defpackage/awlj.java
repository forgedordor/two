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
final class awlj extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    int g;
    final /* synthetic */ awmk h;
    final /* synthetic */ Map i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awlj(awmk awmkVar, Map map, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.h = awmkVar;
        this.i = map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((awlj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v29, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0043, code lost:
    
        if (r12 != r0) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x018e A[LOOP:2: B:39:0x0188->B:41:0x018e, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x009a -> B:17:0x009f). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        LinkedHashMap linkedHashMap;
        Iterator it;
        awmk awmkVar;
        Map map;
        Map map2;
        Iterator it2;
        fcyl fcylVar = fcyl.a;
        int i = this.g;
        if (i == 0) {
            fctl.b(obj);
            awmk awmkVar2 = this.h;
            List listAo = fcva.ao(this.i.keySet());
            this.g = 1;
            obj = awmkVar2.g.a(listAo, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    map2 = (Map) this.a;
                    fctl.b(obj);
                    awmk awmkVar3 = this.h;
                    awgx awgxVar = awmkVar3.c;
                    Map map3 = this.i;
                    awgxVar.g(map3);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(fcwa.a(map3.size()));
                    for (Map.Entry entry : map3.entrySet()) {
                        Object key = entry.getKey();
                        awpx awpxVar = (awpx) entry.getKey();
                        awmp awmpVar = (awmp) entry.getValue();
                        awmp awmpVar2 = (awmp) map2.get(awpxVar);
                        if (awmpVar2 == null) {
                            awmpVar2 = new awmp(awpxVar, awmpVar.b, awnn.a, awmt.a);
                        }
                        linkedHashMap2.put(key, new awpz(awmpVar2, awmpVar));
                    }
                    Collection collectionValues = linkedHashMap2.values();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : collectionValues) {
                        if (awmk.t((awpz) obj2)) {
                            arrayList.add(obj2);
                        }
                    }
                    final ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
                    it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((awpz) it2.next()).b);
                    }
                    awmkVar3.k.d(new Consumer() { // from class: awli
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj3) {
                            ((akgn) obj3).a(arrayList2);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                    return linkedHashMap2;
                }
                Object obj3 = this.f;
                Object obj4 = this.e;
                Object obj5 = this.d;
                Object obj6 = this.c;
                Object obj7 = this.b;
                awmkVar = (awmk) this.a;
                fctl.b(obj);
                LinkedHashMap linkedHashMap3 = obj4;
                Iterator it3 = obj5;
                LinkedHashMap linkedHashMap4 = obj6;
                Map map4 = obj7;
                linkedHashMap3.put(obj3, (awmp) obj);
                it = it3;
                linkedHashMap = linkedHashMap4;
                map = map4;
                if (it.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it.next();
                    Object key2 = entry2.getKey();
                    awpx awpxVar2 = (awpx) entry2.getKey();
                    awmr awmrVar = (awmr) entry2.getValue();
                    awnc awncVar = ((awmp) fcwa.e(map, awpxVar2)).b;
                    this.a = awmkVar;
                    this.b = map;
                    this.c = linkedHashMap;
                    this.d = it;
                    this.e = linkedHashMap;
                    this.f = key2;
                    this.g = 2;
                    Object objB = awmkVar.b(awpxVar2, awncVar, awmrVar, this);
                    if (objB != fcylVar) {
                        LinkedHashMap linkedHashMap5 = linkedHashMap;
                        it3 = it;
                        obj = objB;
                        obj3 = key2;
                        linkedHashMap3 = linkedHashMap5;
                        linkedHashMap4 = linkedHashMap5;
                        map4 = map;
                        linkedHashMap3.put(obj3, (awmp) obj);
                        it = it3;
                        linkedHashMap = linkedHashMap4;
                        map = map4;
                        if (it.hasNext()) {
                            awmk awmkVar4 = this.h;
                            Map map5 = this.i;
                            LinkedHashMap linkedHashMap6 = new LinkedHashMap(fcwa.a(map5.size()));
                            for (Map.Entry entry3 : map5.entrySet()) {
                                Object key3 = entry3.getKey();
                                awmp awmpVar3 = (awmp) entry3.getValue();
                                linkedHashMap6.put(key3, new awmr(awmpVar3.d, awmpVar3.c.b));
                            }
                            awms awmsVar = awmkVar4.g;
                            this.a = linkedHashMap;
                            this.b = null;
                            this.c = null;
                            this.d = null;
                            this.e = null;
                            this.f = null;
                            this.g = 3;
                            if (awmsVar.b(linkedHashMap6, this) != fcylVar) {
                                map2 = linkedHashMap;
                                awmk awmkVar32 = this.h;
                                awgx awgxVar2 = awmkVar32.c;
                                Map map32 = this.i;
                                awgxVar2.g(map32);
                                LinkedHashMap linkedHashMap22 = new LinkedHashMap(fcwa.a(map32.size()));
                                while (r2.hasNext()) {
                                }
                                Collection collectionValues2 = linkedHashMap22.values();
                                ArrayList arrayList3 = new ArrayList();
                                while (r0.hasNext()) {
                                }
                                final List arrayList22 = new ArrayList(fcva.p(arrayList3, 10));
                                it2 = arrayList3.iterator();
                                while (it2.hasNext()) {
                                }
                                awmkVar32.k.d(new Consumer() { // from class: awli
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Consumer
                                    /* renamed from: accept */
                                    public final void z(Object obj32) {
                                        ((akgn) obj32).a(arrayList22);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                });
                                return linkedHashMap22;
                            }
                        }
                    }
                }
                return fcylVar;
            }
            fctl.b(obj);
        }
        awmk awmkVar5 = this.h;
        Map map6 = this.i;
        Map map7 = (Map) obj;
        linkedHashMap = new LinkedHashMap(fcwa.a(map7.size()));
        it = map7.entrySet().iterator();
        awmkVar = awmkVar5;
        map = map6;
        if (it.hasNext()) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new awlj(this.h, this.i, fcxyVar);
    }
}
