package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jea {
    public final hum a;
    public final fdae b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jea(hum humVar, fdae fdaeVar) {
        this.a = humVar;
        this.b = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(int i) {
        fdae fdaeVar = this.b;
        Object objC = this.a.c(i);
        fdaeVar.invoke();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i, Object obj) {
        this.a.f(i, obj);
        this.b.invoke();
    }
}
