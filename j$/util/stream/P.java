package j$.util.stream;

import java.util.function.Consumer;

/* loaded from: classes9.dex */
public final class P extends Q {
    public final Consumer b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public P(Consumer consumer, boolean z) {
        super(z);
        this.b = consumer;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.b.accept(obj);
    }
}
