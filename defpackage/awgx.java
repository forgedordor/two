package defpackage;

import android.util.LruCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awgx implements cqci {
    public final LruCache a;
    private final awgu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awgx(awgu awguVar) {
        this.b = awguVar;
        this.a = new LruCache(awguVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(Object obj) {
        obj.getClass();
        return this.a.get(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        awgv awgvVar;
        Object obj2;
        awgx awgxVar;
        if (fcxyVar instanceof awgv) {
            awgvVar = (awgv) fcxyVar;
            int i = awgvVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                awgvVar.d = i - Integer.MIN_VALUE;
            } else {
                awgvVar = new awgv(this, fcxyVar);
            }
        }
        Object objA = awgvVar.b;
        Object obj3 = fcyl.a;
        int i2 = awgvVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            Object objA2 = a(obj);
            if (objA2 != null) {
                return objA2;
            }
            awgvVar.a = obj;
            awgvVar.e = this;
            awgvVar.d = 1;
            objA = fdatVar.a(obj, awgvVar);
            if (objA == obj3) {
                return obj3;
            }
            obj2 = obj;
            awgxVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            awgxVar = awgvVar.e;
            obj2 = awgvVar.a;
            fctl.b(objA);
        }
        LruCache lruCache = awgxVar.a;
        synchronized (lruCache) {
            Object obj4 = lruCache.get(obj2);
            if (obj4 != null) {
                return obj4;
            }
            lruCache.put(obj2, objA);
            return objA;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Set set, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        awgw awgwVar;
        Map mapK;
        Object objA;
        LinkedHashMap linkedHashMap;
        if (fcxyVar instanceof awgw) {
            awgwVar = (awgw) fcxyVar;
            int i = awgwVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                awgwVar.e = i - Integer.MIN_VALUE;
            } else {
                awgwVar = new awgw(this, fcxyVar);
            }
        }
        Object obj = awgwVar.c;
        Object obj2 = fcyl.a;
        int i2 = awgwVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : set) {
                Object objA2 = a(obj3);
                fcti fctiVar = objA2 != null ? new fcti(obj3, objA2) : null;
                if (fctiVar != null) {
                    arrayList.add(fctiVar);
                }
            }
            mapK = fcwa.k(arrayList);
            if (mapK.size() == set.size()) {
                return mapK;
            }
            Object objAt = fcva.at(set, mapK.keySet());
            awgwVar.a = set;
            awgwVar.b = mapK;
            awgwVar.e = 1;
            objA = fdatVar.a(objAt, awgwVar);
            if (objA == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj4 = awgwVar.b;
            Object obj5 = awgwVar.a;
            fctl.b(obj);
            mapK = obj4;
            set = obj5;
            objA = obj;
        }
        LruCache lruCache = this.a;
        Map map = (Map) objA;
        synchronized (lruCache) {
            linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(set, 10)), 16));
            for (Object obj6 : set) {
                Object objA3 = a(obj6);
                if (objA3 == null) {
                    objA3 = map.get(obj6);
                    if (objA3 != null) {
                        lruCache.put(obj6, objA3);
                    } else {
                        objA3 = null;
                    }
                    if (objA3 == null) {
                        objA3 = mapK.get(obj6);
                    }
                }
                if (objA3 == null) {
                    throw new IllegalStateException("delegate function did not return values for all keys.");
                }
                linkedHashMap.put(obj6, objA3);
            }
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        return this.a.put(obj, obj2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object e(Object obj) {
        obj.getClass();
        return this.a.remove(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        this.a.evictAll();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(Map map) {
        map.getClass();
        synchronized (this.a) {
            fcxe fcxeVar = new fcxe();
            for (Map.Entry entry : map.entrySet()) {
                Object objD = d(entry.getKey(), entry.getValue());
                if (objD != null) {
                    fcxeVar.put(entry.getKey(), objD);
                }
            }
            fcwa.b(fcxeVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqci
    public final void i(int i) {
        if (i >= this.b.b) {
            f();
        }
    }
}
