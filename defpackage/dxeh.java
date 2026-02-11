package defpackage;

import android.graphics.drawable.Drawable;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dxeh extends pnz {
    final /* synthetic */ dxei b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxeh(dxei dxeiVar) {
        this.b = dxeiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pnz
    public final void b(Drawable drawable) {
        this.b.b.post(new Runnable() { // from class: dxeg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.c.start();
            }
        });
    }
}
