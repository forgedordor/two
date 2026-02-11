package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class awlk extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    final /* synthetic */ awmk g;
    final /* synthetic */ List h;
    private /* synthetic */ Object i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awlk(awmk awmkVar, List list, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = awmkVar;
        this.h = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((awlk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        if (r10 != r0) goto L14;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008f  */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0087 -> B:22:0x0088). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        Map map;
        Map map2;
        fdjx fdjxVar2;
        ArrayList arrayList;
        Object obj2;
        Iterator it;
        fcyl fcylVar = fcyl.a;
        int i = this.f;
        if (i == 0) {
            fctl.b(obj);
            fdjxVar = (fdjx) this.i;
            awmk awmkVar = this.g;
            if (!awmkVar.l.a()) {
                map = fcvp.a;
                List list = this.h;
                awmk awmkVar2 = this.g;
                map2 = map;
                fdjxVar2 = fdjxVar;
                arrayList = new ArrayList(fcva.p(list, 10));
                obj2 = awmkVar2;
                it = list.iterator();
                if (!it.hasNext()) {
                }
                return fcylVar;
            }
            this.i = fdjxVar;
            this.f = 1;
            obj = awmkVar.f(this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    fctl.b(obj);
                    return obj;
                }
                ?? r1 = this.e;
                ?? r4 = this.d;
                ?? r5 = this.c;
                obj2 = this.b;
                ?? r7 = this.a;
                fdjxVar2 = (fdjx) this.i;
                fctl.b(obj);
                ArrayList arrayList2 = r1;
                Iterator it2 = r4;
                Map map3 = r7;
                arrayList2.add((awmp) obj);
                arrayList = r5;
                it = it2;
                map2 = map3;
                if (!it.hasNext()) {
                    audk audkVar = (audk) it.next();
                    awnb awnbVar = ((awmk) obj2).j;
                    this.i = fdjxVar2;
                    this.a = map2;
                    this.b = obj2;
                    this.c = arrayList;
                    this.d = it;
                    this.e = arrayList;
                    this.f = 2;
                    obj = awnbVar.b(audkVar, map2, this);
                    if (obj != fcylVar) {
                        r5 = arrayList;
                        arrayList2 = arrayList;
                        it2 = it;
                        map3 = map2;
                        arrayList2.add((awmp) obj);
                        arrayList = r5;
                        it = it2;
                        map2 = map3;
                        if (!it.hasNext()) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(arrayList, 10)), 16));
                            for (Object obj3 : arrayList) {
                                linkedHashMap.put(((awmp) obj3).a, obj3);
                            }
                            awmk awmkVar3 = this.g;
                            fdkf fdkfVarA = ejaa.a(fdjxVar2, awmkVar3.h, new awlj(awmkVar3, linkedHashMap, null));
                            this.i = null;
                            this.a = null;
                            this.b = null;
                            this.c = null;
                            this.d = null;
                            this.e = null;
                            this.f = 3;
                            Object objC = fdkfVarA.c(this);
                            if (objC != fcylVar) {
                                return objC;
                            }
                        }
                    }
                }
                return fcylVar;
            }
            fdjxVar = (fdjx) this.i;
            fctl.b(obj);
        }
        map = (Map) obj;
        List list2 = this.h;
        awmk awmkVar22 = this.g;
        map2 = map;
        fdjxVar2 = fdjxVar;
        arrayList = new ArrayList(fcva.p(list2, 10));
        obj2 = awmkVar22;
        it = list2.iterator();
        if (!it.hasNext()) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        awlk awlkVar = new awlk(this.g, this.h, fcxyVar);
        awlkVar.i = obj;
        return awlkVar;
    }
}
