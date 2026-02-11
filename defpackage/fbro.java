package defpackage;

import io.grpc.Status;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbro {
    public final Status a;
    public final Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbro(Object obj) {
        this.b = obj;
        this.a = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            fbro fbroVar = (fbro) obj;
            if (ejwh.a(this.a, fbroVar.a) && ejwh.a(this.b, fbroVar.b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Object obj = this.b;
        if (obj != null) {
            ejwf ejwfVarB = ejwg.b(this);
            ejwfVarB.b("config", obj);
            return ejwfVarB.toString();
        }
        ejwf ejwfVarB2 = ejwg.b(this);
        ejwfVarB2.b("error", this.a);
        return ejwfVarB2.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public fbro(Status status) {
        this.b = null;
        this.a = status;
        ejwl.f(!status.f(), "cannot use OK status: %s", status);
    }
}
