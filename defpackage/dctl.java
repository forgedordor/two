package defpackage;

import android.util.Log;
import com.google.android.apps.tachyon.clientapi.IGetMeetApiAvailabilityCallback;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dctl extends IGetMeetApiAvailabilityCallback.Stub {
    final /* synthetic */ defr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dctl(defr defrVar) {
        this.a = defrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.apps.tachyon.clientapi.IGetMeetApiAvailabilityCallback
    public final void onResult(byte[] bArr) {
        try {
            this.a.b(new dctd(true, true, ((epgi) evsn.parseFrom(epgi.a, bArr, evrr.a())).b));
        } catch (evtj | NullPointerException e) {
            Log.e("DuoStateFetcher", "Error getting Meet registered.", e);
            this.a.b(new dctd(true, true, false));
        }
    }
}
