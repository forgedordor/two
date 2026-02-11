package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cduw implements dqzt {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Boolean c() {
        return Boolean.valueOf(crbf.e());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqzt
    public final boolean a(ewut ewutVar) {
        if (ewutVar.equals(ewut.GDD_BUGLE_EMOJIFY)) {
            return c().booleanValue();
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqzt
    public final /* bridge */ /* synthetic */ ListenableFuture b(ewut ewutVar) {
        return ewutVar == ewut.GDD_BUGLE_EMOJIFY ? eijx.e(c()) : eijx.e(false);
    }
}
