package defpackage;

import android.text.TextUtils;
import j$.util.Map;
import j$.util.function.Function$CC;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caiy {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/restore/CmsListItemsPrefetchCache");
    private final fdjx b;
    private final Map c;
    private final Map d;
    private final Map e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public caiy(fdjx fdjxVar) {
        fdjxVar.getClass();
        this.b = fdjxVar;
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Map e(Class cls) {
        Map map;
        if (fdbq.f(cls, eqnd.class)) {
            map = this.c;
        } else if (fdbq.f(cls, eqjv.class)) {
            map = this.d;
        } else {
            if (!fdbq.f(cls, eqnl.class)) {
                throw new UnsupportedOperationException("Unrecognized entity type.");
            }
            map = this.e;
        }
        fdcm.g(map);
        return map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(eiju eijuVar, fdap fdapVar, Class cls) {
        return auvw.c(this.b, fcyi.a, fdjz.a, new caix(this, eijuVar, fdapVar, cls, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b(String str, Class cls) {
        eiju eijuVar;
        str.getClass();
        Map mapE = e(cls);
        synchronized (mapE) {
            eijuVar = (eiju) mapE.remove(str);
        }
        return eijuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(eiju eijuVar, fdap fdapVar, Class cls, fcxy fcxyVar) {
        caiw caiwVar;
        final fdap fdapVar2;
        eiju eijuVar2;
        if (fcxyVar instanceof caiw) {
            caiwVar = (caiw) fcxyVar;
            int i = caiwVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                caiwVar.d = i - Integer.MIN_VALUE;
            } else {
                caiwVar = new caiw(this, fcxyVar);
            }
        }
        Object objC = caiwVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = caiwVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            caiwVar.a = fdapVar;
            caiwVar.e = cls;
            caiwVar.d = 1;
            objC = fdxs.c(eijuVar, caiwVar);
            fdapVar2 = fdapVar;
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cls = caiwVar.e;
            Object obj = caiwVar.a;
            fctl.b(objC);
            fdapVar2 = obj;
        }
        cpvs cpvsVar = (cpvs) objC;
        String str = cpvsVar.b;
        if (!TextUtils.isEmpty(str)) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleCms");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/restore/CmsListItemsPrefetchCache", "prefetchNextPage", 85, "CmsListItemsPrefetchCache.kt")).t("Prefetching page %s", str);
            Map mapE = e(cls);
            synchronized (mapE) {
                final fdap fdapVar3 = new fdap() { // from class: caiu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        String str2 = (String) obj2;
                        str2.getClass();
                        return (eiju) fdapVar2.invoke(str2);
                    }
                };
                eijuVar2 = (eiju) Map.EL.computeIfAbsent(mapE, str, new Function() { // from class: caiv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return fdapVar3.invoke(obj2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
            }
            eijuVar2.getClass();
        }
        cpvsVar.getClass();
        return cpvsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        java.util.Map map = this.c;
        synchronized (map) {
            map.clear();
        }
        java.util.Map map2 = this.d;
        synchronized (map2) {
            map2.clear();
        }
        java.util.Map map3 = this.e;
        synchronized (map3) {
            map3.clear();
        }
    }
}
