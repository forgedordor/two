package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class eef implements ehc {
    private final int b;
    private final int a = 0;
    private final int c = 0;
    private final int d = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eef(int i) {
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehc
    public final int a(kio kioVar) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehc
    public final int b(kio kioVar, kji kjiVar) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehc
    public final int c(kio kioVar, kji kjiVar) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehc
    public final int d(kio kioVar) {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eef)) {
            return false;
        }
        eef eefVar = (eef) obj;
        int i = eefVar.a;
        if (this.b != eefVar.b) {
            return false;
        }
        int i2 = eefVar.c;
        int i3 = eefVar.d;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.b * 961;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Insets(left=0, top=" + this.b + ", right=0, bottom=0)";
    }
}
