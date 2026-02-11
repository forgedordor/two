package defpackage;

import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ergc {
    private final Class a;
    private final erwn b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ergc(Class cls, erwn erwnVar) {
        this.a = cls;
        this.b = erwnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof ergc)) {
            return false;
        }
        ergc ergcVar = (ergc) obj;
        return ergcVar.a.equals(this.a) && ergcVar.b.equals(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        erwn erwnVar = this.b;
        return this.a.getSimpleName() + ", object identifier: " + String.valueOf(erwnVar);
    }
}
