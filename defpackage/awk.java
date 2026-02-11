package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* compiled from: PG */
/* loaded from: classes.dex */
class awk extends awi {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awk(Surface surface) {
        super(new awj(new OutputConfiguration(-1, surface)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awi, defpackage.awo
    public Object b() {
        Object obj = this.a;
        lcg.a(obj instanceof awj);
        return ((awj) obj).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awo
    public String c() {
        return ((awj) this.a).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awo
    public final void d(Surface surface) {
        aky$$ExternalSyntheticApiModelOutline0.m(b()).addSurface(surface);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awo
    public final void e() {
        aky$$ExternalSyntheticApiModelOutline0.m(b()).enableSurfaceSharing();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awo
    public void f(long j) {
        ((awj) this.a).c = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awo
    public void g(String str) {
        ((awj) this.a).b = str;
    }

    public awk(Object obj) {
        super(obj);
    }
}
