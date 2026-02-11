package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class eaqx implements Parcelable.Creator {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return new eaqy((eatb) parcel.readParcelable(easv.class.getClassLoader()), (eatb) parcel.readParcelable(easv.class.getClassLoader()), (eatb) parcel.readParcelable(easv.class.getClassLoader()), (eatb) parcel.readParcelable(easv.class.getClassLoader()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new eaqy[i];
    }
}
