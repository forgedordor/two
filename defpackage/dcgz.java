package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dcgz implements dcfr {
    final /* synthetic */ BasePendingResult a;
    final /* synthetic */ dchb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dcgz(dchb dchbVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        this.b = dchbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dcfr
    public final void a(Status status) {
        this.b.a.remove(this.a);
    }
}
