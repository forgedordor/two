package com.google.android.apps.messaging.videotrimmer;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.daoj;
import defpackage.fdbk;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class FileInfoResult implements Parcelable {
    public static final Parcelable.Creator<FileInfoResult> CREATOR = new daoj();
    public final String a;
    public final long b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FileInfoResult(Parcel parcel, fdbk fdbkVar) {
        String string = parcel.readString();
        string.getClass();
        this(string, parcel.readLong());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeLong(this.b);
    }

    public FileInfoResult(String str, long j) {
        str.getClass();
        this.a = str;
        this.b = j;
    }
}
