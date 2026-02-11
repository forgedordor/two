package com.google.frameworks.client.data.android.server.contrib.parcelables;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.esuk;
import defpackage.fdbq;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ParcelableBinder<T extends IBinder> implements Parcelable {
    public static final Parcelable.Creator<ParcelableBinder<?>> CREATOR = new esuk();
    private final T binder;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ParcelableBinder(T t) {
        t.getClass();
        this.binder = t;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: com.google.frameworks.client.data.android.server.contrib.parcelables.ParcelableBinder */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParcelableBinder copy$default(ParcelableBinder parcelableBinder, IBinder iBinder, int i, Object obj) {
        if ((i & 1) != 0) {
            iBinder = parcelableBinder.binder;
        }
        return parcelableBinder.copy(iBinder);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final T component1() {
        return this.binder;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ParcelableBinder<T> copy(T t) {
        t.getClass();
        return new ParcelableBinder<>(t);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ParcelableBinder) && fdbq.f(this.binder, ((ParcelableBinder) obj).binder);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final T getBinder() {
        return this.binder;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int hashCode() {
        return this.binder.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        return "ParcelableBinder(binder=" + this.binder + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeStrongBinder(this.binder);
    }
}
