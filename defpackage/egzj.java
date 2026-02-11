package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egzj extends egzh implements egzo {
    public final Object a = new Object();
    public final Map b = new csq();
    private final ekni c = new ekfg();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(Object obj, egzn egznVar) {
        ekhg ekhgVar = new ekhg();
        Map map = this.b;
        ekhj ekhjVar = (ekhj) map.get(obj);
        if (ekhjVar != null) {
            ekhgVar.b(ekhjVar);
        }
        ekhgVar.c(egznVar);
        map.put(obj, ekhgVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void g(Object obj, egzn egznVar) {
        Map map = this.b;
        ekhj ekhjVar = (ekhj) map.get(obj);
        ejwl.m(ekhjVar != null, "Failed to remove a subscription key. State is corrupted.");
        ekhg ekhgVar = new ekhg();
        ekhgVar.b(ekhjVar);
        int iB = ekhjVar.b(egznVar) - 1;
        eknt ekntVar = ekhgVar.a;
        ekntVar.getClass();
        if (iB != 0) {
            if (ekhgVar.b) {
                ekhgVar.a = new eknt(ekntVar);
                ekhgVar.c = false;
            }
        } else if (ekhgVar.c) {
            iB = 0;
            if (ekhgVar.b) {
            }
        } else {
            ekhgVar.a = new eknu(ekntVar);
            ekhgVar.c = true;
            iB = 0;
        }
        ekhgVar.b = false;
        egznVar.getClass();
        if (iB == 0) {
            ekhgVar.a.f(egznVar, ekfh.b(egznVar));
        } else {
            ekhgVar.a.p(egznVar, iB);
        }
        map.put(obj, ekhgVar.a());
        if (((ekhj) map.get(obj)).isEmpty()) {
            map.remove(obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean h(egzl egzlVar) {
        return this.c.a(egzlVar, 1) == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean i(egzl egzlVar) {
        int iD = this.c.d(egzlVar, 1);
        ejwl.l(iD > 0);
        return iD == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egzh
    public final void a(ListenableFuture listenableFuture, Object obj) {
        c(listenableFuture, obj, egzm.a, ejud.a, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egzh
    public final void b(ListenableFuture listenableFuture, Object obj) {
        c(listenableFuture, obj, egzm.b, ejud.a, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(ListenableFuture listenableFuture, Object obj, egzm egzmVar, ejwi ejwiVar, Executor executor) {
        eiiy.e();
        eork.r(listenableFuture, eiid.h(new egzi(this, obj, egzmVar, ejwiVar)), executor);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egzo
    public final void d(Object obj, egzn egznVar) {
        ecem.c();
        obj.getClass();
        css cssVar = new css();
        synchronized (this.a) {
            if (obj instanceof egyk) {
                ekqg ekqgVarListIterator = ((egyk) obj).a().listIterator();
                while (ekqgVarListIterator.hasNext()) {
                    Object next = ekqgVarListIterator.next();
                    f(next, egznVar);
                    if (next instanceof egzl) {
                        egzl egzlVar = (egzl) next;
                        if (h(egzlVar)) {
                            cssVar.add(egzlVar);
                        }
                    }
                }
            } else {
                f(obj, egznVar);
                if (obj instanceof egzl) {
                    egzl egzlVar2 = (egzl) obj;
                    if (h(egzlVar2)) {
                        cssVar.add(egzlVar2);
                    }
                }
            }
        }
        csr csrVar = new csr(cssVar);
        while (csrVar.hasNext()) {
            ((egzl) csrVar.next()).a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egzo
    public final void e(Object obj, egzn egznVar) {
        ecem.c();
        obj.getClass();
        css cssVar = new css();
        synchronized (this.a) {
            if (obj instanceof egyk) {
                ekqg ekqgVarListIterator = ((egyk) obj).a().listIterator();
                while (ekqgVarListIterator.hasNext()) {
                    Object next = ekqgVarListIterator.next();
                    g(next, egznVar);
                    if (next instanceof egzl) {
                        egzl egzlVar = (egzl) next;
                        if (i(egzlVar)) {
                            cssVar.add(egzlVar);
                        }
                    }
                }
            } else {
                g(obj, egznVar);
                if (obj instanceof egzl) {
                    egzl egzlVar2 = (egzl) obj;
                    if (i(egzlVar2)) {
                        cssVar.add(egzlVar2);
                    }
                }
            }
        }
        csr csrVar = new csr(cssVar);
        while (csrVar.hasNext()) {
            ((egzl) csrVar.next()).b();
        }
    }
}
