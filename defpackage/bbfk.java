package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bbfk {
    private static final cqce a = cqce.g("Bugle", "AttachmentUtils");
    private final Context b;
    private final cqmp c;
    private final cqmz d;
    private final cmum e;
    private final cqxl f;
    private int g = -1;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bbfk(Context context, cqmp cqmpVar, cqmz cqmzVar, cmum cmumVar, cqxl cqxlVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        this.b = context;
        this.c = cqmpVar;
        this.d = cqmzVar;
        this.e = cmumVar;
        this.f = cqxlVar;
        this.h = fcsuVar;
        this.i = fcsuVar2;
        this.j = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int e(int i) {
        int i2 = this.g;
        if (i2 != -1) {
            return i2;
        }
        int iB = this.c.b(i);
        this.g = iB;
        return iB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean f(MessagePartCoreData messagePartCoreData) {
        if (messagePartCoreData.aX()) {
            return (((Boolean) cgwx.a.e()).booleanValue() && messagePartCoreData.bi()) ? false : true;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a(Context context, MessagePartCoreData messagePartCoreData, long j) {
        cqaz.l(context);
        cqaz.l(messagePartCoreData);
        boolean z = true;
        if (!le.f(messagePartCoreData.R()) && !le.z(messagePartCoreData.R())) {
            z = false;
        }
        cqaz.k(z);
        Uri uriT = messagePartCoreData.t();
        if (uriT == null) {
            return j;
        }
        cqwg cqwgVar = new cqwg(context);
        try {
            try {
                cqwgVar.c(uriT);
                j = cqwgVar.d(j);
            } catch (IOException e) {
                cqbd cqbdVarC = a.c();
                cqbdVarC.I("Error extracting duration from");
                cqbdVarC.I(uriT);
                cqbdVarC.s(e);
            }
            return j;
        } finally {
            cqwgVar.b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List b(MessageCoreData messageCoreData, int i, Uri uri, long j) {
        ArrayList arrayList;
        int i2;
        Iterator it;
        ArrayList arrayList2;
        if (messageCoreData.cX()) {
            if (this.f.a()) {
                cqaz.l(messageCoreData);
                arrayList2 = new ArrayList();
                for (MessagePartCoreData messagePartCoreData : messageCoreData.M()) {
                    if (messagePartCoreData.aX() && messagePartCoreData.bx()) {
                        long jE = e(i);
                        if (c(messagePartCoreData, jE, true)) {
                            messagePartCoreData.aH(jE);
                            if (!((aptx) this.j.b()).a() || messagePartCoreData.z() == null) {
                                messagePartCoreData.aE(bvdt.SUCCEEDED);
                                messagePartCoreData.aB(bxlf.d(null, this.b));
                            }
                            arrayList2.add(messagePartCoreData);
                        }
                    }
                }
            } else {
                arrayList2 = new ArrayList();
            }
            ArrayList arrayList3 = arrayList2;
            cqaz.l(messageCoreData);
            ArrayList arrayList4 = new ArrayList();
            for (MessagePartCoreData messagePartCoreData2 : messageCoreData.M()) {
                if (messagePartCoreData2.aX() && messagePartCoreData2.bj()) {
                    long jE2 = e(i);
                    Uri uriT = messagePartCoreData2.t();
                    String strR = messagePartCoreData2.R();
                    if (messagePartCoreData2.bp()) {
                        try {
                        } catch (evtj e) {
                            ((ekrd) ((ekrd) a.k().g(e)).h("com/google/android/apps/messaging/shared/datamodel/data/util/AttachmentUtils", "shouldResizeImagePart", 122, "AttachmentUtils.java")).q("Failed to get fast image sending setting for the resizing check.");
                        }
                        if (!((arls) this.h.b()).a() || ((cqtc) this.i.b()).c()) {
                            if (!((Boolean) ccze.B.e()).booleanValue() || "image/png".equals(strR) || messagePartCoreData2.bo()) {
                                if ((uriT == null ? 0L : this.d.a(uriT)) > jE2 || le.k(strR)) {
                                }
                            }
                            messagePartCoreData2.aH(jE2);
                            if (!((aptx) this.j.b()).a() || messagePartCoreData2.z() == null) {
                                messagePartCoreData2.aE(bvdt.SUCCEEDED);
                                messagePartCoreData2.aB(bxlf.d(null, this.b));
                            }
                            arrayList4.add(messagePartCoreData2);
                        }
                    }
                }
            }
            if (!arrayList4.isEmpty()) {
                arrayList3.addAll(arrayList4);
            }
            d(messageCoreData, uri, j, arrayList3);
            return arrayList3;
        }
        if (this.f.a()) {
            long jA = 2048;
            long jA2 = 0;
            long j2 = 0;
            for (MessagePartCoreData messagePartCoreData3 : messageCoreData.M()) {
                if (f(messagePartCoreData3)) {
                    String strR2 = messagePartCoreData3.R();
                    if (le.m(strR2)) {
                        j2++;
                    } else if (le.z(strR2)) {
                        jA2 += a(this.b, messagePartCoreData3, 0L);
                    } else {
                        Uri uriT2 = messagePartCoreData3.t();
                        if (uriT2 != null) {
                            jA += this.d.a(uriT2);
                        }
                    }
                }
            }
            int iB = this.e.a(i).b();
            if (jA2 != 0) {
                if (iB > jA) {
                    double millis = jA2 / TimeUnit.SECONDS.toMillis(1L);
                    long j3 = (long) (4096.0d * millis);
                    i2 = (int) (((int) ((r13 - jA) * (j3 / ((j2 * 16384) + j3)))) / millis);
                } else {
                    i2 = 0;
                }
                List listM = messageCoreData.M();
                arrayList = new ArrayList();
                Iterator it2 = listM.iterator();
                while (it2.hasNext()) {
                    MessagePartCoreData messagePartCoreData4 = (MessagePartCoreData) it2.next();
                    String strR3 = messagePartCoreData4.R();
                    if (f(messagePartCoreData4) && le.z(strR3)) {
                        Context context = this.b;
                        long jA3 = a(context, messagePartCoreData4, 0L);
                        if (jA3 == 0 || i2 < 4096) {
                            it = it2;
                            messagePartCoreData4.aE(bvdt.TOO_LARGE);
                        } else {
                            it = it2;
                            long millis2 = (long) (i2 * (jA3 / TimeUnit.SECONDS.toMillis(1L)));
                            if (c(messagePartCoreData4, millis2, false)) {
                                messagePartCoreData4.aE(bvdt.SUCCEEDED);
                                messagePartCoreData4.aH(millis2);
                                messagePartCoreData4.aB(bxlf.d(null, context));
                            }
                            it2 = it;
                        }
                        arrayList.add(messagePartCoreData4);
                        it2 = it;
                    }
                }
            }
        } else {
            arrayList = new ArrayList();
        }
        ArrayList arrayList5 = arrayList;
        d(messageCoreData, uri, j, arrayList5);
        return arrayList5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean c(MessagePartCoreData messagePartCoreData, long j, boolean z) {
        Uri uriT = messagePartCoreData.t();
        if (messagePartCoreData.bp()) {
            Uri uriT2 = messagePartCoreData.t();
            if (((Boolean) bxmw.a.e()).booleanValue() && z && uriT2 != null && this.d.a(uriT2) > ((Long) bxmw.d.e()).longValue()) {
                return true;
            }
            if (messagePartCoreData.w() != null && messagePartCoreData.p() > j) {
                return true;
            }
            if (uriT != null && this.d.a(uriT) > j) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(MessageCoreData messageCoreData, Uri uri, long j, List list) {
        boolean z;
        Iterator it = list.iterator();
        boolean z2 = false;
        boolean z3 = false;
        loop0: while (true) {
            z = z3;
            while (it.hasNext()) {
                bvdt bvdtVarH = ((MessagePartCoreData) it.next()).H();
                if (bvdtVarH.a()) {
                    if (bvdtVarH == bvdt.TOO_LARGE) {
                        break;
                    } else {
                        z3 = true;
                    }
                }
            }
            z3 = true;
        }
        Iterator it2 = messageCoreData.M().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (((MessagePartCoreData) it2.next()).w() != null) {
                z2 = true;
                break;
            }
        }
        ConversationIdType conversationIdTypeA = messageCoreData.A();
        if (!((Boolean) cgwx.a.e()).booleanValue() || messageCoreData.R() == null) {
            messageCoreData.ce(conversationIdTypeA, uri, j);
        }
        if (!z3) {
            if (z2) {
                messageCoreData.bj(j);
            }
        } else if (z) {
            messageCoreData.bm(j);
        } else {
            messageCoreData.bc(j);
        }
    }
}
