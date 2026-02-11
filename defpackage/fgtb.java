package defpackage;

import java.util.Arrays;
import java.util.Collection;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgtb extends fgtd {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgtb(Collection collection) {
        super(collection);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fguu
    public final boolean a(fgrs fgrsVar, fgrs fgrsVar2) {
        int i = this.b;
        do {
            i--;
            if (i < 0) {
                return true;
            }
        } while (((fguu) this.a.get(i)).a(fgrsVar, fgrsVar2));
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return fgre.a(this.a, "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public fgtb(fguu... fguuVarArr) {
        super(Arrays.asList(fguuVarArr));
    }
}
