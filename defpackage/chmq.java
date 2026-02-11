package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class chmq implements fdap {
    final /* synthetic */ evvp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chmq(evvp evvpVar) {
        this.a = evvpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        chma chmaVar = (chma) ((chmc) obj).toBuilder();
        chmaVar.copyOnWrite();
        chmc chmcVar = (chmc) chmaVar.instance;
        evvp evvpVar = this.a;
        evvpVar.getClass();
        chmcVar.d = evvpVar;
        chmcVar.b |= 2;
        return (chmc) chmaVar.build();
    }
}
