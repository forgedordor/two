package defpackage;

import android.net.Uri;
import com.google.android.rcs.client.messaging.data.AutoValue_ContentType;
import com.google.android.rcs.client.messaging.data.ContentType;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amxa extends cayv {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/message/content/download/ReflectionAttachmentCompletedHandler");
    private static final cohg b = new cohf("ReflectionAttachmentCompletedHandler::processPendingWorkItemAsync");
    private final fdjx c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amxa(fdjx fdjxVar, fcsu fcsuVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        this.c = fdjxVar;
        this.d = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return b.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = amxd.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        amxd amxdVar = (amxd) evuhVar;
        amxdVar.getClass();
        return auvw.c(this.c, fcyi.a, fdjz.a, new amwz(this, amxdVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ab, code lost:
    
        if (r4.b(r11, (android.net.Uri) r2, r12) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(amxd amxdVar, fcxy fcxyVar) {
        amwy amwyVar;
        ContentType contentTypeG;
        Object objA;
        if (fcxyVar instanceof amwy) {
            amwyVar = (amwy) fcxyVar;
            int i = amwyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                amwyVar.c = i - Integer.MIN_VALUE;
            } else {
                amwyVar = new amwy(this, fcxyVar);
            }
        }
        Object obj = amwyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = amwyVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                efil efilVarD = ContentType.d();
                aubx aubxVar = amxdVar.f;
                if (aubxVar == null) {
                    aubxVar = aubx.a;
                }
                efilVarD.f(aubxVar.c);
                aubx aubxVar2 = amxdVar.f;
                if (aubxVar2 == null) {
                    aubxVar2 = aubx.a;
                }
                efilVarD.e(aubxVar2.d);
                contentTypeG = efilVarD.g();
                amwr amwrVar = (amwr) this.d.b();
                String strF = contentTypeG.f();
                String str = amxdVar.g;
                str.getClass();
                Uri uri = Uri.parse(str);
                String str2 = amxdVar.d;
                str2.getClass();
                amwyVar.d = amxdVar;
                amwyVar.e = (AutoValue_ContentType) contentTypeG;
                amwyVar.c = 1;
                objA = amwrVar.a(strF, uri, str2, amwyVar);
                if (objA == fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                return cbcw.i();
            }
            AutoValue_ContentType autoValue_ContentType = amwyVar.e;
            amxd amxdVar2 = amwyVar.d;
            fctl.b(obj);
            contentTypeG = autoValue_ContentType;
            amxdVar = amxdVar2;
            objA = obj;
            amwr amwrVar2 = (amwr) this.d.b();
            String str3 = amxdVar.j;
            str3.getClass();
            String string = contentTypeG.toString();
            amwyVar.d = null;
            amwyVar.e = null;
            amwyVar.c = 2;
        } catch (Exception e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleRcs");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/api/messaging/message/content/download/ReflectionAttachmentCompletedHandler", "processInternal", 66, "ReflectionAttachmentCompletedHandler.kt")).q("Persist the file to bugle DB failed.");
            return cbcw.k();
        }
    }
}
