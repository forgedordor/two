package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzdd extends cpyr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzdd(String str) {
        super(11, cpyz.NO_RETRY, a.a(str, "Could not find row with Id ", " for backup"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpza
    public final int a() {
        return 2;
    }

    public bzdd(String str, fcsu fcsuVar) {
        this(str);
        Long lH = fdgn.h(str);
        if (lH != null) {
            bypl byplVar = (bypl) fcsuVar.b();
            auvw.k(byplVar.g, null, null, new bypj(byplVar, lH.longValue(), null), 3);
        }
    }
}
