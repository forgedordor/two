package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class phi implements pjl {
    public final pjo f;
    public final String g;
    public boolean h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public phi(pjo pjoVar, String str) {
        this.f = pjoVar;
        this.g = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void k() {
        if (this.h) {
            pjk.b(21, "statement is closed");
            throw new fcta();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pjl
    public final /* synthetic */ boolean l() {
        return b(0) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void m() {
        this.h = true;
    }
}
