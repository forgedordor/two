package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.rcs.client.messaging.data.AutoValue_ContentType;
import com.google.android.rcs.client.messaging.data.ContentType;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amxh extends cayv {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/message/content/download/ReflectionAttachmentPersistentHandler");
    private static final cohg b = new cohf("ReflectionAttachmentPersistentHandler::processPendingWorkItemAsync");
    private final fdjx c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amxh(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.c = fdjxVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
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
        return auvw.c(this.c, fcyi.a, fdjz.a, new amxg(this, amxdVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f4, code lost:
    
        if (r11.c(r10, (android.net.Uri) r13) != r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(amxd amxdVar, coqg coqgVar, MessageIdType messageIdType, fcxy fcxyVar) throws Throwable {
        amxe amxeVar;
        amxd amxdVar2;
        ContentType contentType;
        amxd amxdVar3;
        if (fcxyVar instanceof amxe) {
            amxeVar = (amxe) fcxyVar;
            int i = amxeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                amxeVar.c = i - Integer.MIN_VALUE;
            } else {
                amxeVar = new amxe(this, fcxyVar);
            }
        }
        Object objA = amxeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = amxeVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objA);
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
                ContentType contentTypeG = efilVarD.g();
                efhj efhjVar = new efhj();
                efhjVar.c(contentTypeG);
                efhjVar.e(amxdVar.l);
                efhjVar.g(amxdVar.n);
                efhjVar.f(amxdVar.m);
                evvp evvpVar = amxdVar.h;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                evvpVar.getClass();
                efhjVar.h(evxd.d(evvpVar));
                eiju eijuVarA = ((amya) this.d.b()).a(messageIdType, efhjVar.i(), coqgVar);
                amxeVar.d = amxdVar;
                amxeVar.e = (AutoValue_ContentType) contentTypeG;
                amxeVar.c = 1;
                Object objC = fdxs.c(eijuVarA, amxeVar);
                if (objC != fcylVar) {
                    amxdVar2 = amxdVar;
                    contentType = contentTypeG;
                    objA = objC;
                }
                return fcylVar;
            }
            if (i2 == 1) {
                contentType = amxeVar.e;
                amxdVar2 = amxeVar.d;
                fctl.b(objA);
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objA);
                    return fctx.a;
                }
                amxdVar3 = amxeVar.d;
                fctl.b(objA);
                amwr amwrVar = (amwr) this.f.b();
                String str = amxdVar3.j;
                str.getClass();
                amxeVar.d = null;
                amxeVar.c = 3;
            }
            amwr amwrVar2 = (amwr) this.f.b();
            String strF = contentType.f();
            String str2 = amxdVar2.n;
            str2.getClass();
            Uri uri = Uri.parse(str2);
            String str3 = amxdVar2.l;
            str3.getClass();
            amxeVar.d = amxdVar2;
            amxeVar.e = null;
            amxeVar.c = 2;
            objA = amwrVar2.a(strF, uri, str3, amxeVar);
            if (objA != fcylVar) {
                amxdVar3 = amxdVar2;
                amwr amwrVar3 = (amwr) this.f.b();
                String str4 = amxdVar3.j;
                str4.getClass();
                amxeVar.d = null;
                amxeVar.c = 3;
            }
            return fcylVar;
        } catch (Exception e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleRcs");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/api/messaging/message/content/download/ReflectionAttachmentPersistentHandler", "downloadThumbnail", 130, "ReflectionAttachmentPersistentHandler.kt")).q("Download thumbnail file failed.");
            throw new IllegalStateException("Thumbnail download failed.", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0114, code lost:
    
        if (r14 != r1) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(amxd amxdVar, fcxy fcxyVar) {
        amxf amxfVar;
        coqg coqgVar;
        MessageIdType messageIdTypeB;
        amxd amxdVar2;
        MessageIdType messageIdType;
        Exception e;
        aubx aubxVar;
        aubx aubxVar2;
        evvp evvpVar;
        if (fcxyVar instanceof amxf) {
            amxfVar = (amxf) fcxyVar;
            int i = amxfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                amxfVar.c = i - Integer.MIN_VALUE;
            } else {
                amxfVar = new amxf(this, fcxyVar);
            }
        }
        Object objC = amxfVar.a;
        Object obj = fcyl.a;
        int i2 = amxfVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                coqf coqfVar = (coqf) coqg.a.createBuilder();
                String str = amxdVar.c;
                if (str == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                coqfVar.copyOnWrite();
                ((coqg) coqfVar.instance).b = str;
                evsn evsnVarBuild = coqfVar.build();
                evsnVarBuild.getClass();
                coqgVar = (coqg) evsnVarBuild;
                messageIdTypeB = bary.b(amxdVar.i);
                if (amxdVar.k) {
                    try {
                        amxfVar.d = amxdVar;
                        amxfVar.e = coqgVar;
                        amxfVar.f = messageIdTypeB;
                        amxfVar.c = 1;
                        if (k(amxdVar, coqgVar, messageIdTypeB, amxfVar) != obj) {
                        }
                    } catch (Exception e2) {
                        amxdVar2 = amxdVar;
                        messageIdType = messageIdTypeB;
                        e = e2;
                    }
                    return obj;
                }
                efhj efhjVar = new efhj();
                efil efilVarD = ContentType.d();
                aubxVar = amxdVar.f;
                if (aubxVar == null) {
                }
                efilVarD.f(aubxVar.c);
                aubxVar2 = amxdVar.f;
                if (aubxVar2 == null) {
                }
                efilVarD.e(aubxVar2.d);
                efilVarD.h(ekoj.a);
                efhjVar.c(efilVarD.g());
                efhjVar.e(amxdVar.d);
                efhjVar.g(amxdVar.g);
                efhjVar.f(amxdVar.e);
                evvpVar = amxdVar.h;
                if (evvpVar == null) {
                }
                evvpVar.getClass();
                efhjVar.h(evxd.d(evvpVar));
                eiju eijuVarA = ((amya) this.d.b()).a(messageIdTypeB, efhjVar.i(), coqgVar);
                amxfVar.d = amxdVar;
                amxfVar.e = null;
                amxfVar.f = null;
                amxfVar.c = 2;
                objC = fdxs.c(eijuVarA, amxfVar);
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    amxdVar = amxfVar.d;
                    fctl.b(objC);
                    return cbcw.j(ekgb.r(cbcu.f("reflection_attachment_completed_handler_module", amxdVar)));
                }
                messageIdType = amxfVar.f;
                coqgVar = amxfVar.e;
                amxdVar2 = amxfVar.d;
                try {
                    fctl.b(objC);
                } catch (Exception e3) {
                    e = e3;
                }
                messageIdTypeB = messageIdType;
                amxdVar = amxdVar2;
                efhj efhjVar2 = new efhj();
                efil efilVarD2 = ContentType.d();
                aubxVar = amxdVar.f;
                if (aubxVar == null) {
                    aubxVar = aubx.a;
                }
                efilVarD2.f(aubxVar.c);
                aubxVar2 = amxdVar.f;
                if (aubxVar2 == null) {
                    aubxVar2 = aubx.a;
                }
                efilVarD2.e(aubxVar2.d);
                efilVarD2.h(ekoj.a);
                efhjVar2.c(efilVarD2.g());
                efhjVar2.e(amxdVar.d);
                efhjVar2.g(amxdVar.g);
                efhjVar2.f(amxdVar.e);
                evvpVar = amxdVar.h;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                evvpVar.getClass();
                efhjVar2.h(evxd.d(evvpVar));
                eiju eijuVarA2 = ((amya) this.d.b()).a(messageIdTypeB, efhjVar2.i(), coqgVar);
                amxfVar.d = amxdVar;
                amxfVar.e = null;
                amxfVar.f = null;
                amxfVar.c = 2;
                objC = fdxs.c(eijuVarA2, amxfVar);
            }
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleRcs");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/api/messaging/message/content/download/ReflectionAttachmentPersistentHandler", "processInternal", 68, "ReflectionAttachmentPersistentHandler.kt")).q("Download thumbnail file failed.");
            messageIdTypeB = messageIdType;
            amxdVar = amxdVar2;
            efhj efhjVar22 = new efhj();
            efil efilVarD22 = ContentType.d();
            aubxVar = amxdVar.f;
            if (aubxVar == null) {
            }
            efilVarD22.f(aubxVar.c);
            aubxVar2 = amxdVar.f;
            if (aubxVar2 == null) {
            }
            efilVarD22.e(aubxVar2.d);
            efilVarD22.h(ekoj.a);
            efhjVar22.c(efilVarD22.g());
            efhjVar22.e(amxdVar.d);
            efhjVar22.g(amxdVar.g);
            efhjVar22.f(amxdVar.e);
            evvpVar = amxdVar.h;
            if (evvpVar == null) {
            }
            evvpVar.getClass();
            efhjVar22.h(evxd.d(evvpVar));
            eiju eijuVarA22 = ((amya) this.d.b()).a(messageIdTypeB, efhjVar22.i(), coqgVar);
            amxfVar.d = amxdVar;
            amxfVar.e = null;
            amxfVar.f = null;
            amxfVar.c = 2;
            objC = fdxs.c(eijuVarA22, amxfVar);
        } catch (Exception e4) {
            ekrw ekrwVarJ2 = a.j();
            ekrwVarJ2.X(eksq.a, "BugleRcs");
            ((ekrd) ((ekrd) ekrwVarJ2).g(e4).h("com/google/android/apps/messaging/shared/api/messaging/message/content/download/ReflectionAttachmentPersistentHandler", "processInternal", 92, "ReflectionAttachmentPersistentHandler.kt")).q("Download attachment file failed.");
            return cbcw.k();
        }
    }
}
