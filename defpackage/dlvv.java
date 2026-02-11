package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlvv implements dlvp {
    public static final dlvv a = new dlvv();
    private final /* synthetic */ dlvt b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dlvv() {
        ekph ekphVar = new ekph(dlvm.c);
        this.b = new dlvt(ekphVar, ekphVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlvp
    public final String[] a(dlvo dlvoVar) {
        dlvoVar.getClass();
        return this.b.a(dlvoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dlvv)) {
            return false;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return 125327243;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SizeBytesStrategy";
    }
}
