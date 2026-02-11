package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class aofl implements fdpm {
    final /* synthetic */ aofo a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aofl(aofo aofoVar) {
        this.a = aofoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        aofo aofoVar = this.a;
        aofoVar.g().set(aofoVar.e((cljh) obj));
        aofoVar.f().c(new Supplier() { // from class: aofh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return null;
            }
        }, "SatelliteConnectionStateSupplier::Notify");
        return fctx.a;
    }
}
