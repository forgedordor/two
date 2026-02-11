package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgvd extends fgvh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgvd(fguu fguuVar) {
        this.b = fguuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fguu
    public final boolean a(fgrs fgrsVar, fgrs fgrsVar2) {
        return !this.b.a(fgrsVar, fgrsVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return String.format(":not(%s)", this.b);
    }
}
