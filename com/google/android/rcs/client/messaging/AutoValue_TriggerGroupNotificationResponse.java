package com.google.android.rcs.client.messaging;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class AutoValue_TriggerGroupNotificationResponse extends TriggerGroupNotificationResponse {
    private final MessagingResult a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AutoValue_TriggerGroupNotificationResponse(MessagingResult messagingResult) {
        this.a = messagingResult;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.TriggerGroupNotificationResponse
    public final MessagingResult a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof TriggerGroupNotificationResponse) {
            return this.a.equals(((TriggerGroupNotificationResponse) obj).a());
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "TriggerGroupNotificationResponse{result=" + this.a.toString() + "}";
    }
}
