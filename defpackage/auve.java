package defpackage;

import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class auve implements eora {
    private final Function a;
    private final RuntimeException b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public auve(Function function, RuntimeException runtimeException) {
        this.a = function;
        this.b = runtimeException;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        auvh.g(th, this.b, this.a);
    }

    @Override // defpackage.eora
    public final void b(Object obj) {
    }
}
