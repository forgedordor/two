package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
final /* synthetic */ class dnab extends fdbo implements fdap {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnab(Object obj) {
        super(1, obj, dnau.class, "handleMediaClick", "handleMediaClick(Lcom/google/android/libraries/compose/media/local/LocalMedia$Visual;)V", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    @Override // defpackage.fdap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        dojv dojvVar = (dojv) obj;
        dojvVar.getClass();
        dnau dnauVar = (dnau) this.g;
        ekrg ekrgVar = dnau.a;
        Iterable iterable = (Iterable) dnauVar.aY().c();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (dlth.a((dlti) it.next(), dojvVar)) {
                    ((dnhl) dnauVar.bG().invoke()).b.e(dojvVar);
                    break;
                }
            }
            if (dojvVar.h() > 0 || dojvVar.j() <= 0) {
                fdil.d(dnauVar.aX(), null, null, new dnad(dnauVar, dojvVar, null), 3);
            } else {
                dnauVar.bc(dojvVar);
            }
        } else if (dojvVar.h() > 0) {
            fdil.d(dnauVar.aX(), null, null, new dnad(dnauVar, dojvVar, null), 3);
        }
        return fctx.a;
    }
}
