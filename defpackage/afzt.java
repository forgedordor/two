package defpackage;

import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afzt implements afzc, afza {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/navigation/NavigationRouterImpl");
    private final agal b;
    private final fcsu c;
    private final Set d;
    private final fduf e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afzt(agal agalVar, fcsu fcsuVar) {
        agalVar.getClass();
        this.b = agalVar;
        this.c = fcsuVar;
        this.d = new LinkedHashSet();
        this.e = fdvf.a(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afza
    public final fdvc a() {
        return this.b.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afza
    public final void b(int i) {
        agal agalVar = this.b;
        agalVar.c(i);
        agalVar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afza
    public final void c(int i, Object obj) {
        agal agalVar = this.b;
        agalVar.d(i, obj);
        agalVar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afza
    public final void d(int i) {
        this.b.e(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afza
    public final void e(afzy afzyVar, boolean z) {
        fcsu fcsuVar = this.c;
        Optional optional = (Optional) fcsuVar.b();
        final fdap fdapVar = new fdap() { // from class: afzp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((ahbj) obj).k());
            }
        };
        if (((Boolean) optional.map(new Function() { // from class: afzq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return fdapVar.invoke(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(false)).booleanValue()) {
            ((ahbj) ((Optional) fcsuVar.b()).get()).e(afzyVar, z);
            return;
        }
        if (z) {
            this.d.remove(afzyVar);
        } else {
            this.d.add(afzyVar);
        }
        if (fdbq.f(afzyVar, agbf.a)) {
            this.e.f(Boolean.valueOf(z));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008b  */
    @Override // defpackage.afzc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(afzx afzxVar, fcxy fcxyVar) throws Throwable {
        Object obj;
        ekrg ekrgVar = a;
        ((ekrd) ekrgVar.e().h("com/google/android/apps/messaging/navigation/NavigationRouterImpl", "navigate", 82, "NavigationRouterImpl.kt")).t("Navigation requested to %s", afzxVar);
        fcyk fcykVar = new fcyk(fcym.c(fcxyVar), fcyl.b);
        if (this.d.contains(afzxVar)) {
            ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/navigation/NavigationRouterImpl", "navigate", 86, "NavigationRouterImpl.kt")).q("Attempting to navigate to disabled navigation target.");
            fcykVar.w(fctl.a(new afzb()));
        } else {
            try {
                this.b.g(afzxVar, fcykVar);
            } catch (Exception e) {
                ((ekrd) ((ekrd) a.j()).g(e).h("com/google/android/apps/messaging/navigation/NavigationRouterImpl", "navigate", 100, "NavigationRouterImpl.kt")).q("Navigation request failed.");
                fcykVar.w(fctl.a(e));
            }
        }
        Object obj2 = fcykVar.result;
        fcyl fcylVar = fcyl.b;
        if (obj2 == fcylVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = fcyk.a;
            obj = fcyl.a;
            if (!fcyj.a(atomicReferenceFieldUpdater, fcykVar, fcylVar, obj)) {
                obj2 = fcykVar.result;
                if (obj2 != fcyl.c) {
                    obj = fcyl.a;
                } else {
                    if (obj2 instanceof fctj) {
                        throw ((fctj) obj2).a;
                    }
                    obj = obj2;
                }
            }
        } else if (obj2 != fcyl.c) {
        }
        if (obj == fcyl.a) {
            fcxyVar.getClass();
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afzc
    public final fdvc g() {
        fcsu fcsuVar = this.c;
        Optional optional = (Optional) fcsuVar.b();
        final fdap fdapVar = new fdap() { // from class: afzl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((ahbj) obj).k());
            }
        };
        return ((Boolean) optional.map(new Function() { // from class: afzm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return fdapVar.invoke(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(false)).booleanValue() ? ((ahbj) ((Optional) fcsuVar.b()).get()).g() : this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afzc
    public final void h(afzv afzvVar) throws afzb {
        ekrg ekrgVar = a;
        ((ekrd) ekrgVar.e().h("com/google/android/apps/messaging/navigation/NavigationRouterImpl", "navigate", 43, "NavigationRouterImpl.kt")).t("Navigation requested to %s", afzvVar);
        fcsu fcsuVar = this.c;
        Optional optional = (Optional) fcsuVar.b();
        final fdap fdapVar = new fdap() { // from class: afzj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((ahbj) obj).k());
            }
        };
        if (((Boolean) optional.map(new Function() { // from class: afzk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return fdapVar.invoke(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(false)).booleanValue()) {
            ((ahbj) ((Optional) fcsuVar.b()).get()).h(afzvVar);
        } else {
            if (this.d.contains(afzvVar)) {
                ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/navigation/NavigationRouterImpl", "navigate", 50, "NavigationRouterImpl.kt")).q("Attempting to navigate to disabled navigation target.");
                throw new afzb();
            }
            this.b.f(afzvVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afzc
    public final boolean i(afzy afzyVar) {
        fcsu fcsuVar = this.c;
        Optional optional = (Optional) fcsuVar.b();
        final fdap fdapVar = new fdap() { // from class: afzr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((ahbj) obj).k());
            }
        };
        return ((Boolean) optional.map(new Function() { // from class: afzs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return fdapVar.invoke(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(false)).booleanValue() ? ((ahbj) ((Optional) fcsuVar.b()).get()).i(afzyVar) : !this.d.contains(afzyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afzc
    public final boolean j(afzv afzvVar) {
        ((ekrd) a.e().h("com/google/android/apps/messaging/navigation/NavigationRouterImpl", "tryNavigate", 61, "NavigationRouterImpl.kt")).t("Navigation requested to %s", afzvVar);
        fcsu fcsuVar = this.c;
        Optional optional = (Optional) fcsuVar.b();
        final fdap fdapVar = new fdap() { // from class: afzn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((ahbj) obj).k());
            }
        };
        if (((Boolean) optional.map(new Function() { // from class: afzo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return fdapVar.invoke(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(false)).booleanValue()) {
            return ((ahbj) ((Optional) fcsuVar.b()).get()).j(afzvVar);
        }
        try {
            h(afzvVar);
            return true;
        } catch (Exception e) {
            ((ekrd) ((ekrd) a.j()).g(e).h("com/google/android/apps/messaging/navigation/NavigationRouterImpl", "tryNavigate", 71, "NavigationRouterImpl.kt")).q("Navigation request failed.");
            return false;
        }
    }
}
