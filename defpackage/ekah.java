package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekah extends ekbw {
    final /* synthetic */ ekai a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ekah(ekai ekaiVar, ekal ekalVar) {
        super(ekalVar);
        this.a = ekaiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ekbw
    protected final /* bridge */ /* synthetic */ Object a(Object obj) {
        ekai ekaiVar = this.a;
        ekal ekalVarG = obj.g();
        if (ekalVarG == ekaiVar.a) {
            return null;
        }
        return ekalVarG;
    }
}
