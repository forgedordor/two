package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jtn<T> {
    public final String a;
    public final fdat b;
    public boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jtn(String str, fdat fdatVar) {
        this.a = str;
        this.b = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(jto jtoVar, Object obj) {
        jtoVar.e(this, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AccessibilityKey: ".concat(this.a);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r2v0 java.lang.String), (wrap:jtm:0x0000: SGET  A[WRAPPED] (LINE:2) jtm.a jtm) A[MD:(java.lang.String, fdat):void (m)] (LINE:2) call: jtn.<init>(java.lang.String, fdat):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ jtn(String str) {
        this(str, jtm.a);
    }

    public jtn(String str, byte[] bArr) {
        this(str);
        this.c = true;
    }

    public jtn(String str, boolean z, fdat fdatVar) {
        this(str, fdatVar);
        this.c = z;
    }
}
