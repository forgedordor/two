package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import j$.util.Map;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqhd {
    public static final eksp a = eksp.c("BugleConnectivity");
    public final eosc b;
    public final fcsu c;
    public final fcsu d;
    public final Context e;
    public final cqem f;
    public final IntentFilter g;
    public final Map h = new csq();
    public final Map i = new csq();
    public final Object j = new Object();
    private final fcsu k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqhd(Context context, eosc eoscVar, eosc eoscVar2, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        this.e = context;
        this.b = eoscVar2;
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.k = fcsuVar3;
        IntentFilter intentFilter = new IntentFilter();
        this.g = intentFilter;
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.f = new cqem(eoscVar, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (r8 >= ((defpackage.crny) r7.d.b()).f()) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final cqgl a(int i) {
        synchronized (this.j) {
            Map map = this.h;
            Integer numValueOf = Integer.valueOf(i);
            cqgm cqgmVar = (cqgm) map.get(numValueOf);
            if (cqgmVar == null) {
                if (((aqsa) this.k.b()).a()) {
                    if (i >= 0) {
                        cqgmVar = (cqgm) Map.EL.computeIfAbsent(map, numValueOf, new Function() { // from class: cqha
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                cqhd cqhdVar = this.a;
                                return ((cqgn) cqhdVar.c.b()).a(new cqhc(cqhdVar), ((Integer) obj).intValue());
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        cqgmVar.b();
                    }
                    ((eksl) ((eksl) a.j()).h("com/google/android/apps/messaging/shared/util/connectivity/NetworkStateMonitorManager", "getNetworkState", 209, "NetworkStateMonitorManager.java")).r("getNetworkState: NetworkStateMonitor can't be registered for invalid subId %d.", i);
                    return cqgl.UNKNOWN;
                }
            }
            ((eksl) a.n().h("com/google/android/apps/messaging/shared/util/connectivity/NetworkStateMonitorManager", "getNetworkState", 216, "NetworkStateMonitorManager.java")).w("getNetworkState for subId %d: %s.", i, cqgmVar.a());
            return cqgmVar.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(cqew cqewVar, int i) {
        Integer numValueOf = Integer.valueOf(i);
        ArrayList arrayList = new ArrayList();
        java.util.Map map = this.i;
        Map.EL.putIfAbsent(map, numValueOf, arrayList);
        List list = (List) map.get(numValueOf);
        if (list == null || list.contains(cqewVar)) {
            return;
        }
        list.add(cqewVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i) {
        ((cqgm) Map.EL.computeIfAbsent(this.h, Integer.valueOf(i), new Function() { // from class: cqgx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                cqhd cqhdVar = this.a;
                return ((cqgn) cqhdVar.c.b()).a(new cqhc(cqhdVar), ((Integer) obj).intValue());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        })).b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        synchronized (this.j) {
            java.util.Map map = this.i;
            if (!map.isEmpty()) {
                ekqg ekqgVarListIterator = ekhx.o(map.keySet()).listIterator();
                while (ekqgVarListIterator.hasNext()) {
                    if (!e(((Integer) ekqgVarListIterator.next()).intValue())) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e(int i) {
        List list = (List) this.i.get(Integer.valueOf(i));
        return list == null || list.isEmpty();
    }
}
