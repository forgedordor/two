package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes.dex */
final class aon implements ama {
    public kog a;
    public final ListenableFuture b = kol.a(new koi() { // from class: aol
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.koi
        public final Object a(kog kogVar) {
            this.a.a = kogVar;
            return "waitFor3AResult";
        }
    });
    private final aom c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aon(aom aomVar) {
        this.c = aomVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ama
    public final boolean a(TotalCaptureResult totalCaptureResult) {
        aom aomVar = this.c;
        if (aomVar != null && !aomVar.a(totalCaptureResult)) {
            return false;
        }
        this.a.b(totalCaptureResult);
        return true;
    }
}
