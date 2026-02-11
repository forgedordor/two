package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehds {
    public final evuh a;
    public final int b;
    private final fdae c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehds(fdae fdaeVar, int i, evuh evuhVar) {
        this.c = fdaeVar;
        this.b = i;
        this.a = evuhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final double a() {
        Object objInvoke = this.c.invoke();
        objInvoke.getClass();
        return ((Double) objInvoke).doubleValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long b() {
        Object objInvoke = this.c.invoke();
        objInvoke.getClass();
        return ((Long) objInvoke).longValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final evuh c() {
        Object objInvoke = this.c.invoke();
        objInvoke.getClass();
        return (evuh) objInvoke;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String d() {
        Object objInvoke = this.c.invoke();
        objInvoke.getClass();
        return (String) objInvoke;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean e() {
        Object objInvoke = this.c.invoke();
        objInvoke.getClass();
        return ((Boolean) objInvoke).booleanValue();
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 fdae), (r3v0 int), (null evuh) A[MD:(fdae, int, evuh):void (m)] (LINE:2) call: ehds.<init>(fdae, int, evuh):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ ehds(fdae fdaeVar, int i) {
        this(fdaeVar, i, null);
    }
}
