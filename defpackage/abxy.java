package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abxy implements afju {
    public final Optional a;
    private final fdjx b;
    private final fcsu c;
    private final egyt d;
    private efwo e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abxy(fdjx fdjxVar, Optional optional, fcsu fcsuVar, egyt egytVar) {
        fdjxVar.getClass();
        optional.getClass();
        fcsuVar.getClass();
        egytVar.getClass();
        this.b = fdjxVar;
        this.a = optional;
        this.c = fcsuVar;
        this.d = egytVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afju
    public final void a(efwo efwoVar) {
        if (this.a.isEmpty() || fdbq.f(efwoVar, this.e)) {
            return;
        }
        this.e = efwoVar;
        auvw.k(this.b, null, null, new abxw(this, efwoVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(efwo efwoVar, fcxy fcxyVar) {
        abxx abxxVar;
        Object obj;
        Object next;
        if (fcxyVar instanceof abxx) {
            abxxVar = (abxx) fcxyVar;
            int i = abxxVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                abxxVar.d = i - Integer.MIN_VALUE;
            } else {
                abxxVar = new abxx(this, fcxyVar);
            }
        }
        Object objC = abxxVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = abxxVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                ListenableFuture listenableFutureA = this.d.a(((egbf) this.c.b()).b(), egzr.DONT_CARE);
                listenableFutureA.getClass();
                abxxVar.a = efwoVar;
                abxxVar.d = 1;
                objC = fdxs.c(listenableFutureA, abxxVar);
                obj = efwoVar;
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = abxxVar.a;
                fctl.b(objC);
                obj = obj2;
            }
            objC.getClass();
            Iterator it = ((Iterable) objC).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (fdbq.f(((egbe) next).a(), obj)) {
                    break;
                }
            }
            return (egbe) next;
        } catch (Exception unused) {
            return null;
        }
    }
}
