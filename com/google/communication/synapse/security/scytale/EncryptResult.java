package com.google.communication.synapse.security.scytale;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class EncryptResult {
    final SecureMessage encryptedData;
    final ArrayList<UserDevices> missingSessions;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EncryptResult(ArrayList<UserDevices> arrayList, SecureMessage secureMessage) {
        this.missingSessions = arrayList;
        this.encryptedData = secureMessage;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SecureMessage getEncryptedData() {
        return this.encryptedData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ArrayList<UserDevices> getMissingSessions() {
        return this.missingSessions;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        SecureMessage secureMessage = this.encryptedData;
        return "EncryptResult{missingSessions=" + String.valueOf(this.missingSessions) + ",encryptedData=" + String.valueOf(secureMessage) + "}";
    }
}
