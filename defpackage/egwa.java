package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class egwa extends fdjq implements fdkh {
    private final /* synthetic */ fdkh a;
    private final fdjq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: fdjq */
    /* JADX WARN: Multi-variable type inference failed */
    public egwa(fdjq fdjqVar) {
        this.a = (fdkh) fdjqVar;
        this.b = fdjqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjq
    public final void a(fcyh fcyhVar, Runnable runnable) {
        fcyhVar.getClass();
        runnable.getClass();
        this.b.a(fcyhVar, runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdkh
    public final fdks c(long j, Runnable runnable, fcyh fcyhVar) {
        fcyhVar.getClass();
        return this.a.c(j, runnable, fcyhVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdkh
    public final void d(long j, fdis fdisVar) {
        this.a.d(j, fdisVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof egwa) && fdbq.f(((egwa) obj).b, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdjq
    public final boolean ey(fcyh fcyhVar) {
        fcyhVar.getClass();
        return !ecem.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.b.hashCode();
    }
}
