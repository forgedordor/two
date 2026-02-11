package defpackage;

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class drtw implements drly {
    public static final drtw a = new drtw();
    private volatile drty e;
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    private final Map d = new HashMap();
    public final Map c = new WeakHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drtw() {
        drlx.a.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final drtv a(Class cls, String str, Object obj) {
        Map map;
        drtv drtvVar;
        ConcurrentHashMap concurrentHashMap = this.b;
        drtv drtvVar2 = (drtv) concurrentHashMap.get(str);
        if (drtvVar2 != null) {
            Class cls2 = drtvVar2.b;
            if (cls2 != cls) {
                if (drxl.a) {
                    throw new IllegalStateException(a.G(str, cls2, "Flag [", "] with different type already exists: "));
                }
                concurrentHashMap.remove(str);
                if (!drxl.a) {
                }
                drtvVar2 = new drtv(str, cls);
                map = this.d;
                synchronized (map) {
                }
            }
        } else {
            if (!drxl.a && (TextUtils.isEmpty(str) || !str.matches("^[a-zA-Z0-9_]*$"))) {
                throw new IllegalStateException(a.a(str, "Invalid flag name [", "]"));
            }
            drtvVar2 = new drtv(str, cls);
            map = this.d;
            synchronized (map) {
                Set set = (Set) map.remove(str);
                if (set != null) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        drtvVar2.g((drtz) it.next());
                    }
                }
                drtvVar = (drtv) concurrentHashMap.putIfAbsent(str, drtvVar2);
            }
            if (drtvVar != null) {
                drtvVar2 = drtvVar;
            }
        }
        drtvVar2.i(obj);
        return drtvVar2;
    }
}
