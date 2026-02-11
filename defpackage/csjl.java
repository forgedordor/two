package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class csjl implements fdap {
    final /* synthetic */ boolean a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csjl(boolean z) {
        this.a = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        csjn csjnVar = (csjn) ((csjo) obj).toBuilder();
        csjnVar.copyOnWrite();
        ((csjo) csjnVar.instance).b = this.a;
        return (csjo) csjnVar.build();
    }
}
