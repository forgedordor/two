package defpackage;

import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drvp {
    private static final ekrg b = ekrg.c("com/google/android/libraries/inputmethod/notificationcenter/ComponentsReadinessManager");
    private static final Map c = new ConcurrentHashMap();
    public static final Map a = new ConcurrentHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        dryh.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private drvp() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(drvl drvlVar) {
        if (drxl.a) {
            drvo drvoVar = (drvo) a.get(drvlVar.getClass());
            if (drvoVar == null || drvoVar.b != drvlVar) {
                throw new IllegalArgumentException(String.valueOf(String.valueOf(drvlVar)).concat(" is not a valid component tag"));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(String str, boolean z) {
        if (drxl.a && z) {
            throw new IllegalStateException(str);
        }
        ((ekrd) ((ekrd) b.j()).h("com/google/android/libraries/inputmethod/notificationcenter/ComponentsReadinessManager", "logErrorMessage", 616, "ComponentsReadinessManager.java")).t("%s", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(String str, drvl drvlVar) {
        synchronized (drvp.class) {
            Class<?> cls = drvlVar.getClass();
            Map map = c;
            drvo drvoVar = (drvo) map.get(str);
            Map map2 = a;
            drvo drvoVar2 = (drvo) map2.get(cls);
            if (drvoVar == null && drvoVar2 == null) {
                drvo drvoVar3 = new drvo(str, drvlVar);
                map.put(str, drvoVar3);
                map2.put(cls, drvoVar3);
            } else if (drvoVar != drvoVar2 || (drvoVar2 != null && drvoVar2.b != drvlVar)) {
                throw new IllegalArgumentException(a.x(str, " component is already registered with a different value."));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037 A[Catch: all -> 0x0094, TryCatch #0 {, blocks: (B:11:0x002d, B:13:0x0033, B:16:0x0037, B:18:0x003f, B:21:0x0046, B:22:0x0056, B:24:0x005c, B:25:0x0076, B:29:0x0081), top: B:45:0x002d, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(final drvl drvlVar) {
        a(drvlVar);
        final drvv drvvVarA = drvv.a();
        final Class<?> cls = drvlVar.getClass();
        drxt drxtVarB = drvv.b(drxu.b(drxu.a(cls)));
        try {
            Predicate predicate = drvlVar instanceof drvr ? new Predicate() { // from class: drvu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate and(Predicate predicate2) {
                    return Predicate$CC.$default$and(this, predicate2);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                /* renamed from: negate */
                public final /* synthetic */ Predicate mo538negate() {
                    return Predicate$CC.$default$negate(this);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate or(Predicate predicate2) {
                    return Predicate$CC.$default$or(this, predicate2);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    ConcurrentHashMap concurrentHashMap = drvvVarA.e;
                    Class cls2 = (Class) obj;
                    drvq drvqVar = drvlVar;
                    return (cls2 == cls && Objects.equals((drvr) concurrentHashMap.put(cls2, drvqVar), drvqVar)) ? false : true;
                }
            } : null;
            Class<?> superclass = cls;
            do {
                final ConcurrentHashMap concurrentHashMap = drvvVarA.c;
                Function function = new Function() { // from class: drvt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function2) {
                        return Function$CC.$default$andThen(this, function2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return (WeakHashMap) concurrentHashMap.get((Class) obj);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function2) {
                        return Function$CC.$default$compose(this, function2);
                    }
                };
                synchronized (superclass) {
                    if (predicate != null) {
                        if (!predicate.test(superclass)) {
                            if (superclass == cls) {
                                break;
                            }
                        } else {
                            WeakHashMap weakHashMap = (WeakHashMap) function.apply(superclass);
                            if (weakHashMap != null && !weakHashMap.isEmpty()) {
                                drvx[] drvxVarArr = new drvx[weakHashMap.size()];
                                int i = 0;
                                for (Map.Entry entry : weakHashMap.entrySet()) {
                                    drvx drvxVar = (drvx) entry.getValue();
                                    drvxVarArr[i] = drvxVar;
                                    drvxVar.a(cls, drvlVar, (drvw) entry.getKey());
                                    i++;
                                }
                                for (int i2 = 0; i2 < i; i2++) {
                                    drvxVarArr[i2].b();
                                }
                            }
                        }
                    }
                }
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    break;
                }
            } while (drvq.class.isAssignableFrom(superclass));
            drxtVarB.close();
        } catch (Throwable th) {
            try {
                drxtVarB.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
