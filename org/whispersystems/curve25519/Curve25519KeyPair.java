package org.whispersystems.curve25519;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class Curve25519KeyPair {
    private final byte[] privateKey;
    private final byte[] publicKey;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Curve25519KeyPair(byte[] bArr, byte[] bArr2) {
        this.publicKey = bArr;
        this.privateKey = bArr2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] getPrivateKey() {
        return this.privateKey;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] getPublicKey() {
        return this.publicKey;
    }
}
