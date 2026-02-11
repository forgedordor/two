package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhoh extends dhph {
    public final boolean a;
    private final boolean b = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhoh(boolean z) {
        this.a = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dhoh)) {
            return false;
        }
        dhoh dhohVar = (dhoh) obj;
        if (this.a != dhohVar.a) {
            return false;
        }
        boolean z = dhohVar.b;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (dhog.a(this.a) * 31) + dhog.a(false);
    }
}
