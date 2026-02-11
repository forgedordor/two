package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yjh implements yit {
    public final fctc a;
    private final MessageId b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yjh(MessageId messageId, fdae fdaeVar) {
        this.b = messageId;
        this.a = fctd.b(2, fdaeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yit
    public final MessageId a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.yit
    public final auyl b() {
        return (auyl) this.a.a();
    }
}
