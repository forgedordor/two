package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum elic implements evst {
    BUGLE_ADVANCED_FEEDBACK_PARTNER_SHARING_CONSENT_UNKNOWN(0),
    BUGLE_ADVANCED_FEEDBACK_PARTNER_SHARING_CONSENT_NOT_REQUIRED(1),
    BUGLE_ADVANCED_FEEDBACK_PARTNER_SHARING_CONSENT_CONSENTED(2),
    BUGLE_ADVANCED_FEEDBACK_PARTNER_SHARING_CONSENT_REJECTED(3);

    public final int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    elic(int i) {
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.e);
    }
}
