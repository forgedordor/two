package com.google.communication.synapse.security.scytale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class SecureMessage {
    final byte[] cipherText;
    final String messageId;
    final SecureMessageType type;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SecureMessage(String str, SecureMessageType secureMessageType, byte[] bArr) {
        this.messageId = str;
        this.type = secureMessageType;
        this.cipherText = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] getCipherText() {
        return this.cipherText;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getMessageId() {
        return this.messageId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SecureMessageType getType() {
        return this.type;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        byte[] bArr = this.cipherText;
        return "SecureMessage{messageId=" + this.messageId + ",type=" + String.valueOf(this.type) + ",cipherText=" + String.valueOf(bArr) + "}";
    }
}
