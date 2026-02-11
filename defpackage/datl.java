package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class datl extends abs {
    final /* synthetic */ datm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public datl(datm datmVar) {
        super(true);
        this.a = datmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abs
    public final void b() {
        this.a.a.moveTaskToBack(true);
    }
}
