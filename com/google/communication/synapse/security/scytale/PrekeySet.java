package com.google.communication.synapse.security.scytale;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class PrekeySet {
    final ArrayList<Prekey> prekeys;
    final Prekey signedPrekey;
    final int version;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PrekeySet(int i, ArrayList<Prekey> arrayList, Prekey prekey) {
        this.version = i;
        this.prekeys = arrayList;
        this.signedPrekey = prekey;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ArrayList<Prekey> getPrekeys() {
        return this.prekeys;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Prekey getSignedPrekey() {
        return this.signedPrekey;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int getVersion() {
        return this.version;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        Prekey prekey = this.signedPrekey;
        return "PrekeySet{version=" + this.version + ",prekeys=" + String.valueOf(this.prekeys) + ",signedPrekey=" + String.valueOf(prekey) + "}";
    }
}
