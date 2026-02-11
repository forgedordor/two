package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhvc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ dhvb a(dhva dhvaVar) {
        evsn evsnVarBuild = dhvaVar.build();
        evsnVarBuild.getClass();
        return (dhvb) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(boolean z, dhva dhvaVar) {
        dhvaVar.copyOnWrite();
        dhvb dhvbVar = (dhvb) dhvaVar.instance;
        dhvb dhvbVar2 = dhvb.a;
        dhvbVar.b |= 2;
        dhvbVar.d = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(dhva dhvaVar) {
        dhvaVar.copyOnWrite();
        dhvb dhvbVar = (dhvb) dhvaVar.instance;
        dhvb dhvbVar2 = dhvb.a;
        dhvbVar.b |= 4;
        dhvbVar.e = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(int i, dhva dhvaVar) {
        dhvaVar.copyOnWrite();
        dhvb dhvbVar = (dhvb) dhvaVar.instance;
        dhvb dhvbVar2 = dhvb.a;
        dhvbVar.c = i - 1;
        dhvbVar.b |= 1;
    }
}
