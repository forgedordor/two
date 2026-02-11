package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class pdk {
    public abstract String a();

    public abstract void b(pjl pjlVar, Object obj);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void c(pgz pgzVar, Object obj) throws Exception {
        pgzVar.getClass();
        if (obj == null) {
            return;
        }
        phi phiVarA = pgzVar.a(a());
        try {
            b(phiVarA, obj);
            phiVarA.j();
            fdaa.a(phiVarA, null);
            pic.a(pgzVar);
        } finally {
        }
    }
}
