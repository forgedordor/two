package com.google.communication.synapse.security.scytale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class DecryptionResult {
    final byte[] decryptedMessage;
    final DecryptionResultStatus status;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DecryptionResult(byte[] bArr, DecryptionResultStatus decryptionResultStatus) {
        this.decryptedMessage = bArr;
        this.status = decryptionResultStatus;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] getDecryptedMessage() {
        return this.decryptedMessage;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DecryptionResultStatus getStatus() {
        return this.status;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        DecryptionResultStatus decryptionResultStatus = this.status;
        return "DecryptionResult{decryptedMessage=" + String.valueOf(this.decryptedMessage) + ",status=" + String.valueOf(decryptionResultStatus) + "}";
    }
}
