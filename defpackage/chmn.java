package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class chmn implements fdap {
    final /* synthetic */ String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chmn(String str) {
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        chma chmaVar = (chma) ((chmc) obj).toBuilder();
        String str = this.a;
        str.getClass();
        chmaVar.copyOnWrite();
        ((chmc) chmaVar.instance).a().remove(str);
        return (chmc) chmaVar.build();
    }
}
