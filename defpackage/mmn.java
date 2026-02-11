package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class mmn implements mmj, mmi {
    public boolean a;
    private final mjp b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mmn(may mayVar, mmk mmkVar, mmk mmkVar2, mou mouVar) {
        this.b = new mjp(mayVar, mmkVar, mmkVar2, mouVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mmj
    public final synchronized void a() {
        if (this.a) {
            this.b.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mmi
    public final void b(maz mazVar) {
        if (this.a) {
            this.b.b(mazVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mmi
    public final void c() {
        if (this.a) {
            this.b.c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mmi
    public final synchronized void w() {
        if (this.a) {
            this.b.w();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mmj
    public final synchronized void x(maz mazVar, long j) {
        if (this.a) {
            this.b.x(mazVar, j);
        }
    }
}
