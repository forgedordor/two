package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.security.InvalidParameterException;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class daqz implements daqo {
    public static final eksp a = eksp.c("BugleWearable");
    public final fcsu b;
    public final fcsu c;
    public final fcyh d;
    public final fdjx e;
    public final fcsu f;
    public final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public daqz(fcsu fcsuVar, fcsu fcsuVar2, fcyh fcyhVar, fdjx fdjxVar, fcsu fcsuVar3, fcsu fcsuVar4) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcyhVar;
        this.e = fdjxVar;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.daqo
    public final eiju a(ctay ctayVar, String str) {
        ctayVar.getClass();
        str.getClass();
        return auvw.c(this.e, fcyi.a, fdjz.a, new daqw(this, ctayVar, str, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.daqo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ctay ctayVar, fcxy fcxyVar) throws Throwable {
        daqp daqpVar;
        ctat ctatVar;
        ctat ctatVar2;
        evwn evwnVar;
        if (fcxyVar instanceof daqp) {
            daqpVar = (daqp) fcxyVar;
            int i = daqpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                daqpVar.c = i - Integer.MIN_VALUE;
            } else {
                daqpVar = new daqp(this, fcxyVar);
            }
        }
        Object obj = daqpVar.a;
        Object obj2 = fcyl.a;
        int i2 = daqpVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ctat ctatVarA = ctas.a((ctau) ctav.a.createBuilder());
            evwn evwnVarB = ctatVarA.b();
            daqpVar.d = ctatVarA;
            daqpVar.e = ctatVarA;
            daqpVar.f = evwnVarB;
            daqpVar.c = 1;
            Object objD = d(ctayVar, daqpVar);
            if (objD == obj2) {
                return obj2;
            }
            ctatVar = ctatVarA;
            ctatVar2 = ctatVar;
            obj = objD;
            evwnVar = evwnVarB;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            evwnVar = daqpVar.f;
            ctatVar2 = daqpVar.e;
            ctatVar = daqpVar.d;
            fctl.b(obj);
        }
        ctatVar2.c(evwnVar, (Iterable) obj);
        return ctatVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.daqo
    public final eiju c(List list) {
        return auvw.c(this.e, fcyi.a, fdjz.a, new daqx(this, list, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:28:0x0059 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ctay ctayVar, fcxy fcxyVar) throws Throwable {
        daqy daqyVar;
        eieu eieuVar;
        int iA;
        List list;
        ?? r3 = "Unknown LoadType received: ";
        if (fcxyVar instanceof daqy) {
            daqyVar = (daqy) fcxyVar;
            int i = daqyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                daqyVar.c = i - Integer.MIN_VALUE;
            } else {
                daqyVar = new daqy(this, fcxyVar);
            }
        }
        Object obj = daqyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = daqyVar.c;
        int i3 = 1;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                eieu eieuVarH = eiiy.h("LoadPagedConversationHandlerImpl#queryData");
                try {
                    ConversationIdType conversationIdTypeB = barn.b(ctayVar.c);
                    if (conversationIdTypeB.b() && ((iA = ctax.a(ctayVar.e)) == 0 || iA != 6)) {
                        throw new InvalidParameterException("Conversation Id cannot be empty if LoadType is not LOAD_TYPE_LATEST");
                    }
                    int iA2 = ctax.a(ctayVar.e);
                    if (iA2 == 0) {
                        iA2 = 1;
                    }
                    int i4 = iA2 - 2;
                    if (i4 == 1) {
                        daql daqlVar = (daql) this.b.b();
                        evvp evvpVar = ctayVar.b;
                        if (evvpVar == null) {
                            evvpVar = evvp.a;
                        }
                        long jA = evxc.a(evvpVar);
                        int i5 = ctayVar.d;
                        daqyVar.d = eieuVarH;
                        daqyVar.c = 2;
                        Object objA = fdin.a(eicg.a(daqlVar.d), new daqi(null, daqlVar, conversationIdTypeB, jA, i5), daqyVar);
                        if (objA != fcylVar) {
                            eieuVar = eieuVarH;
                            obj = objA;
                            list = (List) obj;
                        }
                    } else if (i4 == 2) {
                        daql daqlVar2 = (daql) this.b.b();
                        evvp evvpVar2 = ctayVar.b;
                        if (evvpVar2 == null) {
                            evvpVar2 = evvp.a;
                        }
                        long jA2 = evxc.a(evvpVar2);
                        int i6 = ctayVar.d;
                        daqyVar.d = eieuVarH;
                        daqyVar.c = 3;
                        Object objA2 = fdin.a(eicg.a(daqlVar2.d), new daqh(null, daqlVar2, conversationIdTypeB, jA2, i6), daqyVar);
                        if (objA2 != fcylVar) {
                            eieuVar = eieuVarH;
                            obj = objA2;
                            list = (List) obj;
                        }
                    } else if (i4 == 3) {
                        daql daqlVar3 = (daql) this.b.b();
                        evvp evvpVar3 = ctayVar.b;
                        if (evvpVar3 == null) {
                            evvpVar3 = evvp.a;
                        }
                        long jA3 = evxc.a(evvpVar3);
                        int i7 = ctayVar.d;
                        daqyVar.d = eieuVarH;
                        daqyVar.c = 4;
                        Object objA3 = fdin.a(eicg.a(daqlVar3.d), new daqf(null, daqlVar3, conversationIdTypeB, jA3, i7), daqyVar);
                        if (objA3 != fcylVar) {
                            eieuVar = eieuVarH;
                            obj = objA3;
                            list = (List) obj;
                        }
                    } else {
                        if (i4 != 4) {
                            int iA3 = ctax.a(ctayVar.e);
                            if (iA3 != 0) {
                                i3 = iA3;
                            }
                            throw new InvalidParameterException("Unknown LoadType received: " + ((Object) Integer.toString(i3 - 2)));
                        }
                        daql daqlVar4 = (daql) this.b.b();
                        int i8 = ctayVar.d;
                        daqyVar.d = eieuVarH;
                        daqyVar.c = 1;
                        Object objA4 = fdin.a(eicg.a(daqlVar4.d), new daqg(null, daqlVar4, i8), daqyVar);
                        if (objA4 != fcylVar) {
                            eieuVar = eieuVarH;
                            obj = objA4;
                            list = (List) obj;
                        }
                    }
                    return fcylVar;
                } catch (Throwable th) {
                    th = th;
                    r3 = eieuVarH;
                    Throwable th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        fczl.a(r3, th2);
                        throw th3;
                    }
                }
            }
            if (i2 == 1) {
                eieuVar = daqyVar.d;
                fctl.b(obj);
                list = (List) obj;
            } else if (i2 == 2) {
                eieuVar = daqyVar.d;
                fctl.b(obj);
                list = (List) obj;
            } else if (i2 == 3) {
                eieuVar = daqyVar.d;
                fctl.b(obj);
                list = (List) obj;
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieuVar = daqyVar.d;
                fctl.b(obj);
                list = (List) obj;
            }
            fczl.a(eieuVar, null);
            return list;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
