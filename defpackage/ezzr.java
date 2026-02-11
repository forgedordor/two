package defpackage;

import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ezzr implements esoa {
    private final dzfh b = dzfh.a(ezzw.a, new dzfh("ReceiveMessagesExpress"));
    private final ekhx c = ekhx.r("https://www.googleapis.com/auth/tachyon", "https://www.googleapis.com/auth/android-messages");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esoa
    public final dzfh a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esoa
    public final Set b() {
        ekhx ekhxVar = this.c;
        return ekhxVar.isEmpty() ? ezzw.n.p : ekhxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.b.a;
    }
}
