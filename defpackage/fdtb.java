package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fdtb implements fdpm {
    final /* synthetic */ fdci a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdtb(fdci fdciVar) {
        this.a = fdciVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final Object fO(Object obj, fcxy fcxyVar) {
        fdci fdciVar = this.a;
        if (fdciVar.a != fdwz.a) {
            throw new IllegalArgumentException("Flow has more than one element");
        }
        fdciVar.a = obj;
        return fctx.a;
    }
}
