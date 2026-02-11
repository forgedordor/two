package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffju {
    private final String a;
    private final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffju(String str) {
        this.a = a.a(str, "-----BEGIN ", "-----");
        this.b = a.a(str, "-----END ", "-----");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a(String str) {
        return str.startsWith(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b(String str) {
        return str.startsWith(this.a);
    }
}
