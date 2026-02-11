package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
abstract class fcbf implements Runnable {
    private final fbog a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected fcbf(fbog fbogVar) {
        this.a = fbogVar;
    }

    public abstract void a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        fbog fbogVarA = this.a.a();
        try {
            a();
        } finally {
            this.a.f(fbogVarA);
        }
    }
}
