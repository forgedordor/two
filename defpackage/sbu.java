package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class sbu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ sbt a(sbs sbsVar) {
        evsn evsnVarBuild = sbsVar.build();
        evsnVarBuild.getClass();
        return (sbt) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(String str, sbs sbsVar) {
        str.getClass();
        sbsVar.copyOnWrite();
        sbt sbtVar = (sbt) sbsVar.instance;
        sbt sbtVar2 = sbt.a;
        sbtVar.b |= 2;
        sbtVar.d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(String str, sbs sbsVar) {
        str.getClass();
        sbsVar.copyOnWrite();
        sbt sbtVar = (sbt) sbsVar.instance;
        sbt sbtVar2 = sbt.a;
        sbtVar.b |= 1;
        sbtVar.c = str;
    }
}
