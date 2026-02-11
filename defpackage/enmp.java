package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class enmp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ emrt a(emrl emrlVar) {
        evsn evsnVarBuild = emrlVar.build();
        evsnVarBuild.getClass();
        return (emrt) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(int i, emrl emrlVar) {
        emrlVar.copyOnWrite();
        emrt emrtVar = (emrt) emrlVar.instance;
        emrt emrtVar2 = emrt.a;
        emrtVar.i = i - 1;
        emrtVar.b |= 64;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(int i, emrl emrlVar) {
        emrlVar.copyOnWrite();
        emrt emrtVar = (emrt) emrlVar.instance;
        emrt emrtVar2 = emrt.a;
        emrtVar.c = i - 1;
        emrtVar.b |= 1;
    }
}
