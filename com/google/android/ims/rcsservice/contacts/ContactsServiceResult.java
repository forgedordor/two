package com.google.android.ims.rcsservice.contacts;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dhca;
import defpackage.dstt;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class ContactsServiceResult extends dstt {
    public static final Parcelable.Creator<ContactsServiceResult> CREATOR = new dhca();
    private long a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ContactsServiceResult(int i, String str) {
        this(0L, i, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.code);
        parcel.writeString(this.description);
        parcel.writeLong(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ContactsServiceResult(long j, int i, String str) {
        this.a = j;
        this.code = i;
        this.description = str;
    }

    public ContactsServiceResult(Parcel parcel) {
        this.a = 0L;
        this.code = parcel.readInt();
        this.description = parcel.readString();
        this.a = parcel.readLong();
    }
}
