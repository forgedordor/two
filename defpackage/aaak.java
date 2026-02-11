package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aaak implements hnx {
    final /* synthetic */ fr a;
    final /* synthetic */ fdci b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aaak(fr frVar, fdci fdciVar) {
        this.a = frVar;
        this.b = fdciVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnx
    public final void a() {
        fr frVar = this.a;
        if (frVar == null || frVar.ag()) {
            return;
        }
        fdci fdciVar = this.b;
        if (fdciVar.a != null) {
            cg cgVar = new cg(frVar);
            cgVar.o((ea) fdciVar.a);
            cgVar.c();
        }
    }
}
