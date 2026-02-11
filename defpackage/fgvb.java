package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fgvb extends fgvh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgvb(fguu fguuVar) {
        this.b = fguuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fguu
    public final boolean a(fgrs fgrsVar, fgrs fgrsVar2) {
        fgrs fgrsVarA;
        return (fgrsVar == fgrsVar2 || (fgrsVarA = fgrsVar2.A()) == null || !this.b.a(fgrsVar, fgrsVarA)) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return String.format("%s > ", this.b);
    }
}
