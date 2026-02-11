package com.google.android.rcs.client.messaging;

import defpackage.ekgb;
import defpackage.ekjz;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class AutoValue_GetGroupNotificationsResponse extends GetGroupNotificationsResponse {
    private final MessagingResult a;
    private final ekgb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AutoValue_GetGroupNotificationsResponse(MessagingResult messagingResult, ekgb ekgbVar) {
        this.a = messagingResult;
        this.b = ekgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.GetGroupNotificationsResponse
    public final MessagingResult a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.GetGroupNotificationsResponse
    public final ekgb b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof GetGroupNotificationsResponse) {
            GetGroupNotificationsResponse getGroupNotificationsResponse = (GetGroupNotificationsResponse) obj;
            if (this.a.equals(getGroupNotificationsResponse.a()) && ekjz.h(this.b, getGroupNotificationsResponse.b())) {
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
        ekgb ekgbVar = this.b;
        return "GetGroupNotificationsResponse{result=" + this.a.toString() + ", notifications=" + ekgbVar.toString() + "}";
    }
}
