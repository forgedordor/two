package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drjx {
    private Object a;
    private volatile boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(ejxr ejxrVar) {
        if (!this.b) {
            synchronized (this) {
                if (!this.b) {
                    this.a = ejxrVar.get();
                    this.b = true;
                }
            }
        }
        return this.a;
    }
}
