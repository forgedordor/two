package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
final class anz implements bep {
    public final aoj a;
    private final Executor b;
    private final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anz(aoj aojVar, Executor executor, int i) {
        this.a = aojVar;
        this.b = executor;
        this.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bep
    public final ListenableFuture a() {
        return kol.a(new koi() { // from class: anx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.koi
            public final Object a(kog kogVar) {
                this.a.a.c();
                kogVar.b(null);
                return "invokePostCaptureFuture";
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bep
    public final ListenableFuture b() {
        bbs.a("Camera2CapturePipeline", "invokePreCapture");
        return bqk.f(bpw.a(this.a.a(this.c)), new akv() { // from class: any
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.akv
            public final Object a(Object obj) {
                return null;
            }
        }, this.b);
    }
}
