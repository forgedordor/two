package defpackage;

import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eiou {
    public final Consumer a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eiou(Consumer consumer) {
        this.a = consumer;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(int i) {
        int i2 = i - 1;
        this.a.accept(i2 != 0 ? i2 != 1 ? eipq.e.c() : eipq.d.c() : eipq.a.c());
    }
}
