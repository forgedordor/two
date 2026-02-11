package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dxzg extends FrameLayout implements dyyh {
    private boolean a;
    private boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxzg(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public abstract int a();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyh
    public final void b(dyyb dyybVar) {
        if (this.a) {
            dyybVar.c(this, a());
            this.b = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(dyyb dyybVar, dsva dsvaVar) {
        if (this.a) {
            dyybVar.d(this, a(), dsvaVar);
            this.b = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        this.a = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyyh
    public final void gW(dyyb dyybVar) {
        if (this.a && this.b) {
            dyybVar.e(this);
            this.b = false;
        }
    }
}
