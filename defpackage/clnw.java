package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clnw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ clnv a(clnu clnuVar) {
        evsn evsnVarBuild = clnuVar.build();
        evsnVarBuild.getClass();
        return (clnv) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(cloq cloqVar, clnu clnuVar) {
        clnuVar.copyOnWrite();
        clnv clnvVar = (clnv) clnuVar.instance;
        clnv clnvVar2 = clnv.a;
        clnvVar.c = cloqVar;
        clnvVar.b |= 1;
    }
}
