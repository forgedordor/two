package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgta {
    private fgrs a = null;
    private fgrs b = null;
    private final fguu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgta(fguu fguuVar) {
        this.c = fguuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fgrs a(fgrs fgrsVar, fgrs fgrsVar2) {
        this.a = fgrsVar;
        this.b = null;
        int i = 0;
        fgry fgryVarO = fgrsVar2;
        while (true) {
            if (fgryVarO == null) {
                break;
            }
            if (fgryVarO instanceof fgrs) {
                fgrs fgrsVar3 = (fgrs) fgryVarO;
                if (!this.c.a(this.a, fgrsVar3)) {
                    if (fgryVarO.hP() <= 0) {
                        while (fgryVarO.P() == null && i > 0) {
                            fgryVarO = fgryVarO.k;
                            i--;
                        }
                        if (fgryVarO == fgrsVar2) {
                            break;
                        }
                        fgryVarO = fgryVarO.P();
                    } else {
                        fgryVarO = fgryVarO.O(0);
                        i++;
                    }
                } else {
                    this.b = fgrsVar3;
                    break;
                }
            }
        }
        return this.b;
    }
}
