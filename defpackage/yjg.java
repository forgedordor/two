package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yjg implements yit {
    private final MessageId a;
    private final Long b;
    private final boolean c = false;
    private final auyl d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yjg(MessageId messageId, Long l, auyl auylVar) {
        this.a = messageId;
        this.b = l;
        this.d = auylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yit
    public final MessageId a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yit
    public final auyl b() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yjg)) {
            return false;
        }
        yjg yjgVar = (yjg) obj;
        if (!fdbq.f(this.a, yjgVar.a) || !fdbq.f(this.b, yjgVar.b)) {
            return false;
        }
        boolean z = yjgVar.c;
        return fdbq.f(this.d, yjgVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + 1237) * 31) + this.d.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "EagerBugleMessageUiDataWrapper(id=" + this.a + ", timestamp=" + this.b + ", requiresImmediateRefresh=false, value=" + this.d + ")";
    }
}
