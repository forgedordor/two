package com.google.communication.synapse.security.scytale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ReceiptInfo {
    final ReceiptError error;
    final String messageId;
    final long messageTimestampUsec;
    final byte[] signature;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ReceiptInfo(String str, long j, ReceiptError receiptError, byte[] bArr) {
        this.messageId = str;
        this.messageTimestampUsec = j;
        this.error = receiptError;
        this.signature = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ReceiptError getError() {
        return this.error;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getMessageId() {
        return this.messageId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public long getMessageTimestampUsec() {
        return this.messageTimestampUsec;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] getSignature() {
        return this.signature;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        byte[] bArr = this.signature;
        return "ReceiptInfo{messageId=" + this.messageId + ",messageTimestampUsec=" + this.messageTimestampUsec + ",error=" + String.valueOf(this.error) + ",signature=" + String.valueOf(bArr) + "}";
    }
}
