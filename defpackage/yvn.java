package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class yvn extends fcyz implements fdat {
    int a;
    final /* synthetic */ yvq b;
    final /* synthetic */ Uri c;
    final /* synthetic */ String d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yvn(yvq yvqVar, Uri uri, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = yvqVar;
        this.c = uri;
        this.d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((yvn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        aggc aggcVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            aggcVar = (aggc) obj;
            ekrw ekrwVarH = yvq.a.h();
            ekrwVarH.X(eksq.a, "BugleImage");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/image/ImageBubbleUiAdapter$openLegacyMediaViewer$1", "invokeSuspend", 596, "ImageBubbleUiAdapter.kt")).t("Image bubble MediaViewer result: %s", aggcVar);
            if (aggcVar != null) {
                yvq yvqVar = this.b;
                dltb dltbVar = yvq.b;
                doig doigVarA = yvqVar.s.a() ? dohx.a(aggcVar.a) : null;
                yvqVar.b(aggcVar, yvqVar.r.j(dltbVar, doigVarA != null ? doigVarA.b : null));
            }
        } else {
            yvq yvqVar2 = this.b;
            Uri uriA = bace.a(yvqVar2.c, ajwb.a(yvqVar2.f.d()));
            if (uriA != null) {
                afzc afzcVar = yvqVar2.i;
                agdn agdnVar = new agdn(2, this.c, this.d, uriA, 16);
                this.a = 1;
                obj = afzcVar.f(agdnVar, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
                aggcVar = (aggc) obj;
                ekrw ekrwVarH2 = yvq.a.h();
                ekrwVarH2.X(eksq.a, "BugleImage");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/conversation2/messagelist/message/bubble/image/ImageBubbleUiAdapter$openLegacyMediaViewer$1", "invokeSuspend", 596, "ImageBubbleUiAdapter.kt")).t("Image bubble MediaViewer result: %s", aggcVar);
                if (aggcVar != null) {
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new yvn(this.b, this.c, this.d, fcxyVar);
    }
}
