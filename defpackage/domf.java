package defpackage;

import android.util.Size;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class domf implements domh {
    public final Instant a;
    public final Size b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public domf(Instant instant, Size size) {
        size.getClass();
        this.a = instant;
        this.b = size;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof domf)) {
            return false;
        }
        domf domfVar = (domf) obj;
        return fdbq.f(this.a, domfVar.a) && fdbq.f(this.b, domfVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Instant instant = this.a;
        return ((instant == null ? 0 : instant.hashCode()) * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Image(dateModified=" + this.a + ", dimensions=" + this.b + ")";
    }
}
