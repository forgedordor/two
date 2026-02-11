package defpackage;

import android.content.Context;
import android.media.MediaCodecInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class obq implements oav {
    public final Context a;
    public final oew b;
    public final oam c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public obq(obm obmVar) {
        this.a = obmVar.a;
        this.b = obmVar.c;
        this.c = obmVar.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ocp a(mau mauVar, String str) {
        return ocp.b(new IllegalArgumentException(str), 4003, new oco(mauVar.toString(), mbw.l(mauVar.o), false, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ocp b(mau mauVar, boolean z) {
        String strConcat;
        if (z) {
            mag magVar = mauVar.E;
            strConcat = mag.i(magVar) ? "No MIME type is supported by both encoder and muxer. Requested HDR colorInfo: ".concat(String.valueOf(String.valueOf(magVar))) : "No MIME type is supported by both encoder and muxer.";
        }
        return ocp.b(new IllegalArgumentException(strConcat), 4003, new oco(mauVar.toString(), z, false, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ekgb c(List list, obn obnVar) {
        ArrayList arrayList = new ArrayList(list.size());
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < list.size(); i2++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) list.get(i2);
            int iA = obnVar.a(mediaCodecInfo);
            if (iA != Integer.MAX_VALUE) {
                if (iA < i) {
                    arrayList.clear();
                    arrayList.add(mediaCodecInfo);
                    i = iA;
                } else if (iA == i) {
                    arrayList.add(mediaCodecInfo);
                }
            }
        }
        return ekgb.n(arrayList);
    }
}
