package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cpyu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(Throwable th, cpyt cpytVar) {
        th.getClass();
        Throwable thB = ejxy.b(th);
        try {
            thB.initCause(cpytVar).getClass();
        } catch (Exception unused) {
            thB.getClass();
            fcsw.a(thB, cpytVar);
        }
    }
}
