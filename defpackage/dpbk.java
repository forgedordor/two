package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpbk {
    public final String a;
    public final int b = 3;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpbk(String str) {
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpbk)) {
            return false;
        }
        dpbk dpbkVar = (dpbk) obj;
        if (!fdbq.f(this.a, dpbkVar.a)) {
            return false;
        }
        int i = dpbkVar.b;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "TenorApiConfiguration(apiKey=" + this.a + ", contentFilter=MEDIUM)";
    }
}
