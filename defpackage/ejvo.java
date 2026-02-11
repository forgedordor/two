package defpackage;

import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejvo implements Serializable {
    private static final long serialVersionUID = 0;
    private final ejvp a;
    private final Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ejvo(ejvp ejvpVar, Object obj) {
        this.a = ejvpVar;
        this.b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ejvo)) {
            return false;
        }
        ejvo ejvoVar = (ejvo) obj;
        ejvp ejvpVar = this.a;
        if (ejvpVar.equals(ejvoVar.a)) {
            return ejvpVar.c(this.b, ejvoVar.b);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.a(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Object obj = this.b;
        return this.a.toString() + ".wrap(" + obj.toString() + ")";
    }
}
