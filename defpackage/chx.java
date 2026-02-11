package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class chx extends chu {
    public lvj C;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chx(Context context) {
        super(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ea A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00eb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.chu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ayv c() {
        bdt bdtVar;
        if (this.C == null) {
            Log.d("CamLifecycleController", "Lifecycle is not set.");
            return null;
        }
        if (this.n == null) {
            Log.d("CamLifecycleController", "CameraProvider is not ready.");
            return null;
        }
        if (!super.s()) {
            bbs.a("CameraController", "Camera not initialized.");
        } else {
            if (this.p != null && this.o != null) {
                List list = bds.a;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                bds.a(this.c, arrayList);
                if (t()) {
                    bds.a(this.d, arrayList);
                } else {
                    this.n.c(this.d);
                }
                box.b();
                if (super.v(2)) {
                    bds.a(this.g, arrayList);
                } else {
                    this.n.c(this.g);
                }
                if (w()) {
                    bds.a(this.h, arrayList);
                } else {
                    this.n.c(this.h);
                }
                bdu bduVar = this.o;
                Iterator it = this.x.iterator();
                while (it.hasNext()) {
                    arrayList2.add((ayy) it.next());
                }
                lcg.b(!arrayList.isEmpty(), "UseCase must not be empty.");
                Iterator it2 = arrayList2.iterator();
                int i = 0;
                while (it2.hasNext()) {
                    int i2 = ((ayy) it2.next()).a;
                    bul.b(bds.a, i2);
                    int i3 = i & i2;
                    if (i3 > 0) {
                        throw new IllegalArgumentException(String.format(Locale.US, "More than one effects has targets %s.", bul.a(i3)));
                    }
                    i |= i2;
                }
                bdtVar = new bdt(bduVar, arrayList, arrayList2);
                if (bdtVar != null) {
                    return null;
                }
                try {
                    return this.n.a(this.C, this.a, bdtVar);
                } catch (IllegalArgumentException e) {
                    throw new IllegalStateException("The selected camera does not support the enabled use cases. Please disable use case and/or select a different camera. e.g. #setVideoCaptureEnabled(false)", e);
                }
            }
            bbs.a("CameraController", "PreviewView not attached to CameraController.");
        }
        bdtVar = null;
        if (bdtVar != null) {
        }
    }
}
