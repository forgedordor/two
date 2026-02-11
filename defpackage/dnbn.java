package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnbn extends fdcy {
    final /* synthetic */ dnbo a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnbn(dnbo dnboVar) {
        super(null);
        this.a = dnboVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdcy
    protected final void a(fdeh fdehVar, Object obj, Object obj2) {
        dnbo dnboVar = this.a;
        if (dnboVar.d == 0) {
            dnboVar.d = 1;
            dnboVar.s(0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdcy
    protected final boolean b(Object obj, Object obj2) {
        return !fdbq.f(obj, obj2);
    }
}
