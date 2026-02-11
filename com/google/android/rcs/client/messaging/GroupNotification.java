package com.google.android.rcs.client.messaging;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.efeh;
import defpackage.efmp;

/* compiled from: PG */
@Deprecated
/* loaded from: classes5.dex */
public abstract class GroupNotification implements Parcelable {
    public static final Parcelable.Creator<GroupNotification> CREATOR = new efeh();

    public abstract Conversation a();

    public abstract GroupInformation b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        efmp.q(parcel, 1, a(), i);
        efmp.q(parcel, 2, b(), i);
        efmp.l(parcel);
    }
}
