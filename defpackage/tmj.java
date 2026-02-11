package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tmj extends RuntimeException {
    public final Throwable a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tmj(int i, Throwable th) {
        super("Fi Account validation failure");
        this.b = i;
        this.a = th;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (r2v0 int), (null java.lang.Throwable) A[MD:(int, java.lang.Throwable):void (m)] (LINE:2) call: tmj.<init>(int, java.lang.Throwable):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ tmj(int i) {
        this(i, null);
    }
}
