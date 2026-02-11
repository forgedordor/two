package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgto extends fgth {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgto(String str, String str2) {
        super(str, str2, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fguu
    public final boolean a(fgrs fgrsVar, fgrs fgrsVar2) {
        return fgrsVar2.W(this.a) && fgrb.a(fgrsVar2.hS(this.a)).startsWith(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return String.format("[%s^=%s]", this.a, this.b);
    }
}
