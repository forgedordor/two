package com.google.communication.synapse.security.scytale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class DecryptResult {
    final byte[] decryptedMessage;
    final ReceiptInfo receipt;
    final DecryptState status;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DecryptResult(DecryptState decryptState, byte[] bArr, ReceiptInfo receiptInfo) {
        this.status = decryptState;
        this.decryptedMessage = bArr;
        this.receipt = receiptInfo;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] getDecryptedMessage() {
        return this.decryptedMessage;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ReceiptInfo getReceipt() {
        return this.receipt;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DecryptState getStatus() {
        return this.status;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        ReceiptInfo receiptInfo = this.receipt;
        byte[] bArr = this.decryptedMessage;
        return "DecryptResult{status=" + String.valueOf(this.status) + ",decryptedMessage=" + String.valueOf(bArr) + ",receipt=" + String.valueOf(receiptInfo) + "}";
    }
}
