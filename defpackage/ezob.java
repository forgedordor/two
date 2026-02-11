package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ezob extends evsf implements evui {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ezob() {
        super(ezoc.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(felh felhVar) {
        copyOnWrite();
        ezoc ezocVar = (ezoc) this.instance;
        evsy evsyVar = ezoc.a;
        felhVar.getClass();
        evsx evsxVar = ezocVar.c;
        if (!evsxVar.c()) {
            ezocVar.c = evsn.mutableCopy(evsxVar);
        }
        ezocVar.c.h(felhVar.a());
    }
}
