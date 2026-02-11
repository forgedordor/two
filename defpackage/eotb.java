package defpackage;

import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eotb extends eory {
    final /* synthetic */ eotc a;
    private final Callable b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eotb(eotc eotcVar, Callable callable) {
        this.a = eotcVar;
        callable.getClass();
        this.b = callable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eory
    public final Object a() {
        return this.b.call();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eory
    public final String b() {
        return this.b.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eory
    public final void d(Throwable th) {
        this.a.setException(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eory
    public final void e(Object obj) {
        this.a.set(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eory
    public final boolean g() {
        return this.a.isDone();
    }
}
