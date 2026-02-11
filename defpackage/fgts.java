package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgts extends fguu {
    private final String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgts(String str) {
        this.a = fgrb.a(fgre.b(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fguu
    public final boolean a(fgrs fgrsVar, fgrs fgrsVar2) {
        return fgrb.a(fgrsVar2.q()).contains(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return String.format(":contains(%s)", this.a);
    }
}
