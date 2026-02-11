package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amnk implements cldw, anpj {
    private final fcsu a;
    private final cqtq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amnk(fcsu fcsuVar, cqtp cqtpVar) {
        cqtpVar.getClass();
        this.a = fcsuVar;
        this.b = cqtpVar.a(new amnj());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final cquc a(final anpi anpiVar) {
        return this.b.a(new cqtk() { // from class: amnh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqtk
            public final eiju a(Object obj) {
                return anpiVar.a();
            }
        }, "DefaultSmsAppObservableSupplier::register", "DefaultSmsAppObservableSupplier::callback", "DefaultSmsAppObservableSupplier::unregister");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final eiju b() {
        eiju eijuVarE = eijx.e(c());
        eijuVarE.getClass();
        return eijuVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldw
    public final eiju d(boolean z) {
        this.b.c(new Supplier() { // from class: amni
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return fctx.a;
            }
        }, "DefaultSmsAppObservableSupplier::notify");
        eiju eijuVarE = eijx.e(null);
        eijuVarE.getClass();
        return eijuVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c()Ljava/lang/Object; */
    @Override // defpackage.anpj
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Boolean c() {
        return Boolean.valueOf(((crnp) this.a.b()).d());
    }
}
