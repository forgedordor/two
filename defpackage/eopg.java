package defpackage;

import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eopg implements eora {
    final /* synthetic */ eopy a;
    final /* synthetic */ Executor b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eopg(eopy eopyVar, Executor executor) {
        this.a = eopyVar;
        this.b = executor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.a.b.a.a((AutoCloseable) obj, this.b);
    }

    @Override // defpackage.eora
    public final void hi(Throwable th) {
    }
}
