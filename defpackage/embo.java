package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public enum embo implements evst {
    UNDEFINED(0),
    XMS_MESSAGE_ON_RCS_GROUP(1),
    RECIPIENT_LOST_RCS(2),
    ATTACHMENT_FAILED_TO_SEND(3),
    MESSAGE_TO_NON_ENCRYPTED_RECIPIENT(4),
    RECIPIENT_DID_NOT_DECRYPT(5),
    ATTACHMENT_PROCESS_FAILED(6),
    APP_RESTART(7),
    EMERGENCY_NUMBER(8),
    CANCELED(9),
    SENDING_TIMEOUT(10),
    DELIVERY_TIMEOUT(11),
    RECIPIENT_NEGATIVE_DELIVERY(12);

    public final int n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    embo(int i) {
        this.n = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.evst
    public final int a() {
        return this.n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.n);
    }
}
