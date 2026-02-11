package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pic {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final int a(pgz pgzVar) throws Exception {
        pgzVar.getClass();
        phi phiVarA = pgzVar.a("SELECT changes()");
        try {
            phiVarA.j();
            int iB = (int) phiVarA.b(0);
            fdaa.a(phiVarA, null);
            return iB;
        } finally {
        }
    }
}
