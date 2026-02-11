package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* compiled from: PG */
/* loaded from: classes.dex */
class awm extends awk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awm(Surface surface) {
        super(new awl(new OutputConfiguration(-1, surface)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awk, defpackage.awi, defpackage.awo
    public Object b() {
        Object obj = this.a;
        lcg.a(obj instanceof awl);
        return ((awl) obj).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awk, defpackage.awo
    public String c() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awk, defpackage.awo
    public void f(long j) {
        ((awl) this.a).b = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awk, defpackage.awo
    public final void g(String str) {
        aky$$ExternalSyntheticApiModelOutline0.m(b()).setPhysicalCameraId(str);
    }

    public awm(Object obj) {
        super(obj);
    }
}
