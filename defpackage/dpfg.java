package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpfg extends fdcy {
    final /* synthetic */ dpfq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dpfg(dpfq dpfqVar) {
        super(null);
        this.a = dpfqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdcy
    protected final void a(fdeh fdehVar, Object obj, Object obj2) {
        Boolean bool = (Boolean) obj2;
        if (!fdbq.f(bool, true)) {
            if (fdbq.f(bool, false)) {
                this.a.h();
            }
        } else {
            dpfq dpfqVar = this.a;
            if (dpfqVar.hasFocus()) {
                dpfqVar.i();
            } else {
                dpfqVar.requestFocus();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdcy
    protected final boolean b(Object obj, Object obj2) {
        return !fdbq.f(obj, obj2);
    }
}
