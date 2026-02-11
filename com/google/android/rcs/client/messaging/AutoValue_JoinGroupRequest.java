package com.google.android.rcs.client.messaging;

import android.app.PendingIntent;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class AutoValue_JoinGroupRequest extends JoinGroupRequest {
    private final PendingIntent a;
    private final com.google.android.rcs.client.messaging.data.Conversation b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AutoValue_JoinGroupRequest(PendingIntent pendingIntent, com.google.android.rcs.client.messaging.data.Conversation conversation) {
        this.a = pendingIntent;
        this.b = conversation;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.JoinGroupRequest
    public final PendingIntent a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.JoinGroupRequest
    public final com.google.android.rcs.client.messaging.data.Conversation b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JoinGroupRequest) {
            JoinGroupRequest joinGroupRequest = (JoinGroupRequest) obj;
            if (this.a.equals(joinGroupRequest.a()) && this.b.equals(joinGroupRequest.b())) {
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
        com.google.android.rcs.client.messaging.data.Conversation conversation = this.b;
        return "JoinGroupRequest{intent=" + this.a.toString() + ", conversation=" + conversation.toString() + "}";
    }
}
