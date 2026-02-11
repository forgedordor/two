package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final /* synthetic */ class dqsr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(dqsy dqsyVar, String str, Runnable runnable) {
        dqsyVar.W(str, runnable, dqss.NO_TXN);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static boolean b(dqsy dqsyVar) {
        return ((bwzy) dqsyVar).i().inTransaction();
    }
}
