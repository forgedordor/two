package com.google.communication.synapse.security.scytale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class RecreateFtdSessionResult {
    final String canReencryptMessageId;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RecreateFtdSessionResult(String str) {
        this.canReencryptMessageId = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getCanReencryptMessageId() {
        return this.canReencryptMessageId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        return "RecreateFtdSessionResult{canReencryptMessageId=" + this.canReencryptMessageId + "}";
    }
}
