package com.google.communication.synapse.security.scytale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class PlaintextMessage {
    final String messageId;
    final byte[] plainText;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PlaintextMessage(String str, byte[] bArr) {
        this.messageId = str;
        this.plainText = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getMessageId() {
        return this.messageId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] getPlainText() {
        return this.plainText;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        return "PlaintextMessage{messageId=" + this.messageId + ",plainText=" + String.valueOf(this.plainText) + "}";
    }
}
