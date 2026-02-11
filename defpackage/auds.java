package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auds {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ audr a(audq audqVar) {
        evsn evsnVarBuild = audqVar.build();
        evsnVarBuild.getClass();
        return (audr) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(aufb aufbVar, audq audqVar) {
        audqVar.copyOnWrite();
        audr audrVar = (audr) audqVar.instance;
        audr audrVar2 = audr.a;
        audrVar.e = aufbVar;
        audrVar.b |= 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(String str, audq audqVar) {
        audqVar.copyOnWrite();
        audr audrVar = (audr) audqVar.instance;
        audr audrVar2 = audr.a;
        audrVar.b |= 1;
        audrVar.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(boolean z, audq audqVar) {
        audqVar.copyOnWrite();
        audr audrVar = (audr) audqVar.instance;
        audr audrVar2 = audr.a;
        audrVar.b |= 2;
        audrVar.d = z;
    }
}
