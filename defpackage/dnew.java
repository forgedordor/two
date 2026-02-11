package defpackage;

import j$.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnew extends fcyz implements fdap {
    Object a;
    Object b;
    Object c;
    int d;
    int e;
    final /* synthetic */ dnfa f;
    final /* synthetic */ Iterable g;
    final /* synthetic */ Instant h;
    final /* synthetic */ dnce i;
    final /* synthetic */ int j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnew(dnfa dnfaVar, Iterable iterable, Instant instant, dnce dnceVar, int i, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.f = dnfaVar;
        this.g = iterable;
        this.h = instant;
        this.i = dnceVar;
        this.j = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c A[Catch: all -> 0x00ab, TryCatch #0 {all -> 0x00ab, blocks: (B:8:0x0060, B:10:0x0064, B:12:0x0068, B:15:0x0070, B:17:0x007c, B:18:0x0082, B:14:0x006c), top: B:25:0x0060 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        int i;
        Map map;
        feav feavVar;
        Object obj2;
        Map mapM;
        fcyl fcylVar = fcyl.a;
        if (this.e != 0) {
            i = this.d;
            Object obj3 = this.c;
            Object obj4 = this.b;
            Object obj5 = this.a;
            fctl.b(obj);
            obj2 = obj3;
            feavVar = obj4;
            map = obj5;
        } else {
            fctl.b(obj);
            final dnfa dnfaVar = this.f;
            final Iterable iterable = this.g;
            final Instant instant = this.h;
            final dnce dnceVar = this.i;
            Map map2 = (Map) dnfaVar.c.d("FrecencyProcessor#computeFrecencyScores", new fdae() { // from class: dneu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    dnfa dnfaVar2;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it = iterable.iterator();
                    while (true) {
                        dnfaVar2 = dnfaVar;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        Object objInvoke = dnfaVar2.d.invoke((dnft) next);
                        Object arrayList = linkedHashMap.get(objInvoke);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(objInvoke, arrayList);
                        }
                        ((List) arrayList).add(next);
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(fcwa.a(linkedHashMap.size()));
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        Object key = entry.getKey();
                        Object key2 = entry.getKey();
                        Iterator it2 = ((List) entry.getValue()).iterator();
                        double dA = 0.0d;
                        while (it2.hasNext()) {
                            dnce dnceVar2 = dnceVar;
                            dA += dnfaVar2.a((dnft) it2.next(), instant, dnceVar2);
                        }
                        linkedHashMap2.put(key, new dnes(key2, dA));
                    }
                    return linkedHashMap2;
                }
            });
            ((ekrd) dnfa.a.f().h("com/google/android/libraries/compose/core/data/usage/FrecencyProcessor$computeFrecent$2", "invokeSuspend", 55, "FrecencyProcessor.kt")).r("Number of scores: %x", map2.size());
            int i2 = this.j;
            this.a = map2;
            feav feavVar2 = dnfaVar.e;
            this.b = feavVar2;
            this.c = dnfaVar;
            this.d = i2;
            this.e = 1;
            if (feavVar2.b(this) == fcylVar) {
                return fcylVar;
            }
            i = i2;
            obj2 = dnfaVar;
            feavVar = feavVar2;
            map = map2;
        }
        try {
            if (map instanceof Map) {
                boolean z = map instanceof fdcn;
                mapM = map;
                if (z) {
                    boolean z2 = map instanceof fdcr;
                    mapM = map;
                    if (!z2) {
                        mapM = fcwa.m(map);
                    }
                }
            }
            ((dnfa) obj2).f = mapM;
            Map map3 = ((dnfa) obj2).f;
            if (map3 == null) {
                fdbq.c("scores");
                map3 = null;
            }
            fdev fdevVarE = ((dnfa) obj2).e(map3, i);
            feavVar.d();
            ((ekrd) dnfa.a.f().h("com/google/android/libraries/compose/core/data/usage/FrecencyProcessor$computeFrecent$2", "invokeSuspend", 62, "FrecencyProcessor.kt")).t("Has computed frecents: %b", Boolean.valueOf(fdevVarE.a().hasNext()));
            return fdevVarE;
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new dnew(this.f, this.g, this.h, this.i, this.j, (fcxy) obj).b(fctx.a);
    }
}
