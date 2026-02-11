package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rvt extends rvu {
    public volatile boolean a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rvu
    public final void a() {
        if (this.a) {
            throw new IllegalStateException("Already released");
        }
    }
}
