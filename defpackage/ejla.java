package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejla implements ejky {
    private final Object a;
    private final ejlb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejla(Object obj, ejlb ejlbVar) {
        this.a = obj;
        this.b = ejlbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejky
    public final Object a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.AutoCloseable
    public final void close() {
        this.b.d();
    }
}
