package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class pbw {
    public abstract int a();

    public abstract Object b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return b() != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof pbw) {
            pbw pbwVar = (pbw) obj;
            Object objB = b();
            if ((objB == null ? pbwVar.b() == null : objB.equals(pbwVar.b())) && a() == pbwVar.a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return a() >>> 8;
    }
}
