package defpackage;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class oci extends och {
    private final oau n;
    private final int o;
    private final List p;
    private final LogSessionId q;
    private int r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public oci(oau oauVar, int i, oes oesVar, oak oakVar, LogSessionId logSessionId) {
        super(2, oesVar, oakVar);
        this.n = oauVar;
        this.o = i;
        this.q = logSessionId;
        this.p = new ArrayList();
        this.r = -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.mth, defpackage.mtk
    public final String R() {
        return "ExoAssetLoaderVideoRenderer";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008b, code lost:
    
        if (android.os.Build.MODEL.startsWith("SM-F936") != false) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    @Override // defpackage.och
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void W(mau mauVar) throws NumberFormatException, ocp {
        String str;
        mee.g(this.k);
        mag magVar = mauVar.E;
        boolean z = mag.i(magVar) && this.o == 1;
        oau oauVar = this.n;
        Surface surfaceB = ((odt) this.k).a.b();
        mee.f(surfaceB);
        LogSessionId logSessionId = this.q;
        if (mag.i(magVar)) {
            if (z) {
                if (Build.VERSION.SDK_INT >= 31) {
                    mee.f(magVar);
                    if (!Build.MANUFACTURER.equals("Google") || !Build.ID.startsWith("TP1A")) {
                        int i = magVar.e;
                        if (i != 7) {
                            if (Build.VERSION.SDK_INT < 34) {
                                if (i == 6) {
                                }
                            }
                        } else if (!Build.MODEL.startsWith("SM-F936") && !Build.MODEL.startsWith("SM-F916") && !Build.MODEL.startsWith("SM-F721") && !Build.MODEL.equals("SM-X900")) {
                            i = 7;
                            if (Build.VERSION.SDK_INT < 34) {
                            }
                        }
                    }
                }
                throw obg.b(mauVar, "Tone-mapping HDR is not supported on this device.");
            }
            if (Build.VERSION.SDK_INT < 29) {
                throw obg.b(mauVar, "Decoding HDR is not supported on this device.");
            }
        }
        if (Build.VERSION.SDK_INT < 31 && mauVar.v >= 7680 && mauVar.w >= 4320 && (str = mauVar.o) != null && str.equals("video/hevc") && (Build.MODEL.equals("SM-F711U1") || Build.MODEL.equals("SM-F926U1"))) {
            throw obg.b(mauVar, "Decoding 8k is not supported on this device.");
        }
        if (Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse")) {
            mat matVar = new mat(mauVar);
            matVar.x = -1.0f;
            mauVar = new mau(matVar);
        }
        mau mauVar2 = mauVar;
        oas oasVar = (oas) oauVar;
        oau oauVar2 = oasVar.a;
        MediaFormat mediaFormatB = mfi.b(mauVar2);
        if (Build.VERSION.SDK_INT >= 29 && ((obg) oauVar2).a.getApplicationInfo().targetSdkVersion >= 29) {
            mediaFormatB.setInteger("allow-frame-drop", 0);
        }
        if (Build.VERSION.SDK_INT >= 31 && z) {
            mediaFormatB.setInteger("color-transfer-request", 3);
        }
        int i2 = ncy.a;
        Pair pairA = mek.a(mauVar2);
        if (pairA != null) {
            mfi.d(mediaFormatB, "profile", ((Integer) pairA.first).intValue());
            mfi.d(mediaFormatB, "level", ((Integer) pairA.second).intValue());
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormatB.setInteger(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.IMPORTANCE, Math.max(0, 2000));
        }
        obe obeVarA = ((obg) oauVar2).a(mediaFormatB, mauVar2, surfaceB, mauVar2.v * mauVar2.w >= 2073600 && (ejuf.e(Build.MODEL, "vivo 1906") || ejuf.e(Build.MODEL, "redmi 7a") || ejuf.e(Build.MODEL, "redmi 8")), logSessionId);
        oasVar.c = obeVarA.c();
        this.l = obeVarA;
        this.r = ((obe) this.l).d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.och
    protected final boolean X() throws ocp {
        if (this.l.g()) {
            this.k.f();
            this.m = true;
            return false;
        }
        MediaCodec.BufferInfo bufferInfoA = this.l.a();
        if (bufferInfoA != null) {
            long j = bufferInfoA.presentationTimeUs - this.j;
            if (j >= 0) {
                long j2 = bufferInfoA.presentationTimeUs;
                List list = this.p;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    if (((Long) list.get(i)).longValue() == j2) {
                        list.remove(i);
                    }
                }
                if (((odt) this.k).a.a() != this.r && ((odt) this.k).a.j()) {
                    ((obe) this.l).l(true, j);
                    return true;
                }
            }
            this.l.i();
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.och
    protected final boolean Y(mix mixVar) {
        if (mixVar.eS()) {
            return false;
        }
        mee.f(mixVar.d);
        if (this.l != null) {
            return false;
        }
        mixVar.f -= this.j;
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.och
    protected final mau Z(mau mauVar) {
        if (this.o != 3 || !mag.i(mauVar.E)) {
            return mauVar;
        }
        mat matVar = new mat(mauVar);
        matVar.C = mag.a;
        return new mau(matVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.och
    protected final mau aa(mau mauVar) {
        mag magVarC = oeu.c(oeu.d(mauVar.E), this.o == 1);
        mat matVar = new mat(mauVar);
        matVar.C = magVarC;
        return new mau(matVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.och
    protected final void ab(mix mixVar) {
        long j = mixVar.f;
        if (j < this.f) {
            this.p.add(Long.valueOf(j));
        }
    }
}
