package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfpm {
    public final MessageId a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfpm() {
        this((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cfpm) && fdbq.f(this.a, ((cfpm) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        MessageId messageId = this.a;
        if (messageId == null) {
            return 0;
        }
        return messageId.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "AdditionalReflectedMessageParams(repliedToMessageId=" + this.a + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public cfpm(MessageId messageId) {
        this.a = messageId;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR 
      (wrap:com.google.android.apps.messaging.shared.api.messaging.MessageId:?: CAST (com.google.android.apps.messaging.shared.api.messaging.MessageId) (null com.google.android.apps.messaging.shared.api.messaging.MessageId))
     A[MD:(com.google.android.apps.messaging.shared.api.messaging.MessageId):void (m)] (LINE:3) call: cfpm.<init>(com.google.android.apps.messaging.shared.api.messaging.MessageId):void type: THIS */
    public /* synthetic */ cfpm(byte[] bArr) {
        this((MessageId) null);
    }
}
