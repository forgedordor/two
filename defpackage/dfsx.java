package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfsx extends eyix {
    private final eyir b;
    private final eyir c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfsx(eyik eyikVar, eyik eyikVar2, eyir eyirVar, eyir eyirVar2) {
        super(eyikVar2, new eyji(dfsx.class), eyikVar);
        this.b = eyje.c(eyirVar);
        this.c = eyje.c(eyirVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyix
    public final /* bridge */ /* synthetic */ ListenableFuture b(Object obj) {
        Optional optionalOfNullable;
        List list = (List) obj;
        dftb dftbVar = (dftb) list.get(0);
        crmx crmxVar = (crmx) list.get(1);
        dhip dhipVar = dfsq.a;
        if (dftbVar.a().isPresent()) {
            Object obj2 = dftbVar.a().get();
            String strK = dhjv.k(((dgyx) dftbVar.a().get()).c, crmxVar);
            if (!dhjv.w(strK)) {
                strK = dhjv.n(((dgyx) obj2).c, crmxVar);
            }
            optionalOfNullable = Optional.ofNullable(strK);
        } else {
            if (!dftbVar.b().isPresent()) {
                throw new IllegalArgumentException("Request doesn't not contain message or session!");
            }
            optionalOfNullable = Optional.ofNullable(((dgwe) dftbVar.b().get()).o);
        }
        return eork.i(optionalOfNullable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyix
    protected final ListenableFuture c() {
        return eork.f(this.b.d(), this.c.d());
    }
}
