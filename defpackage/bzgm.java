package defpackage;

import j$.util.Optional;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bzgm extends fcyz implements fdat {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ bzgt c;
    final /* synthetic */ bzbz d;
    final /* synthetic */ bnar e;
    final /* synthetic */ Optional f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzgm(bzgt bzgtVar, bzbz bzbzVar, bnar bnarVar, Optional optional, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = bzgtVar;
        this.d = bzbzVar;
        this.e = bnarVar;
        this.f = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bzgm) c((Map) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e8, code lost:
    
        if (r14 != r0) goto L27;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Map map;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            Map map2 = (Map) this.b;
            bzgt bzgtVar = this.c;
            bzbz bzbzVar = this.d;
            this.b = map2;
            this.a = 1;
            Object objA = bzgtVar.d.a(map2, bzbzVar, this);
            if (objA != fcylVar) {
                map = map2;
                obj = objA;
            }
            return fcylVar;
        }
        if (i != 1) {
            Map map3 = (Map) this.b;
            fctl.b(obj);
            map = map3;
            Map map4 = (Map) obj;
            LinkedHashMap linkedHashMap = new LinkedHashMap(fcwa.a(map4.size()));
            for (Map.Entry entry : map4.entrySet()) {
                Object key = entry.getKey();
                String str = (String) entry.getKey();
                Object objA2 = ((fctk) entry.getValue()).a;
                if (fctk.d(objA2)) {
                    try {
                        objA2 = new bzff((bzcc) objA2, map.get(str));
                    } catch (Throwable th) {
                        objA2 = fctl.a(th);
                    }
                }
                linkedHashMap.put(key, new fctk(objA2));
            }
            return linkedHashMap;
        }
        map = (Map) this.b;
        fctl.b(obj);
        Set setEntrySet = ((Map) obj).entrySet();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : setEntrySet) {
            Class<?> cls = ((Map.Entry) obj2).getValue().getClass();
            Object arrayList = linkedHashMap2.get(cls);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap2.put(cls, arrayList);
            }
            ((List) arrayList).add(obj2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(fcwa.a(linkedHashMap2.size()));
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Object key2 = entry2.getKey();
            List<Map.Entry> list = (List) entry2.getValue();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list, 10)), 16));
            for (Map.Entry entry3 : list) {
                fcti fctiVar = new fcti(entry3.getKey(), entry3.getValue());
                linkedHashMap4.put(fctiVar.a, fctiVar.b);
            }
            linkedHashMap3.put(key2, linkedHashMap4);
        }
        bzgt bzgtVar2 = this.c;
        bnar bnarVar = this.e;
        bzbz bzbzVar2 = this.d;
        Optional optional = this.f;
        this.b = map;
        this.a = 2;
        obj = bzgtVar2.b(linkedHashMap3, bnarVar, bzbzVar2, optional, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        bzgm bzgmVar = new bzgm(this.c, this.d, this.e, this.f, fcxyVar);
        bzgmVar.b = obj;
        return bzgmVar;
    }
}
