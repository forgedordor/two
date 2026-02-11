package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnlp implements fdap {
    final /* synthetic */ fdap a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnlp(fdap fdapVar) {
        this.a = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        dnne dnneVar;
        dnnj dnnjVar = (dnnj) obj;
        if (dnnjVar == null || (dnneVar = (dnne) dnnjVar.toBuilder()) == null) {
            return null;
        }
        this.a.invoke(dnneVar);
        return (dnnj) dnneVar.build();
    }
}
