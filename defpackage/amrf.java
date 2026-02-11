package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class amrf implements fdpm {
    final /* synthetic */ amri a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amrf(amri amriVar) {
        this.a = amriVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        ((Boolean) obj).booleanValue();
        this.a.e.c(new Supplier() { // from class: amre
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return null;
            }
        }, "EmergencyVoiceAccessConstraintSupplier::isVoiceAccessEnabledFlow");
        return fctx.a;
    }
}
