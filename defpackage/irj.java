package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class irj extends fdbr implements fdap {
    final /* synthetic */ fdci a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public irj(fdci fdciVar) {
        super(1);
        this.a = fdciVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        fdci fdciVar = this.a;
        irm irmVar = (irm) obj;
        if (fdciVar.a == null && irmVar.b) {
            fdciVar.a = irmVar;
        }
        return true;
    }
}
