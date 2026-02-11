package defpackage;

import java.io.Closeable;
import java.security.InvalidParameterException;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class daqq extends fcyz implements fdat {
    int a;
    final /* synthetic */ daqz b;
    final /* synthetic */ ctay c;
    final /* synthetic */ String d;
    Object e;
    Object f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public daqq(fcxy fcxyVar, daqz daqzVar, ctay ctayVar, String str) {
        super(2, fcxyVar);
        this.b = daqzVar;
        this.c = ctayVar;
        this.d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((daqq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0113 A[Catch: all -> 0x0018, TryCatch #4 {all -> 0x0018, blocks: (B:5:0x0013, B:29:0x015b, B:21:0x0071, B:24:0x00a1, B:26:0x00d0, B:28:0x0113, B:14:0x002d, B:15:0x0039), top: B:39:0x0009 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Closeable closeableH;
        Object obj2;
        Exception e;
        Object obj3;
        InvalidParameterException e2;
        daqz daqzVar;
        fcyl fcylVar = fcyl.a;
        try {
            if (this.a != 0) {
                obj3 = this.f;
                obj2 = this.e;
                closeableH = (Closeable) this.g;
                try {
                    fctl.b(obj);
                } catch (fdmx unused) {
                    ((ctbi) obj3).b(8);
                    eksl ekslVar = (eksl) daqz.a.j();
                    ekslVar.X(cqnc.S, "LoadPagedConversationHandler");
                    ekslVar.t("#loadConversationsOnRequest timed out after %s ms", ((Long) ctan.a.e()).toString());
                    daqzVar = this.b;
                    auvw.k(daqzVar.e, null, null, new daqt(daqzVar, null), 3);
                    if (((ctan) daqzVar.g.b()).a().booleanValue()) {
                    }
                    ctbg ctbgVarA = ((ctbi) obj2).a();
                    fczl.a(closeableH, null);
                    return ctbgVarA;
                } catch (InvalidParameterException e3) {
                    e2 = e3;
                    ((ctbi) obj3).b(9);
                    eksl ekslVar2 = (eksl) daqz.a.j();
                    ekslVar2.X(cqnc.S, "LoadPagedConversationHandler");
                    ((eksl) ekslVar2.g(e2)).q("#loadConversationsOnRequest Request did not contain the expected data");
                    daqz daqzVar2 = this.b;
                    auvw.k(daqzVar2.e, null, null, new daqu(daqzVar2, null), 3);
                    ctbg ctbgVarA2 = ((ctbi) obj2).a();
                    fczl.a(closeableH, null);
                    return ctbgVarA2;
                } catch (Exception e4) {
                    e = e4;
                    ((ctbi) obj3).b(6);
                    eksl ekslVar3 = (eksl) daqz.a.j();
                    ekslVar3.X(cqnc.S, "LoadPagedConversationHandler");
                    ((eksl) ekslVar3.g(e)).q("#loadConversationsOnRequest Request threw an unexpected error");
                    daqz daqzVar3 = this.b;
                    auvw.k(daqzVar3.e, null, null, new daqv(daqzVar3, null), 3);
                    ctbg ctbgVarA22 = ((ctbi) obj2).a();
                    fczl.a(closeableH, null);
                    return ctbgVarA22;
                }
            } else {
                fctl.b(obj);
                closeableH = eiiy.h("LoadPagedConversationHandlerImpl#loadConversationsWithTimeout");
                ctbi ctbiVarA = ctbh.a((ctbe) ctbg.a.createBuilder());
                try {
                    daqz daqzVar4 = this.b;
                    auvw.k(daqzVar4.e, null, null, new daqr(daqzVar4, null), 3);
                    Object objE = ctan.a.e();
                    objE.getClass();
                    long jLongValue = ((Number) objE).longValue();
                    daqs daqsVar = new daqs(ctbiVarA, daqzVar4, this.c, null);
                    this.g = closeableH;
                    this.e = ctbiVarA;
                    this.f = ctbiVarA;
                    this.a = 1;
                    if (fdna.a(jLongValue, daqsVar, this) == fcylVar) {
                        return fcylVar;
                    }
                    obj2 = ctbiVarA;
                } catch (fdmx unused2) {
                    obj3 = ctbiVarA;
                    obj2 = obj3;
                    ((ctbi) obj3).b(8);
                    eksl ekslVar4 = (eksl) daqz.a.j();
                    ekslVar4.X(cqnc.S, "LoadPagedConversationHandler");
                    ekslVar4.t("#loadConversationsOnRequest timed out after %s ms", ((Long) ctan.a.e()).toString());
                    daqzVar = this.b;
                    auvw.k(daqzVar.e, null, null, new daqt(daqzVar, null), 3);
                    if (((ctan) daqzVar.g.b()).a().booleanValue()) {
                        darc darcVar = (darc) daqzVar.f.b();
                        daqm daqmVar = (daqm) daqn.a.createBuilder();
                        daqmVar.getClass();
                        String str = this.d;
                        daqmVar.copyOnWrite();
                        ((daqn) daqmVar.instance).c = str;
                        ctay ctayVar = this.c;
                        daqmVar.copyOnWrite();
                        daqn daqnVar = (daqn) daqmVar.instance;
                        daqnVar.d = ctayVar;
                        daqnVar.b = 1 | daqnVar.b;
                        evsn evsnVarBuild = daqmVar.build();
                        evsnVarBuild.getClass();
                        ((cazj) darcVar.a.b()).g(cbcu.f("load_paged_conversation_timeout_fallback", (daqn) evsnVarBuild));
                    }
                    ctbg ctbgVarA222 = ((ctbi) obj2).a();
                    fczl.a(closeableH, null);
                    return ctbgVarA222;
                } catch (InvalidParameterException e5) {
                    obj2 = ctbiVarA;
                    e2 = e5;
                    obj3 = obj2;
                    ((ctbi) obj3).b(9);
                    eksl ekslVar22 = (eksl) daqz.a.j();
                    ekslVar22.X(cqnc.S, "LoadPagedConversationHandler");
                    ((eksl) ekslVar22.g(e2)).q("#loadConversationsOnRequest Request did not contain the expected data");
                    daqz daqzVar22 = this.b;
                    auvw.k(daqzVar22.e, null, null, new daqu(daqzVar22, null), 3);
                    ctbg ctbgVarA2222 = ((ctbi) obj2).a();
                    fczl.a(closeableH, null);
                    return ctbgVarA2222;
                } catch (Exception e6) {
                    obj2 = ctbiVarA;
                    e = e6;
                    obj3 = obj2;
                    ((ctbi) obj3).b(6);
                    eksl ekslVar32 = (eksl) daqz.a.j();
                    ekslVar32.X(cqnc.S, "LoadPagedConversationHandler");
                    ((eksl) ekslVar32.g(e)).q("#loadConversationsOnRequest Request threw an unexpected error");
                    daqz daqzVar32 = this.b;
                    auvw.k(daqzVar32.e, null, null, new daqv(daqzVar32, null), 3);
                    ctbg ctbgVarA22222 = ((ctbi) obj2).a();
                    fczl.a(closeableH, null);
                    return ctbgVarA22222;
                }
            }
            ctbg ctbgVarA222222 = ((ctbi) obj2).a();
            fczl.a(closeableH, null);
            return ctbgVarA222222;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        daqq daqqVar = new daqq(fcxyVar, this.b, this.c, this.d);
        daqqVar.g = obj;
        return daqqVar;
    }
}
