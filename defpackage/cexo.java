package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cexo extends ceze {
    private final Optional a;
    private final eiju b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cexo(Optional optional, eiju eijuVar) {
        if (optional == null) {
            throw new NullPointerException("Null getSelf");
        }
        this.a = optional;
        if (eijuVar == null) {
            throw new NullPointerException("Null isSelfE2eeProvisioned");
        }
        this.b = eijuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ceze
    public final eiju a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ceze
    public final Optional b() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ceze) {
            ceze cezeVar = (ceze) obj;
            if (this.a.equals(cezeVar.b()) && this.b.equals(cezeVar.a())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        eiju eijuVar = this.b;
        return "ConversationSelfResult{getSelf=" + this.a.toString() + ", isSelfE2eeProvisioned=" + eijuVar.toString() + "}";
    }
}
