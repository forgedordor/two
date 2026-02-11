package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctjp {
    public fdlr a;
    private final fdjx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctjp(fdjx fdjxVar) {
        fdjxVar.getClass();
        this.b = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized boolean a(long j) {
        if (this.a != null) {
            return true;
        }
        this.a = auvw.l(this.b, new ctjo(j, this, null));
        return false;
    }
}
