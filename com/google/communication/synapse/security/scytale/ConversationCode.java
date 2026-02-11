package com.google.communication.synapse.security.scytale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ConversationCode {
    final String printableCode;
    final byte[] scannableCode;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ConversationCode(String str, byte[] bArr) {
        this.printableCode = str;
        this.scannableCode = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getPrintableCode() {
        return this.printableCode;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] getScannableCode() {
        return this.scannableCode;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        return "ConversationCode{printableCode=" + this.printableCode + ",scannableCode=" + String.valueOf(this.scannableCode) + "}";
    }
}
