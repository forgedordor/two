package defpackage;

import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class auvg implements eora {
    private final Consumer a;
    private final Function b;
    private final RuntimeException c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public auvg(Consumer consumer, Function function, RuntimeException runtimeException) {
        this.a = consumer;
        this.b = function;
        this.c = runtimeException;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void b(Object obj) {
        try {
            this.a.accept(obj);
        } catch (Throwable th) {
            auvh.g(th, this.c, this.b);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eora
    public final void hi(Throwable th) {
        auvh.g(th, this.c, this.b);
    }
}
