package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class cra {
    public final Object a;
    public final String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cra(Object obj, String str) {
        this.a = obj;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final String a() {
        return "[" + this.b + ", " + crd.e(this.a.getClass()) + "]";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return a();
    }
}
