package com.google.android.libraries.geller.portable;

import defpackage.drem;
import defpackage.ekhx;
import defpackage.ekon;
import defpackage.ekqg;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class GellerStorageChangeListenerHandler {
    private ekhx a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GellerStorageChangeListenerHandler(ekhx ekhxVar) {
        this.a = ekon.a;
        if (ekhxVar != null) {
            this.a = ekhxVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    void notifyOnDeletion(String str, String str2) {
        ekqg ekqgVarListIterator = this.a.listIterator();
        while (ekqgVarListIterator.hasNext()) {
            ((drem) ekqgVarListIterator.next()).a();
        }
    }
}
