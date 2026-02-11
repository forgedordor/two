package defpackage;

import android.os.HandlerThread;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nbr implements nce {
    public final ejxr a;
    public final ejxr b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nbr(final int i) {
        ejxr ejxrVar = new ejxr() { // from class: nbp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return new HandlerThread(nbs.d(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            }
        };
        ejxr ejxrVar2 = new ejxr() { // from class: nbq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return new HandlerThread(nbs.d(i, "ExoPlayer:MediaCodecQueueingThread:"));
            }
        };
        this.a = ejxrVar;
        this.b = ejxrVar2;
    }
}
