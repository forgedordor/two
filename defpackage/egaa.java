package defpackage;

import android.content.Intent;
import android.util.Pair;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egaa {
    public final egcd a;
    public final Set b;
    private final Map c;
    private final Map d;
    private final Map e;
    private final efyt f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egaa(egcd egcdVar, Map map, Map map2, Map map3, Set set, efyt efytVar) {
        this.a = egcdVar;
        this.c = map;
        this.d = map2;
        this.e = map3;
        this.b = set;
        this.f = efytVar;
        Boolean bool = false;
        bool.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ekgb a(List list) {
        if (list == null) {
            return this.f.e();
        }
        if (list.isEmpty()) {
            return ekoe.a;
        }
        ekfw ekfwVarD = ekgb.d(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fcsu fcsuVar = (fcsu) this.e.get((Class) it.next());
            fcsuVar.getClass();
            ekfwVarD.h((efyq) fcsuVar.b());
        }
        return ekfwVarD.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ListenableFuture b(final efwo efwoVar, final List list, final Intent intent, final efxb efxbVar) {
        return eooq.g(this.a.a(efwoVar), eiid.d(new eooz() { // from class: efzq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return this.a.e(efwoVar, list, intent, efxbVar);
            }
        }), eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ListenableFuture c(final ListenableFuture listenableFuture, final List list, final Intent intent) {
        return eooq.g(listenableFuture, eiid.d(new eooz() { // from class: efzt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                efwo efwoVar;
                efxe efxeVar = (efxe) obj;
                if (efxeVar.c != null || (efwoVar = efxeVar.a) == null) {
                    return listenableFuture;
                }
                return this.a.e(efwoVar, list, intent, efxeVar.e);
            }
        }), eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:11:0x0065 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    final ListenableFuture d(final efzi efziVar, List list, final efxb efxbVar) {
        Object obj;
        ArrayList arrayList = new ArrayList(((ekoe) list).c);
        ekqh it = ((ekgb) list).iterator();
        while (it.hasNext()) {
            Class cls = (Class) it.next();
            if (efzf.class.isAssignableFrom(cls)) {
                ejwl.p(!efzh.class.isAssignableFrom(cls), "An account selector should only implement either AutoSelectorKey or InteractiveSelectorKey, but not both. Found %s that implements both keys", cls);
                Map map = this.c;
                ejwl.p(map.containsKey(cls), "Selector with key: [%s] not found, did you forget to include the module providing the selector for this key?", cls);
                obj = map.get(cls);
            } else {
                if (!efzh.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("No selector registered for key: ".concat(String.valueOf(String.valueOf(cls))));
                }
                ejwl.p(!efzf.class.isAssignableFrom(cls), "An account selector should only implement either AutoSelectorKey or InteractiveSelectorKey, but not both. Found %s that implements both keys", cls);
                Map map2 = this.d;
                ejwl.p(map2.containsKey(cls), "Selector with key: [%s] not found, did you forget to include the module providing the selector for this key?", cls);
                obj = map2.get(cls);
            }
            final fcsu fcsuVar = (fcsu) obj;
            arrayList.add(new eooy() { // from class: efzs
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooy
                public final ListenableFuture a() {
                    final efzc efzcVar = (efzc) fcsuVar.b();
                    return eooq.f(efzcVar.a(efziVar), new ejvr() { // from class: efzr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            return Pair.create(efzcVar, obj2);
                        }
                    }, eoqg.a);
                }
            });
        }
        ejwm ejwmVar = new ejwm() { // from class: efzu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejwm
            public final boolean a(Object obj2) {
                return ((Pair) obj2).second != null;
            }
        };
        eoqg eoqgVar = eoqg.a;
        return eooq.g(egax.a(arrayList, ejwmVar, eoqgVar), eiid.d(new eooz() { // from class: efzv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
            /* JADX WARN: Removed duplicated region for block: B:10:0x005a A[Catch: all -> 0x006f, TRY_LEAVE, TryCatch #1 {all -> 0x006f, blocks: (B:4:0x000e, B:6:0x0014, B:7:0x0033, B:9:0x0039, B:10:0x005a), top: B:22:0x000e }] */
            @Override // defpackage.eooz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final ListenableFuture a(Object obj2) {
                ListenableFuture listenableFutureG;
                Pair pair = (Pair) obj2;
                eieu eieuVarK = eiiy.k("AccountUiService handle selection result");
                final egaa egaaVar = this.a;
                final efxb efxbVar2 = efxbVar;
                if (pair != null) {
                    try {
                        if (pair.first instanceof efzg) {
                            listenableFutureG = eooq.f(((efzg) pair.first).b((Intent) pair.second), eiid.a(new ejvr() { // from class: efzw
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj3) {
                                    Intent intent = (Intent) obj3;
                                    eieu eieuVarK2 = eiiy.k("AccountUiService useIntent");
                                    try {
                                        efxe efxeVar = new efxe(null, egbs.a, null, intent, efxbVar2);
                                        eieuVarK2.close();
                                        return efxeVar;
                                    } finally {
                                    }
                                }
                            }), eoqg.a);
                            eieuVarK.b(listenableFutureG);
                        } else if (pair.first instanceof efze) {
                            final efwo efwoVar = (efwo) pair.second;
                            final efze efzeVar = (efze) pair.first;
                            listenableFutureG = eooq.g(egaaVar.a.c(efwoVar), eiid.d(new eooz() { // from class: efzp
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eooz
                                public final ListenableFuture a(Object obj3) {
                                    egbe egbeVar = (egbe) obj3;
                                    boolean zContains = egaaVar.b.contains(egbeVar.b().k);
                                    efze efzeVar2 = efzeVar;
                                    final efwo efwoVar2 = efwoVar;
                                    if (!zContains) {
                                        ejwl.m(egbeVar.c() != 3, "Can't auto-select disabled accounts.");
                                    }
                                    final efxb efxbVar3 = efxbVar2;
                                    ejwl.m(efxbVar3.a.compareAndSet(false, true), "AccountOperationContext is already in the mutable state. This may be caused by concurrent access to the object, which is forbidden.");
                                    efxa efxaVar = new efxa(efxbVar3);
                                    try {
                                        ListenableFuture listenableFutureC = efzeVar2.c(efwoVar2);
                                        efxaVar.close();
                                        return eooq.f(listenableFutureC, eiid.a(new ejvr() { // from class: efzz
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj4) {
                                                eieu eieuVarK2 = eiiy.k("AccountUiService useAccount");
                                                efxb efxbVar4 = efxbVar3;
                                                try {
                                                    efxe efxeVar = new efxe(efwoVar2, egbs.a, null, null, efxbVar4);
                                                    eieuVarK2.close();
                                                    return efxeVar;
                                                } finally {
                                                }
                                            }
                                        }), eoqg.a);
                                    } catch (Throwable th) {
                                        try {
                                            efxaVar.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                        throw th;
                                    }
                                }
                            }), eoqg.a);
                            eieuVarK.b(listenableFutureG);
                        } else {
                            listenableFutureG = eork.i(new efxe(null, egbs.a, null, null, efxbVar2));
                            eieuVarK.b(listenableFutureG);
                        }
                    } finally {
                    }
                }
                eieuVarK.close();
                return listenableFutureG;
            }
        }), eoqgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ListenableFuture e(final efwo efwoVar, List list, Intent intent, final efxb efxbVar) {
        return eooq.g(this.f.g(efwoVar, a(list), intent), eiid.d(new eooz() { // from class: efzx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                final egbd egbdVar = (egbd) obj;
                boolean zC = egbdVar.c();
                efwo efwoVar2 = efwoVar;
                final efxb efxbVar2 = efxbVar;
                if (zC) {
                    return eooq.f(this.a.a.c(efwoVar2), eiid.a(new ejvr() { // from class: efzy
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            egbe egbeVar = (egbe) obj2;
                            efwo efwoVarA = egbeVar.a();
                            egbs egbsVarB = egbeVar.b();
                            egbd egbdVar2 = egbdVar;
                            ejwl.m(egbdVar2.c(), "Trying to propagate AccountInfo for invalid account.");
                            return new efxe(efwoVarA, egbsVarB, egbdVar2, null, efxbVar2);
                        }
                    }), eoqg.a);
                }
                ejwl.l(!egbdVar.c());
                return eork.i(new efxe(efwoVar2, egbs.a, egbdVar, null, efxbVar2));
            }
        }), eoqg.a);
    }
}
