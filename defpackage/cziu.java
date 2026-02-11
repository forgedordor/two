package defpackage;

import android.view.View;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.ui.common.SwitchImageView;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cziu {
    public boolean a = false;
    public boolean b;
    private SwitchImageView c;
    private final czfc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cziu(czfc czfcVar) {
        this.d = czfcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static final int e(boolean z) {
        return z ? R.string.camera_flash_on : R.string.camera_flash_off;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static final int f(boolean z) {
        return z ? R.drawable.ic_flash_on_shadow : R.drawable.ic_flash_off_shadow;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(SwitchImageView switchImageView, boolean z) {
        this.c = switchImageView;
        this.b = z;
        switchImageView.b(f(true), new View.OnClickListener() { // from class: czis
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.b();
            }
        }, switchImageView.getContext().getString(e(true)));
        this.c.b(f(false), new View.OnClickListener() { // from class: czit
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.b();
            }
        }, switchImageView.getContext().getString(e(false)));
        d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        boolean z = !this.a;
        this.d.a.l(z);
        this.a = z;
        c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        d();
        this.c.c(f(this.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        this.c.d(f(this.a), true != this.b ? 0 : 4);
    }
}
