package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.time.trustedtime.dto.TimeSignalResult;
import com.google.android.gms.time.trustedtime.internal.IOnLatestTimeSignalCallback;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dehp extends IOnLatestTimeSignalCallback.Stub {
    final /* synthetic */ defr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dehp(defr defrVar) {
        this.a = defrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.time.trustedtime.internal.IOnLatestTimeSignalCallback
    public final void onLatestTimeSignal(Status status, TimeSignalResult timeSignalResult) {
        dcjb.b(status, timeSignalResult, this.a);
    }
}
