package defpackage;

import android.database.SQLException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pjk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final void a(pgz pgzVar, String str) {
        phi phiVarA = pgzVar.a(str);
        try {
            phiVarA.j();
            fdaa.a(phiVarA, null);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(int i, String str) {
        throw new SQLException(a.g(i, "Error code: ").concat(", message: ".concat(str)));
    }
}
