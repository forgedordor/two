package defpackage;

import com.google.android.apps.messaging.ui.mediaviewer.data.MediaViewerItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wkn {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentViewer");
    public static final dltb b = dltb.a;
    public final afzc c;
    public final doht d;
    private final vth e;
    private final aqhi f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wkn(afzc afzcVar, doht dohtVar, vuc vucVar, vth vthVar, aqhi aqhiVar) {
        afzcVar.getClass();
        vucVar.getClass();
        vthVar.getClass();
        this.c = afzcVar;
        this.d = dohtVar;
        this.e = vthVar;
        this.f = aqhiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final wkl b(aggc aggcVar, vvl vvlVar) {
        doig doigVarA = dohx.a(aggcVar.a);
        if (doigVarA == null) {
            return null;
        }
        if (vvlVar == null) {
            vvlVar = vuc.a();
        }
        return new wkl(new vvo(vvlVar, doigVarA, aggcVar.b, null, b));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, int i, fcxy fcxyVar) throws Throwable {
        wkm wkmVar;
        if (fcxyVar instanceof wkm) {
            wkmVar = (wkm) fcxyVar;
            int i2 = wkmVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wkmVar.c = i2 - Integer.MIN_VALUE;
            } else {
                wkmVar = new wkm(this, fcxyVar);
            }
        }
        Object objF = wkmVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = wkmVar.c;
        if (i3 == 0) {
            fctl.b(objF);
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MediaViewerItem mediaViewerItemA = wko.a((vvs) it.next(), this.d);
                if (mediaViewerItemA != null) {
                    arrayList.add(mediaViewerItemA);
                }
            }
            MediaViewerItem mediaViewerItemA2 = wko.a((vvs) list.get(i), this.d);
            if (mediaViewerItemA2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            int iIndexOf = arrayList.indexOf(mediaViewerItemA2);
            if (iIndexOf < 0) {
                throw new IllegalStateException("Check failed.");
            }
            ((ekrd) a.f().h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentViewer", "openMediaViewer", 94, "DraftAttachmentViewer.kt")).B("Navigating to MediaViewer with %s starting at index %d", arrayList, iIndexOf);
            afzc afzcVar = this.c;
            agdn agdnVar = new agdn(6, null, null, null, arrayList, new Integer(iIndexOf), 0L, false, 1984);
            wkmVar.c = 1;
            objF = afzcVar.f(agdnVar, wkmVar);
            if (objF == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
        }
        aggc aggcVar = (aggc) objF;
        ((ekrd) a.f().h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentViewer", "openMediaViewer", 104, "DraftAttachmentViewer.kt")).t("Draft MediaViewer result: %s", aggcVar);
        if (aggcVar == null) {
            return null;
        }
        vth vthVar = this.e;
        aqhi aqhiVar = this.f;
        dltb dltbVar = b;
        doig doigVarA = aqhiVar.a() ? dohx.a(aggcVar.a) : null;
        return b(aggcVar, vthVar.j(dltbVar, doigVarA != null ? doigVarA.b : null));
    }
}
