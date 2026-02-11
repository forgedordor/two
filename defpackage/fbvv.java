package defpackage;

import java.net.SocketAddress;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbvv extends SocketAddress {
    private static final long serialVersionUID = 0;
    private final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbvv(int i) {
        this.a = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        return (obj instanceof fbvv) && this.a == ((fbvv) obj).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "BoundClientAddress[" + this.a + "]";
    }
}
