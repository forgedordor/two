package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bme implements bmf {
    private final AtomicBoolean a = new AtomicBoolean(false);
    private final bmf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bme(bmf bmfVar) {
        this.b = bmfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bmf
    public final void a(bml bmlVar) {
        if (this.a.get()) {
            return;
        }
        this.b.a(bmlVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.a.set(true);
    }
}
