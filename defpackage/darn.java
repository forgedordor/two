package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.util.DesugarCollections;
import java.security.InvalidParameterException;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class darn extends fcyz implements fdat {
    int a;
    final /* synthetic */ darp b;
    final /* synthetic */ ctba c;
    Object d;
    Object e;
    Object f;
    Object g;
    Object h;
    private /* synthetic */ Object i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public darn(fcxy fcxyVar, darp darpVar, ctba ctbaVar) {
        super(2, fcxyVar);
        this.b = darpVar;
        this.c = ctbaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((darn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v21, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v23, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v26, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v27, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v29, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f4 A[Catch: Exception -> 0x011e, InvalidParameterException -> 0x0122, TryCatch #6 {InvalidParameterException -> 0x0122, Exception -> 0x011e, blocks: (B:26:0x00d7, B:28:0x00f4, B:29:0x00fa), top: B:47:0x00d7 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        ctbi ctbiVar;
        Object objA;
        Object obj3;
        ctbi ctbiVar2;
        ctbi ctbiVar3;
        Object obj4;
        ctbi ctbiVar4;
        Object obj5;
        Object obj6;
        evtg evtgVar;
        fcyl fcylVar = fcyl.a;
        if (this.a != 0) {
            obj3 = this.h;
            obj4 = this.g;
            Object obj7 = this.f;
            Object obj8 = this.e;
            obj2 = this.d;
            ctbiVar = (ctbi) this.i;
            try {
                fctl.b(obj);
                ctbiVar3 = ctbiVar;
                ctbiVar2 = obj2;
                objA = obj;
                obj6 = obj7;
                obj5 = obj8;
                try {
                    Iterable iterable = (Iterable) objA;
                    obj3.getClass();
                    iterable.getClass();
                    ctbc ctbcVar = ((ctbb) obj4).a;
                    ctbcVar.copyOnWrite();
                    ctbd ctbdVar = (ctbd) ctbcVar.instance;
                    ctbd ctbdVar2 = ctbd.a;
                    evtgVar = ctbdVar.b;
                    if (!evtgVar.c()) {
                        ctbdVar.b = evsn.mutableCopy(evtgVar);
                    }
                    evpz.addAll(iterable, ctbdVar.b);
                    evsn evsnVarBuild = ((ctbb) obj5).a.build();
                    evsnVarBuild.getClass();
                    ctbe ctbeVar = ((ctbi) obj6).a;
                    ctbeVar.copyOnWrite();
                    ctbg ctbgVar = (ctbg) ctbeVar.instance;
                    ctbg ctbgVar2 = ctbg.a;
                    ctbgVar.c = (ctbd) evsnVarBuild;
                    ctbgVar.b = 3;
                    ctbiVar4 = ctbiVar3;
                } catch (InvalidParameterException e) {
                    e = e;
                    obj2 = ctbiVar2;
                    ctbiVar = ctbiVar3;
                    ((ctbi) obj2).b(9);
                    eksl ekslVar = (eksl) darp.a.j();
                    ekslVar.X(cqnc.S, "LoadPagedMessagesHandler");
                    ((eksl) ekslVar.g(e)).q("#loadMessages ListMessagesRequest did not contain the expected parameters.");
                    ctbiVar4 = ctbiVar;
                    return ctbiVar4.a();
                } catch (Exception e2) {
                    e = e2;
                    obj2 = ctbiVar2;
                    ctbiVar = ctbiVar3;
                    ((ctbi) obj2).b(6);
                    eksl ekslVar2 = (eksl) darp.a.j();
                    ekslVar2.X(cqnc.S, "LoadPagedMessagesHandler");
                    ((eksl) ekslVar2.g(e)).q("#loadMessages ListMessagesRequest parsing threw an unexpected error.");
                    ctbiVar4 = ctbiVar;
                    return ctbiVar4.a();
                }
            } catch (InvalidParameterException e3) {
                e = e3;
                ((ctbi) obj2).b(9);
                eksl ekslVar3 = (eksl) darp.a.j();
                ekslVar3.X(cqnc.S, "LoadPagedMessagesHandler");
                ((eksl) ekslVar3.g(e)).q("#loadMessages ListMessagesRequest did not contain the expected parameters.");
                ctbiVar4 = ctbiVar;
                return ctbiVar4.a();
            } catch (Exception e4) {
                e = e4;
                ((ctbi) obj2).b(6);
                eksl ekslVar22 = (eksl) darp.a.j();
                ekslVar22.X(cqnc.S, "LoadPagedMessagesHandler");
                ((eksl) ekslVar22.g(e)).q("#loadMessages ListMessagesRequest parsing threw an unexpected error.");
                ctbiVar4 = ctbiVar;
                return ctbiVar4.a();
            }
        } else {
            fctl.b(obj);
            ctbi ctbiVarA = ctbh.a((ctbe) ctbg.a.createBuilder());
            try {
                ctbiVarA.b(3);
                ctbc ctbcVar2 = (ctbc) ctbd.a.createBuilder();
                ctbcVar2.getClass();
                ctbb ctbbVar = new ctbb(ctbcVar2);
                List listUnmodifiableList = DesugarCollections.unmodifiableList(((ctbd) ctbbVar.a.instance).b);
                listUnmodifiableList.getClass();
                evwn evwnVar = new evwn(listUnmodifiableList);
                darp darpVar = this.b;
                ctba ctbaVar = this.c;
                this.i = ctbiVarA;
                this.d = ctbiVarA;
                this.e = ctbbVar;
                this.f = ctbiVarA;
                this.g = ctbbVar;
                this.h = evwnVar;
                this.a = 1;
                ConversationIdType conversationIdTypeB = barn.b(ctbaVar.c);
                MessageIdType messageIdTypeB = bary.b(ctbaVar.e);
                int i = ctbaVar.b;
                int i2 = i & 1;
                if (i2 != 0 && (i & 2) != 0) {
                    dars darsVar = (dars) darpVar.b.b();
                    int i3 = ctbaVar.d;
                    evvp evvpVar = ctbaVar.f;
                    if (evvpVar == null) {
                        evvpVar = evvp.a;
                    }
                    objA = fdin.a(eicg.a(darsVar.g), new darr(null, conversationIdTypeB, i3, messageIdTypeB, darsVar, evxc.a(evvpVar)), this);
                } else {
                    if (i2 != 0 || (i & 2) != 0) {
                        throw new InvalidParameterException("ListMessagesRequest must contain both MessageId and Timestamp, or neither of these values.");
                    }
                    dars darsVar2 = (dars) darpVar.b.b();
                    objA = fdin.a(eicg.a(darsVar2.g), new darq(null, conversationIdTypeB, ctbaVar.d, darsVar2), this);
                }
                if (objA == fcylVar) {
                    return fcylVar;
                }
                obj3 = evwnVar;
                ctbiVar2 = ctbiVarA;
                ctbiVar3 = ctbiVar2;
                obj4 = ctbbVar;
                obj6 = ctbiVarA;
                obj5 = ctbbVar;
                Iterable iterable2 = (Iterable) objA;
                obj3.getClass();
                iterable2.getClass();
                ctbc ctbcVar3 = ((ctbb) obj4).a;
                ctbcVar3.copyOnWrite();
                ctbd ctbdVar3 = (ctbd) ctbcVar3.instance;
                ctbd ctbdVar22 = ctbd.a;
                evtgVar = ctbdVar3.b;
                if (!evtgVar.c()) {
                }
                evpz.addAll(iterable2, ctbdVar3.b);
                evsn evsnVarBuild2 = ((ctbb) obj5).a.build();
                evsnVarBuild2.getClass();
                ctbe ctbeVar2 = ((ctbi) obj6).a;
                ctbeVar2.copyOnWrite();
                ctbg ctbgVar3 = (ctbg) ctbeVar2.instance;
                ctbg ctbgVar22 = ctbg.a;
                ctbgVar3.c = (ctbd) evsnVarBuild2;
                ctbgVar3.b = 3;
                ctbiVar4 = ctbiVar3;
            } catch (InvalidParameterException e5) {
                e = e5;
                obj2 = ctbiVarA;
                ctbiVar = obj2;
                ((ctbi) obj2).b(9);
                eksl ekslVar32 = (eksl) darp.a.j();
                ekslVar32.X(cqnc.S, "LoadPagedMessagesHandler");
                ((eksl) ekslVar32.g(e)).q("#loadMessages ListMessagesRequest did not contain the expected parameters.");
                ctbiVar4 = ctbiVar;
                return ctbiVar4.a();
            } catch (Exception e6) {
                e = e6;
                obj2 = ctbiVarA;
                ctbiVar = obj2;
                ((ctbi) obj2).b(6);
                eksl ekslVar222 = (eksl) darp.a.j();
                ekslVar222.X(cqnc.S, "LoadPagedMessagesHandler");
                ((eksl) ekslVar222.g(e)).q("#loadMessages ListMessagesRequest parsing threw an unexpected error.");
                ctbiVar4 = ctbiVar;
                return ctbiVar4.a();
            }
        }
        return ctbiVar4.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        darn darnVar = new darn(fcxyVar, this.b, this.c);
        darnVar.i = obj;
        return darnVar;
    }
}
