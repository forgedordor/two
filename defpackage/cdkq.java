package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdkq implements ehaw {
    final /* synthetic */ cdku a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdkq(cdku cdkuVar) {
        this.a = cdkuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final egyk a() {
        return cdku.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    @Override // defpackage.ehaw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ListenableFuture b() {
        Object cdixVar;
        if (abxb.a()) {
            fcsu fcsuVar = this.a.f;
            cdixVar = ((Optional) ((cdji) fcsuVar.b()).c.get()).isEmpty() ? new cdix() : (cdjb) ((Optional) ((cdji) fcsuVar.b()).c.get()).get();
        }
        return eijx.e(cdixVar);
    }
}
