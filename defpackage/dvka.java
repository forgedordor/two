package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvka {
    private static dvka a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private dvka() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized void a() {
        if (a == null) {
            a = new dvka();
        }
    }
}
