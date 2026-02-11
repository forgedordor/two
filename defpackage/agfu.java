package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agfu implements afzv {
    public final ResolvedRecipient a;
    public final xvc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agfu(ResolvedRecipient resolvedRecipient, xvc xvcVar) {
        this.a = resolvedRecipient;
        this.b = xvcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof agfu)) {
            return false;
        }
        agfu agfuVar = (agfu) obj;
        return fdbq.f(this.a, agfuVar.a) && fdbq.f(this.b, agfuVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "ShowOrAddContact(recipient=" + this.a + ", layoutRect=" + this.b + ")";
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0006: CONSTRUCTOR 
      (r3v0 com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient)
      (wrap:xvc:0x0003: CONSTRUCTOR (0 int), (0 int), (0 int), (0 int) A[MD:(int, int, int, int):void (m), WRAPPED] (LINE:2) call: xvc.<init>(int, int, int, int):void type: CONSTRUCTOR)
     A[MD:(com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient, xvc):void (m)] (LINE:3) call: agfu.<init>(com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient, xvc):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ agfu(ResolvedRecipient resolvedRecipient) {
        this(resolvedRecipient, new xvc(0, 0, 0, 0));
    }
}
