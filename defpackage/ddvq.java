package defpackage;

import com.google.android.gms.people.contactssync.internal.AbstractContactsSyncServiceCallbacks;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ddvq extends AbstractContactsSyncServiceCallbacks {
    final /* synthetic */ dcib a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ddvq(dcib dcibVar) {
        this.a = dcibVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.people.contactssync.internal.AbstractContactsSyncServiceCallbacks, com.google.android.gms.people.contactssync.internal.IContactsSyncServiceCallbacks
    public final void onDeviceContactsSyncSettingChanged() {
        this.a.b(new ddvp());
    }
}
