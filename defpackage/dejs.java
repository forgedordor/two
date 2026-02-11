package defpackage;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.usagereporting.internal.UsageReportingClientImpl;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dejs extends dceu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dceu
    public final /* synthetic */ dcfc b(Context context, Looper looper, dcke dckeVar, Object obj, dcfo dcfoVar, dcfp dcfpVar) {
        return new UsageReportingClientImpl(context, looper, dckeVar, dcfoVar, dcfpVar);
    }
}
