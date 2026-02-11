package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zas {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zas(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a() {
        Long l = (Long) this.a.b();
        if (l != null && l.longValue() == 1) {
            return true;
        }
        return l != null && l.longValue() == 2;
    }
}
