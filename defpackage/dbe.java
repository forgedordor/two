package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dbe extends fdbr implements fdap {
    final /* synthetic */ imw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dbe(imw imwVar) {
        super(1);
        this.a = imwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        this.a.p();
        return fctx.a;
    }
}
