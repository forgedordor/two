package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbzo implements fcfm {
    private final AtomicLong a = new AtomicLong();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcfm
    public final void a() {
        this.a.getAndAdd(1L);
    }
}
