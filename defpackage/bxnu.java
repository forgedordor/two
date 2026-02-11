package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxnu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ bxnt a(bxns bxnsVar) {
        evsn evsnVarBuild = bxnsVar.build();
        evsnVarBuild.getClass();
        return (bxnt) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(String str, bxns bxnsVar) {
        bxnsVar.copyOnWrite();
        bxnt bxntVar = (bxnt) bxnsVar.instance;
        bxnt bxntVar2 = bxnt.a;
        bxntVar.b |= 1;
        bxntVar.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(long j, bxns bxnsVar) {
        bxnsVar.copyOnWrite();
        bxnt bxntVar = (bxnt) bxnsVar.instance;
        bxnt bxntVar2 = bxnt.a;
        bxntVar.b |= 2;
        bxntVar.d = j;
    }
}
