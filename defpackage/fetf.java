package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fetf extends feno {
    private static final long serialVersionUID = -795956139235258568L;
    private final femr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fetf(String str) {
        femr femrVar = new femr(fexb.e(str));
        int i = feop.a;
        super("DELEGATED-FROM");
        this.b = femrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fenc
    public final String a() {
        return this.b.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.feno
    protected final boolean b() {
        return false;
    }
}
