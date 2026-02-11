package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbuh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final /* synthetic */ cbug a(cbuf cbufVar) {
        evsn evsnVarBuild = cbufVar.build();
        evsnVarBuild.getClass();
        return (cbug) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(ezol ezolVar, cbuf cbufVar) {
        cbufVar.copyOnWrite();
        cbug cbugVar = (cbug) cbufVar.instance;
        cbug cbugVar2 = cbug.a;
        cbugVar.d = ezolVar;
        cbugVar.b |= 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(ccps ccpsVar, cbuf cbufVar) {
        cbufVar.copyOnWrite();
        cbug cbugVar = (cbug) cbufVar.instance;
        cbug cbugVar2 = cbug.a;
        cbugVar.c = ccpsVar;
        cbugVar.b |= 1;
    }
}
