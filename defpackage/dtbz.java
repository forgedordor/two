package defpackage;

import android.view.Choreographer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dtbz {
    private Choreographer.FrameCallback a;

    public abstract void a(long j);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final Choreographer.FrameCallback b() {
        if (this.a == null) {
            this.a = new Choreographer.FrameCallback() { // from class: dtby
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    this.a.a(j);
                }
            };
        }
        return this.a;
    }
}
