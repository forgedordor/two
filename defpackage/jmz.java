package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class jmz extends fdbr implements fdap {
    final /* synthetic */ fdoa a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jmz(fdoa fdoaVar) {
        super(1);
        this.a = fdoaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (jna.b.compareAndSet(false, true)) {
            this.a.b(fctx.a);
        }
        return fctx.a;
    }
}
