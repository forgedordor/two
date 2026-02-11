package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fhft {
    public final axky a;
    public final egbf b;
    public final egzh c;
    public final fdjx d;
    public final fcsu e;
    public final efwo f;
    private final Optional g;
    private final fctc h = fctd.a(new fdae() { // from class: fhfp
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            uda udaVar = (uda) fdct.b((Optional) ((eyig) this.a.e).a);
            return Boolean.valueOf(udaVar != null ? udaVar.a() : false);
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fhft(axky axkyVar, egbf egbfVar, egzh egzhVar, fdjx fdjxVar, Optional optional, fcsu fcsuVar, efwo efwoVar) {
        this.a = axkyVar;
        this.b = egbfVar;
        this.c = egzhVar;
        this.d = fdjxVar;
        this.g = optional;
        this.e = fcsuVar;
        this.f = efwoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009d, code lost:
    
        if (r8 != r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(efwo efwoVar, fcxy fcxyVar) throws Throwable {
        fhfs fhfsVar;
        if (fcxyVar instanceof fhfs) {
            fhfsVar = (fhfs) fcxyVar;
            int i = fhfsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fhfsVar.c = i - Integer.MIN_VALUE;
            } else {
                fhfsVar = new fhfs(this, fcxyVar);
            }
        }
        Object objC = fhfsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fhfsVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            if (efwoVar != null) {
                ListenableFuture listenableFutureC = this.b.c(efwoVar);
                fhfsVar.c = 1;
                objC = fdxs.c(listenableFutureC, fhfsVar);
                if (objC != fcylVar) {
                }
                return fcylVar;
            }
            z = true;
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            if (!((Boolean) objC).booleanValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        fctl.b(objC);
        if (!fdbq.f(((egbe) objC).b().k, "pseudonymous")) {
            if (cpyl.a() && ((Boolean) ((cczi) cqaa.a.get()).e()).booleanValue()) {
                Optional optional = this.g;
                if (!optional.isEmpty() && !((Boolean) this.h.a()).booleanValue()) {
                    cqaa cqaaVar = (cqaa) optional.get();
                    fhfsVar.c = 2;
                    objC = cqaaVar.a();
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
