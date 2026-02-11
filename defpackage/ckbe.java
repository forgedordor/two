package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class ckbe implements fdap {
    final /* synthetic */ dggn a;
    final /* synthetic */ ckcc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckbe(dggn dggnVar, ckcc ckccVar) {
        this.a = dggnVar;
        this.b = ckccVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ckce ckceVar = (ckce) obj;
        ckceVar.getClass();
        ckbx ckbxVar = (ckbx) ckceVar.toBuilder();
        ckbxVar.a(dggo.a(this.a).a, this.b);
        evsn evsnVarBuild = ckbxVar.build();
        evsnVarBuild.getClass();
        return (ckce) evsnVarBuild;
    }
}
