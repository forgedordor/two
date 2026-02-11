package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dovo extends fdcy {
    final /* synthetic */ dovr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dovo(dovr dovrVar) {
        super(null);
        this.a = dovrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdcy
    protected final void a(fdeh fdehVar, Object obj, Object obj2) {
        dovr dovrVar = this.a;
        dpxo dpxoVar = (dpxo) obj2;
        if (dovrVar.m) {
            if (dovrVar.n || dovrVar.i) {
                dovrVar.j(dpxoVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdcy
    protected final boolean b(Object obj, Object obj2) {
        return !fdbq.f(obj, obj2);
    }
}
