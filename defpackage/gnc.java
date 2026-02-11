package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gnc extends abs {
    public final ddp a;
    private final fdjx d;
    private final fdae e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public gnc(fdjx fdjxVar, ddp ddpVar, fdae fdaeVar) {
        super(true);
        this.d = fdjxVar;
        this.a = ddpVar;
        this.e = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abs
    public final void a() {
        fdil.d(this.d, null, null, new gmz(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abs
    public final void b() {
        this.e.invoke();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abs
    public final void c(aao aaoVar) {
        fdil.d(this.d, null, null, new gna(this, aaoVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abs
    public final void d(aao aaoVar) {
        fdil.d(this.d, null, null, new gnb(this, aaoVar, null), 3);
    }
}
