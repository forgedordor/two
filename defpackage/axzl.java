package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.apps.messaging.shared.datamodel.action.ReceiveCloudSyncMessageAction;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class axzl implements Parcelable.Creator {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        return ((axzm) ((ReceiveCloudSyncMessageAction.a) cqtf.a(ReceiveCloudSyncMessageAction.a.class)).bj()).c(parcel);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ReceiveCloudSyncMessageAction[i];
    }
}
