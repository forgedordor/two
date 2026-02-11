package com.google.android.apps.messaging.navigation.targets;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.agcr;
import defpackage.fdbq;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class EditedMedia implements Parcelable {
    public static final Parcelable.Creator<EditedMedia> CREATOR = new agcr();
    public final String a;
    public final Uri b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EditedMedia(String str, Uri uri) {
        str.getClass();
        uri.getClass();
        this.a = str;
        this.b = uri;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditedMedia)) {
            return false;
        }
        EditedMedia editedMedia = (EditedMedia) obj;
        return fdbq.f(this.a, editedMedia.a) && fdbq.f(this.b, editedMedia.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "EditedMedia(contentType=" + this.a + ", uri=" + this.b + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeParcelable(this.b, i);
    }
}
