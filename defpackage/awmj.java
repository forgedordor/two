package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class awmj extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    int g;
    final /* synthetic */ List h;
    final /* synthetic */ awmk i;
    private /* synthetic */ Object j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awmj(List list, awmk awmkVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.h = list;
        this.i = awmkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((awmj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0104  */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00ed -> B:30:0x00ee). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        Object obj2;
        Object obj3;
        ?? linkedHashMap;
        ?? r7;
        fdjx fdjxVar2;
        Iterator it;
        fcyl fcylVar = fcyl.a;
        int i = this.g;
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar3 = (fdjx) this.j;
            List list = this.h;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list, 10)), 16));
            for (Object obj4 : list) {
                awso awsoVar = ((audc) obj4).f;
                if (awsoVar == null) {
                    awsoVar = awso.a;
                }
                awsoVar.getClass();
                linkedHashMap2.put(awou.a(awsoVar), obj4);
            }
            awmk awmkVar = this.i;
            Set setKeySet = linkedHashMap2.keySet();
            ArrayList arrayList = new ArrayList(fcva.p(setKeySet, 10));
            Iterator it2 = setKeySet.iterator();
            while (it2.hasNext()) {
                arrayList.add(awjg.a((awpx) it2.next()));
            }
            awjh awjhVar = awmkVar.b;
            this.j = fdjxVar3;
            this.a = linkedHashMap2;
            this.g = 1;
            Object objF = awjhVar.f(arrayList, this);
            if (objF != fcylVar) {
                fdjxVar = fdjxVar3;
                obj = objF;
                obj2 = linkedHashMap2;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
                return obj;
            }
            ?? r1 = this.f;
            ?? r2 = this.e;
            ?? r4 = this.d;
            linkedHashMap = this.c;
            obj3 = this.b;
            Object obj5 = this.a;
            fdjxVar2 = (fdjx) this.j;
            fctl.b(obj);
            awjb awjbVar = r1;
            Map map = r2;
            Iterator it3 = r4;
            Object obj6 = obj5;
            fcti fctiVar = new fcti(obj, new awnc(awjbVar.c));
            map.put(fctiVar.a, fctiVar.b);
            it = it3;
            r7 = obj6;
            Map map2 = linkedHashMap;
            if (it.hasNext()) {
                awjb awjbVar2 = (awjb) it.next();
                awjl awjlVar = awjbVar2.a;
                this.j = fdjxVar2;
                this.a = r7;
                this.b = obj3;
                this.c = map2;
                this.d = it;
                this.e = map2;
                this.f = awjbVar2;
                this.g = 2;
                obj = ((awmk) obj3).k(awjlVar, this);
                if (obj != fcylVar) {
                    linkedHashMap = map2;
                    awjbVar = awjbVar2;
                    map = map2;
                    it3 = it;
                    obj6 = r7;
                    fcti fctiVar2 = new fcti(obj, new awnc(awjbVar.c));
                    map.put(fctiVar2.a, fctiVar2.b);
                    it = it3;
                    r7 = obj6;
                    Map map22 = linkedHashMap;
                    if (it.hasNext()) {
                        awmk awmkVar2 = this.i;
                        fdkf fdkfVarA = ejaa.a(fdjxVar2, awmkVar2.h, new awmi(awmkVar2, r7, map22, null));
                        this.j = null;
                        this.a = null;
                        this.b = null;
                        this.c = null;
                        this.d = null;
                        this.e = null;
                        this.f = null;
                        this.g = 3;
                        Object objC = fdkfVarA.c(this);
                        if (objC != fcylVar) {
                            return objC;
                        }
                    }
                }
            }
            return fcylVar;
        }
        obj2 = this.a;
        fdjxVar = (fdjx) this.j;
        fctl.b(obj);
        obj3 = this.i;
        Iterable iterable = (Iterable) obj;
        linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable, 10)), 16));
        r7 = obj2;
        fdjxVar2 = fdjxVar;
        it = iterable.iterator();
        Map map222 = linkedHashMap;
        if (it.hasNext()) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        awmj awmjVar = new awmj(this.h, this.i, fcxyVar);
        awmjVar.j = obj;
        return awmjVar;
    }
}
