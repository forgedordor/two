package com.google.android.apps.messaging.shared.datamodel.action;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import defpackage.axpd;
import defpackage.axpe;
import defpackage.aymo;
import defpackage.cmqa;
import defpackage.eieu;
import defpackage.eiiy;
import defpackage.elgm;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class HandleLowStorageAction extends Action<Boolean> implements Parcelable {
    public static final Parcelable.Creator<Action<Boolean>> CREATOR = new axpd();
    private final cmqa a;

    /* compiled from: PG */
    public interface a {
        axpe hL();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HandleLowStorageAction(cmqa cmqaVar, Parcel parcel) {
        super(parcel, elgm.HANDLE_LOW_STORAGE_ACTION);
        this.a = cmqaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final eieu a() {
        return eiiy.k("HandleLowStorageAction");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object b() {
        boolean z;
        int i;
        aymo aymoVar = this.v;
        String strL = aymoVar.l("deletion_target");
        int iHashCode = strL.hashCode();
        if (iHashCode != -1883682684) {
            z = (iHashCode == -661444761 && strL.equals("MEDIA_MESSAGES")) ? false : -1;
        } else if (strL.equals("OLD_MESSAGES")) {
            z = true;
        }
        if (!z) {
            i = 1;
        } else {
            if (!z) {
                throw new IllegalArgumentException();
            }
            i = 2;
        }
        this.a.c(i - 1, aymoVar.d("cutoff_duration_millis"));
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.messaging.shared.datamodel.action.common.Action
    public final String c() {
        return "Bugle.DataModel.Action.HandleLowStorage.ExecuteAction.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C(parcel, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public HandleLowStorageAction(cmqa cmqaVar, int i, long j) {
        super(elgm.HANDLE_LOW_STORAGE_ACTION);
        this.a = cmqaVar;
        this.v.v("deletion_target", i != 1 ? "OLD_MESSAGES" : "MEDIA_MESSAGES");
        this.v.s("cutoff_duration_millis", j);
    }
}
