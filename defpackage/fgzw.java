package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
abstract class fgzw extends fgzh {
    private static final long serialVersionUID = -18595042501413L;
    protected fgyu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected fgzw() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgzh
    public final String a() {
        return this.a.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgzh
    public final void c(fgxc fgxcVar) {
        this.a = new fgyu(fgxcVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgzh
    public void d(fgxe fgxeVar, fgww fgwwVar, boolean z) {
        this.a.h(fgxeVar, null, z);
    }
}
