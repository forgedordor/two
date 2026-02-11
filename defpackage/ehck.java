package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
abstract class ehck extends ehcl {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehcl
    public final Throwable a() {
        throw new IllegalStateException("This Result was a success, and is being polled for an error.");
    }

    @Override // defpackage.ehcl
    public abstract Object b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehcl
    public final boolean c() {
        return true;
    }
}
