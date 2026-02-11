package defpackage;

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class axit {
    final String a = eiiy.d();
    final ejxr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public axit() {
        final RuntimeException runtimeException = new RuntimeException();
        this.b = ejxx.a(new ejxr() { // from class: axis
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return Arrays.toString(runtimeException.getStackTrace());
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a() {
        return (String) this.b.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof axit)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        axit axitVar = (axit) obj;
        return Objects.equals(axitVar.a, this.a) && Objects.equals(axitVar.a(), a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Objects.hash(a(), this.a);
    }
}
