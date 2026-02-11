package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.ims.rcs.singleregistration.SingleRegistrationVendorImsServiceResult;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhba implements Parcelable.Creator {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        return new SingleRegistrationVendorImsServiceResult(parcel);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new SingleRegistrationVendorImsServiceResult[i];
    }
}
