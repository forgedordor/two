package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class chms implements fdap {
    final /* synthetic */ String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chms(String str) {
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        chma chmaVar = (chma) ((chmc) obj).toBuilder();
        chmaVar.copyOnWrite();
        chmc chmcVar = (chmc) chmaVar.instance;
        chmcVar.b |= 1;
        chmcVar.c = this.a;
        return (chmc) chmaVar.build();
    }
}
