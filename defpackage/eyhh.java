package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class eyhh implements eyhx {
    private volatile Object a;
    private final Object b = new Object();
    private final ahoy c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eyhh(ahoy ahoyVar) {
        this.c = ahoyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyhx
    public final Object bb() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = this.c.a();
                }
            }
        }
        return this.a;
    }
}
