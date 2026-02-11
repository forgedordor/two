package com.google.android.ims.rcsservice.transportcontrol;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dhed;
import defpackage.dstt;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class TransportControlServiceResult extends dstt {
    public static final Parcelable.Creator<TransportControlServiceResult> CREATOR = new dhed();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public TransportControlServiceResult(int i) {
        this.code = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.code);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public TransportControlServiceResult(Parcel parcel) {
        this.code = parcel.readInt();
    }
}
