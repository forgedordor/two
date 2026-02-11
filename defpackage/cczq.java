package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cczq {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cczq(cczr cczrVar, cczn ccznVar, fcsu fcsuVar) {
        eieu eieuVarK = eiiy.k("FlagsInitializer#constructor");
        try {
            cczrVar.a();
            ccznVar.a();
            fcsuVar.b();
            eieuVarK.close();
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
