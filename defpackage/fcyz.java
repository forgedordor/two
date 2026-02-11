package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public abstract class fcyz extends fcyv implements fdbm {
    private final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcyz(int i, fcxy fcxyVar) {
        super(fcxyVar);
        this.a = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdbm
    public final int dS() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final String toString() {
        if (this.C != null) {
            return super.toString();
        }
        int i = fdcj.a;
        String strA = fdck.a(this);
        strA.getClass();
        return strA;
    }
}
