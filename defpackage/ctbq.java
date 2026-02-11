package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public enum ctbq {
    LIST_CONVERSATIONS_REQUEST,
    LIST_MESSAGES_REQUEST,
    SEND_REACTION_REQUEST,
    REQUESTPAYLOAD_NOT_SET;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ctbq a(int i) {
        if (i == 0) {
            return REQUESTPAYLOAD_NOT_SET;
        }
        if (i == 2) {
            return LIST_CONVERSATIONS_REQUEST;
        }
        if (i == 3) {
            return LIST_MESSAGES_REQUEST;
        }
        if (i != 4) {
            return null;
        }
        return SEND_REACTION_REQUEST;
    }
}
