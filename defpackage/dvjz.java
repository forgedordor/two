package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvjz {
    private static dvjz a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized dvjz a() {
        if (a == null) {
            a = new dvjz();
        }
        return a;
    }
}
