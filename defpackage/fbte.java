package defpackage;

import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import io.grpc.Status;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbte {
    private final Status a;
    private final Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbte(Status status, Object obj) {
        this.a = status;
        this.b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static fbte b(Status status) {
        status.getClass();
        fbte fbteVar = new fbte(status, null);
        ejwl.f(!status.f(), "cannot use OK status: %s", status);
        return fbteVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Status a() {
        Status status = this.a;
        return status == null ? Status.b : status;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c() {
        if (this.a == null) {
            return this.b;
        }
        throw new IllegalStateException("No value present.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean d() {
        return this.a == null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof fbte)) {
            return false;
        }
        fbte fbteVar = (fbte) obj;
        if (d() == fbteVar.d()) {
            return d() ? ejwh.a(this.b, fbteVar.b) : ejwh.a(this.a, fbteVar.a);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ejwf ejwfVarB = ejwg.b(this);
        Status status = this.a;
        if (status == null) {
            ejwfVarB.b(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.VALUE, this.b);
        } else {
            ejwfVarB.b("error", status);
        }
        return ejwfVarB.toString();
    }
}
