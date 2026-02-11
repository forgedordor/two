package com.google.communication.synapse.security.scytale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class PrekeyBundle {
    final String deviceId;
    final byte[] identityKey;
    final Prekey prekey;
    final Prekey signedPrekey;
    final String userId;
    final int version;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PrekeyBundle(int i, String str, String str2, Prekey prekey, Prekey prekey2, byte[] bArr) {
        this.version = i;
        this.userId = str;
        this.deviceId = str2;
        this.prekey = prekey;
        this.signedPrekey = prekey2;
        this.identityKey = bArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getDeviceId() {
        return this.deviceId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] getIdentityKey() {
        return this.identityKey;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Prekey getPrekey() {
        return this.prekey;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Prekey getSignedPrekey() {
        return this.signedPrekey;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String getUserId() {
        return this.userId;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getVersion() {
        return this.version;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        byte[] bArr = this.identityKey;
        Prekey prekey = this.signedPrekey;
        return "PrekeyBundle{version=" + this.version + ",userId=" + this.userId + ",deviceId=" + this.deviceId + ",prekey=" + String.valueOf(this.prekey) + ",signedPrekey=" + String.valueOf(prekey) + ",identityKey=" + String.valueOf(bArr) + "}";
    }
}
