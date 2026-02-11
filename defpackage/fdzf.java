package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fdzf extends fdxy implements fdmm {
    public final long b;
    private final fdhx c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdzf(long j, fdzf fdzfVar, int i) {
        super(fdzfVar);
        this.b = j;
        this.c = new fdhx(i << 16, fdia.a);
    }

    public abstract int a();

    public abstract void l(int i);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdxy
    public final boolean r() {
        return this.c.c == a() && !s();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void t() {
        if (this.c.b() == a()) {
            q();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean u() {
        return fdhx.a.addAndGet(this.c, -65536) == a() && !s();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean v() {
        fdhx fdhxVar;
        int i;
        do {
            fdhxVar = this.c;
            i = fdhxVar.c;
            if (i == a() && !s()) {
                return false;
            }
        } while (!fdhxVar.c(i, 65536 + i));
        return true;
    }
}
