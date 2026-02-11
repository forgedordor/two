package defpackage;

import android.net.Uri;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class wjv extends fcyz implements fdat {
    int a;
    final /* synthetic */ wjy b;
    final /* synthetic */ List c;
    final /* synthetic */ int d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wjv(wjy wjyVar, List list, int i, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = wjyVar;
        this.c = list;
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wjv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0147, code lost:
    
        if (r2 == r1) goto L67;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objA;
        Object objB;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            final wjy wjyVar = this.b;
            List list = this.c;
            int i2 = this.d;
            fdae fdaeVar = new fdae() { // from class: wju
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    ((ekrd) agdt.a.e().h("com/google/android/apps/messaging/navigation/targets/MediaViewerResultProcessorImpl", "onMediaViewerOpen", 22, "MediaViewerResultProcessorImpl.kt")).q("Saving flag for future possible result recovery");
                    wjyVar.l.b.d("saved_state_pending_result", true);
                    return fctx.a;
                }
            };
            this.a = 1;
            if (list.isEmpty() || i2 < 0 || i2 >= list.size()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            wkn wknVar = wjyVar.d;
            vvs vvsVar = (vvs) list.get(i2);
            dltd dltdVarB = wko.b(vvsVar);
            if ((dltdVarB instanceof dohs) && wko.c(((dohs) dltdVarB).m())) {
                fdaeVar.invoke();
                objA = wknVar.a(list, i2, this);
            } else {
                objA = null;
                if (!(dltdVarB instanceof dlto)) {
                    ((ekrd) wkn.a.g().h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentViewer", "open", 59, "DraftAttachmentViewer.kt")).t("No attachment viewer for %s", vvsVar);
                } else if (le.y(((dlto) dltdVarB).a.a())) {
                    dltd dltdVarB2 = wko.b(vvsVar);
                    if (!(dltdVarB2 instanceof dlto)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    vvr vvrVar = vvsVar instanceof vvr ? (vvr) vvsVar : null;
                    Uri uri = vvrVar != null ? vvrVar.b.c : null;
                    if (uri == null) {
                        uri = Uri.parse(((dlto) dltdVarB2).b);
                    }
                    ((ekrd) wkn.a.f().h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentViewer", "openVCardViewer", 148, "DraftAttachmentViewer.kt")).t("Navigating to VCard viewer with %s", uri);
                    afzc afzcVar = wknVar.c;
                    uri.getClass();
                    afzcVar.h(new aggd(uri));
                } else {
                    dltd dltdVarB3 = wko.b(vvsVar);
                    if (!(dltdVarB3 instanceof dlto)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    vvr vvrVar2 = vvsVar instanceof vvr ? (vvr) vvsVar : null;
                    Uri uri2 = vvrVar2 != null ? vvrVar2.b.c : null;
                    if (uri2 == null) {
                        uri2 = Uri.parse(((dlto) dltdVarB3).b);
                    }
                    Uri uri3 = uri2;
                    ((ekrd) wkn.a.f().h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentViewer", "openFileViewer", 161, "DraftAttachmentViewer.kt")).t("Navigating to File viewer with %s", uri3);
                    afzc afzcVar2 = wknVar.c;
                    uri3.getClass();
                    dlto dltoVar = (dlto) dltdVarB3;
                    String strA = dltoVar.a.a();
                    String str = dltoVar.d;
                    if (str == null) {
                        str = "";
                    }
                    afzcVar2.h(new agcu(uri3, strA, str, dltoVar.c, false));
                }
            }
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            objB = obj;
            if (!((Boolean) objB).booleanValue()) {
                ekrw ekrwVarF = wjy.a.f();
                ekrwVarF.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentUiAdapterImpl$onClick$2", "invokeSuspend", 142, "DraftAttachmentUiAdapterImpl.kt")).q("Adding attachment viewer result failed");
            }
            return fctx.a;
        }
        objA = obj;
        wkl wklVar = (wkl) objA;
        if (!(wklVar instanceof wkl)) {
            if (wklVar != null) {
                throw new fctg();
            }
            return fctx.a;
        }
        wjy wjyVar2 = this.b;
        vvp vvpVar = wklVar.a;
        this.a = 2;
        objB = wjyVar2.f.b(vvpVar, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new wjv(this.b, this.c, this.d, fcxyVar);
    }
}
