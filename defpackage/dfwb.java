package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfwb extends dgym {
    final /* synthetic */ dfwc a;
    private final String b;
    private final dgzn c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfwb(dfwc dfwcVar, String str, dgzn dgznVar) {
        this.a = dfwcVar;
        this.b = str;
        this.c = dgznVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d() {
        dfwc dfwcVar = this.a;
        synchronized (dfwcVar.b) {
            dfwa dfwaVar = dfwcVar.c;
            String str = this.b;
            dgzn dgznVar = (dgzn) dfwaVar.get(str);
            dgzn dgznVar2 = this.c;
            if (dgznVar == dgznVar2) {
                dhja.c("removing session: %s", dhiz.PHONE_NUMBER.c(str));
                dfwaVar.remove(str);
            }
            dgznVar2.aU(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgym, defpackage.dgwh
    public final void e() {
        d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgym, defpackage.dgwh
    public final void f() {
        d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgym, defpackage.dgwh
    public final void g(dhfu dhfuVar) {
        d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgym, defpackage.dgwh
    public final void h(int i, String str) {
        d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgym, defpackage.dgwh
    public final void k() {
        d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgym, defpackage.dgwh
    public final void l(dhfu dhfuVar) {
        d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgym, defpackage.dgwh
    public final void m() {
        d();
    }
}
