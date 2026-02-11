package com.google.communication.synapse.security.scytale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class MediaDecryptionParams {
    final byte[] digest;
    final byte[] keyMaterial;
    final int version;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MediaDecryptionParams(byte[] bArr, byte[] bArr2, int i) {
        this.keyMaterial = bArr;
        this.digest = bArr2;
        this.version = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] getDigest() {
        return this.digest;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] getKeyMaterial() {
        return this.keyMaterial;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getVersion() {
        return this.version;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        byte[] bArr = this.digest;
        return "MediaDecryptionParams{keyMaterial=" + String.valueOf(this.keyMaterial) + ",digest=" + String.valueOf(bArr) + ",version=" + this.version + "}";
    }
}
