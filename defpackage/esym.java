package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class esym extends esyj {
    public final etal a = new etal(etal.a, false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final esym d(String str) {
        return (esym) this.a.get(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(String str, esyj esyjVar) {
        this.a.put(str, esyjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof esym) && ((esym) obj).a.equals(this.a);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(String str, String str2) {
        e(str, str2 == null ? esyl.a : new esyp(str2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }
}
