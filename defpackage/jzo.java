package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class jzo implements jzr {
    public abstract int a(int i);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jzr
    public final int b(int i) {
        return a(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jzr
    public final int c(int i) {
        int iA = a(i);
        if (iA == -1 || a(iA) == -1) {
            return -1;
        }
        return iA;
    }

    public abstract int d(int i);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jzr
    public final int e(int i) {
        int iD = d(i);
        if (iD == -1 || d(iD) == -1) {
            return -1;
        }
        return iD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jzr
    public final int f(int i) {
        return d(i);
    }
}
