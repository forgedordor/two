package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class atys {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static atyr c() {
        atux atuxVar = new atux();
        atuxVar.b(0);
        return atuxVar;
    }

    protected abstract int a();

    public abstract aufh b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final atyr d() {
        atyr atyrVarC = c();
        atyrVarC.b(a());
        atyrVarC.c(b());
        return atyrVarC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final aubt e() {
        aufh aufhVarB = b();
        return (aubt) aufhVarB.m.get(a());
    }
}
