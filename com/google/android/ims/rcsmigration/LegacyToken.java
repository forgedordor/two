package com.google.android.ims.rcsmigration;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dhbn;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class LegacyToken implements Parcelable {
    public static final Parcelable.Creator<LegacyToken> CREATOR = new dhbn();
    private final String a;
    private final long b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LegacyToken(String str, long j) {
        this.a = str;
        this.b = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeLong(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public LegacyToken(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readLong();
    }
}
