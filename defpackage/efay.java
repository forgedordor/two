package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.rcs.client.lifecycle.RcsEngineLifecycleServiceResult;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efay implements Parcelable.Creator {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        return new RcsEngineLifecycleServiceResult(parcel);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new RcsEngineLifecycleServiceResult[i];
    }
}
