package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class bqh implements bpu {
    final /* synthetic */ kog a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bqh(kog kogVar) {
        this.a = kogVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bpu
    public final void a(Throwable th) {
        this.a.c(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bpu
    public final void b(Object obj) {
        try {
            this.a.b(obj);
        } catch (Throwable th) {
            this.a.c(th);
        }
    }
}
