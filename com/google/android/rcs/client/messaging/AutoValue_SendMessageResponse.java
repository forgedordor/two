package com.google.android.rcs.client.messaging;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class AutoValue_SendMessageResponse extends SendMessageResponse {
    private final MessagingResult a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AutoValue_SendMessageResponse(MessagingResult messagingResult) {
        this.a = messagingResult;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.SendMessageResponse
    public final MessagingResult a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SendMessageResponse) {
            return this.a.equals(((SendMessageResponse) obj).a());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SendMessageResponse{result=" + this.a.toString() + "}";
    }
}
