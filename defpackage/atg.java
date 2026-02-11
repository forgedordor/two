package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
final class atg {
    public final amb a;
    public final lvy b;
    public final lvy c;
    public final boolean d;
    public final Executor e;
    public boolean f;
    public final int g;
    kog h;
    boolean i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public atg(amb ambVar, final auy auyVar, Executor executor) {
        boolean z;
        this.a = ambVar;
        this.e = executor;
        auyVar.getClass();
        boolean zA = axb.a(new awx() { // from class: ate
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.awx
            public final Object a(CameraCharacteristics.Key key) {
                return auyVar.c(key);
            }
        });
        this.d = zA;
        if (!auyVar.d() || Build.VERSION.SDK_INT < 35) {
            z = false;
        } else {
            Integer num = null;
            if (auyVar.d() && Build.VERSION.SDK_INT >= 35) {
                num = (Integer) auyVar.c(CameraCharacteristics.FLASH_TORCH_STRENGTH_MAX_LEVEL);
            }
            if (num != null) {
                z = true;
                if (num.intValue() <= 1) {
                }
            }
        }
        int iA = (zA && z) ? auyVar.a() : 0;
        this.g = iA;
        this.b = new lvy(0);
        this.c = new lvy(Integer.valueOf(iA));
        ambVar.n(new ama() { // from class: atf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ama
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                atg atgVar = this.a;
                if (atgVar.h != null) {
                    Integer num2 = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
                    if ((num2 != null && num2.intValue() == 2) == atgVar.i) {
                        atgVar.h.b(null);
                        atgVar.h = null;
                    }
                }
                return false;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(lvy lvyVar, Object obj) {
        if (box.d()) {
            lvyVar.m(obj);
        } else {
            lvyVar.j(obj);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void a(kog kogVar, int i) {
        if (!this.d) {
            if (kogVar != null) {
                kogVar.c(new IllegalStateException("No flash unit"));
                return;
            }
            return;
        }
        if (!this.f) {
            b(0);
            if (kogVar != null) {
                kogVar.c(new ayw("Camera is not active."));
                return;
            }
            return;
        }
        amb ambVar = this.a;
        boolean z = ambVar.k;
        this.i = i != 0;
        ambVar.v(i);
        b(i);
        kog kogVar2 = this.h;
        if (kogVar2 != null) {
            kogVar2.c(new ayw("There is a new enableTorch being set"));
        }
        this.h = kogVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        c(this.b, Integer.valueOf(i != 1 ? 0 : 1));
    }
}
