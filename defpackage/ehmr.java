package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ehmr implements eooy {
    final /* synthetic */ Map.Entry a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehmr(Map.Entry entry) {
        this.a = entry;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eooy
    public final ListenableFuture a() {
        return ((ehlj) ((fcsu) this.a.getValue()).b()).a();
    }
}
