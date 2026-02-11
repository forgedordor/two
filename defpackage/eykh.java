package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class eykh {
    public final ezqs a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eykh(ezqs ezqsVar) {
        this.a = ezqsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ ezqt a() {
        evsn evsnVarBuild = this.a.build();
        evsnVarBuild.getClass();
        return (ezqt) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(ezol ezolVar) {
        ezqs ezqsVar = this.a;
        ezqsVar.copyOnWrite();
        ezqt ezqtVar = (ezqt) ezqsVar.instance;
        ezqt ezqtVar2 = ezqt.a;
        ezqtVar.d = ezolVar;
        ezqtVar.b |= 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(ezpp ezppVar) {
        ezppVar.getClass();
        ezqs ezqsVar = this.a;
        ezqsVar.copyOnWrite();
        ezqt ezqtVar = (ezqt) ezqsVar.instance;
        ezqt ezqtVar2 = ezqt.a;
        ezqtVar.c = ezppVar;
        ezqtVar.b |= 1;
    }
}
