package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgub extends fguu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fguu
    public final boolean a(fgrs fgrsVar, fgrs fgrsVar2) {
        for (fgry fgryVar : fgrsVar2.M()) {
            if (!(fgryVar instanceof fgrj) && !(fgryVar instanceof fgsc) && !(fgryVar instanceof fgrn)) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return ":empty";
    }
}
