package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ipl extends fdbr implements fdap {
    final /* synthetic */ ipo a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ipl(ipo ipoVar) {
        super(1);
        this.a = ipoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ipo ipoVar = this.a;
        ipoVar.c = true;
        ipoVar.d.invoke();
        return fctx.a;
    }
}
