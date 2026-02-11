package com.google.android.rcs.client.messaging;

import android.app.PendingIntent;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class AutoValue_RevokeMessageRequest extends RevokeMessageRequest {
    private final PendingIntent a;
    private final com.google.android.rcs.client.messaging.data.Conversation b;
    private final String c;
    private final Optional d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AutoValue_RevokeMessageRequest(PendingIntent pendingIntent, com.google.android.rcs.client.messaging.data.Conversation conversation, String str, Optional optional) {
        this.a = pendingIntent;
        this.b = conversation;
        this.c = str;
        this.d = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.RevokeMessageRequest
    public final PendingIntent a() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.RevokeMessageRequest
    public final com.google.android.rcs.client.messaging.data.Conversation b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.RevokeMessageRequest
    public final Optional c() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.RevokeMessageRequest
    public final String d() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RevokeMessageRequest) {
            RevokeMessageRequest revokeMessageRequest = (RevokeMessageRequest) obj;
            if (this.a.equals(revokeMessageRequest.a()) && this.b.equals(revokeMessageRequest.b()) && this.c.equals(revokeMessageRequest.d()) && this.d.equals(revokeMessageRequest.c())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Optional optional = this.d;
        com.google.android.rcs.client.messaging.data.Conversation conversation = this.b;
        return "RevokeMessageRequest{intent=" + this.a.toString() + ", conversation=" + conversation.toString() + ", messageId=" + this.c + ", opaqueData=" + String.valueOf(optional) + "}";
    }
}
