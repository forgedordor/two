package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvjm {
    private static dvjm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dvjm() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized void a() {
        if (a != null) {
            return;
        }
        a = new dvjm();
    }
}
