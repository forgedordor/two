package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class xwl implements fdae {
    final /* synthetic */ fduf a;
    final /* synthetic */ fdae b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xwl(fduf fdufVar, fdae fdaeVar) {
        this.a = fdufVar;
        this.b = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdae
    public final /* bridge */ /* synthetic */ Object invoke() {
        fduf fdufVar = this.a;
        if (((Boolean) fdufVar.c()).booleanValue()) {
            fdufVar.f(false);
        } else {
            this.b.invoke();
        }
        return fctx.a;
    }
}
