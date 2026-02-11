package com.google.communication.synapse.security.scytale;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class SenderTrustedInfo {
    final byte[] identityKey;
    final ArrayList<UserDevice> knownUserIdRepresentations;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SenderTrustedInfo(byte[] bArr, ArrayList<UserDevice> arrayList) {
        this.identityKey = bArr;
        this.knownUserIdRepresentations = arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] getIdentityKey() {
        return this.identityKey;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ArrayList<UserDevice> getKnownUserIdRepresentations() {
        return this.knownUserIdRepresentations;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        ArrayList<UserDevice> arrayList = this.knownUserIdRepresentations;
        return "SenderTrustedInfo{identityKey=" + String.valueOf(this.identityKey) + ",knownUserIdRepresentations=" + String.valueOf(arrayList) + "}";
    }
}
