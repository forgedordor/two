package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class ekvv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected ekvv() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(ekvt ekvtVar, boolean z) {
        try {
            ekvtVar.close();
        } catch (RuntimeException e) {
            if (z) {
                return;
            }
            if (!(e instanceof ekvs)) {
                throw new ekvs(e);
            }
        }
    }

    public abstract ekvr a();
}
