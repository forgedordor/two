package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ykw {
    private final cqmb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ykw(cqmb cqmbVar) {
        cqmbVar.getClass();
        this.a = cqmbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(ajlt ajltVar, ajlt ajltVar2) {
        long jG;
        if (ajltVar2 != null && !c(ajltVar) && !c(ajltVar2) && yji.c(ajltVar, ajltVar2)) {
            if (eotp.a("bugle.improve_bubble_grouping", "bugle")) {
                long j = fdhi.a;
                jG = fdhi.g(fdhk.f(1, fdhl.f));
            } else {
                jG = 60000;
            }
            if (Math.abs(ajltVar.o().toEpochMilli() - ajltVar2.o().toEpochMilli()) < jG) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean c(ajlt ajltVar) {
        amvr amvrVarG = ajltVar.g();
        if (!(amvrVarG instanceof amsy)) {
            return false;
        }
        amsy amsyVar = (amsy) amvrVarG;
        amsyVar.g();
        return (amsyVar.g().b & 1) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ajlt a(ajlt ajltVar) {
        amvr amvrVarG = ajltVar.g();
        if (!(amvrVarG instanceof amwf)) {
            return ajltVar;
        }
        amwf amwfVar = (amwf) amvrVarG;
        if (amwfVar.c() == null || !this.a.g(amwfVar.c())) {
            return ajltVar;
        }
        return null;
    }
}
