package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpwp extends fdcy {
    final /* synthetic */ dpwq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dpwp(Object obj, dpwq dpwqVar) {
        super(obj);
        this.a = dpwqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdcy
    protected final void a(fdeh fdehVar, Object obj, Object obj2) {
        int iIntValue = ((Number) obj2).intValue();
        dpwq dpwqVar = this.a;
        dpwqVar.i(iIntValue, false);
        dngq.a(dpwqVar.d.d, Integer.valueOf(iIntValue));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdcy
    protected final boolean b(Object obj, Object obj2) {
        return !fdbq.f(obj, obj2);
    }
}
