package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crre {
    private final crqv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crre(crqv crqvVar) {
        this.a = crqvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final crrd a(String str) {
        return new crrd(str, this.a.d(str, 0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b(crrd crrdVar) {
        return c(crrdVar, 4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(crrd crrdVar, int i) {
        int i2 = crrdVar.b;
        boolean z = true;
        if (i2 != 0 && i2 != i) {
            if (i2 == 1) {
                if (i == 2) {
                    i = 2;
                } else {
                    z = false;
                }
            } else if (i2 != 2) {
                if (i2 == 3) {
                    if (i != 2 && i != 4) {
                    }
                } else if (i2 != 4 || i != 2) {
                }
                z = false;
            } else if (i != 1) {
            }
        }
        if (z) {
            this.a.j(crrdVar.a, i);
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d(String str, boolean z) {
        return c(a(str), true != z ? 2 : 1);
    }
}
