package com.google.android.rcs.client.messaging;

import com.google.android.rcs.client.messaging.data.TraceId;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class AutoValue_GetMessagesRequest extends GetMessagesRequest {
    private final int b;
    private final TraceId c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AutoValue_GetMessagesRequest(int i, TraceId traceId) {
        this.b = i;
        this.c = traceId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.GetMessagesRequest
    public final int a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.rcs.client.messaging.GetMessagesRequest
    public final TraceId b() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof GetMessagesRequest) {
            GetMessagesRequest getMessagesRequest = (GetMessagesRequest) obj;
            if (this.b == getMessagesRequest.a() && this.c.equals(getMessagesRequest.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((this.b ^ 1000003) * 1000003) ^ this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "GetMessagesRequest{limit=" + this.b + ", traceId=" + String.valueOf(this.c) + "}";
    }
}
