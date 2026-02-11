package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class eyw implements fdap {
    final /* synthetic */ faj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eyw(faj fajVar) {
        this.a = fajVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ivy ivyVar = (ivy) obj;
        fda fdaVarD = this.a.d();
        if (fdaVarD != null) {
            fdaVarD.c = ivyVar;
        }
        return fctx.a;
    }
}
