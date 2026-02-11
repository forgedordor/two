package defpackage;

import io.grpc.Status;
import io.grpc.StatusException;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.chromium.net.NetworkException;
import org.chromium.net.QuicException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eqhr implements eqfo, eqhu, eqfb {
    public final eqei a;
    public final eqfh b;
    public final eqfy c;
    private final eqcl d;
    private final eqcb e;
    private final eqfw f;
    private final cnki g;
    private final cmyu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eqhr(eqcl eqclVar, eqfy eqfyVar, eqcb eqcbVar, eqei eqeiVar, cnki cnkiVar, cmyu cmyuVar, eqfw eqfwVar, eqfh eqfhVar) {
        eqclVar.getClass();
        eqfyVar.getClass();
        eqeiVar.getClass();
        eqfwVar.getClass();
        eqfhVar.getClass();
        this.d = eqclVar;
        this.c = eqfyVar;
        this.e = eqcbVar;
        this.a = eqeiVar;
        this.g = cnkiVar;
        this.h = cmyuVar;
        this.f = eqfwVar;
        this.b = eqfhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String p() {
        String string = UUID.randomUUID().toString();
        string.getClass();
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final exzm q(eqcx eqcxVar) {
        exzk exzkVar = (exzk) eqcw.a(eqcxVar.a).toBuilder();
        exzkVar.getClass();
        int i = eqcxVar.b;
        if (i == 0) {
            throw null;
        }
        exzkVar.copyOnWrite();
        exzm exzmVar = (exzm) exzkVar.instance;
        if (i == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        exzmVar.d = i - 2;
        DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(exzmVar.e)).getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (eqcxVar.getCause() instanceof fbtf) {
            Throwable cause = eqcxVar.getCause();
            cause.getClass();
            fbtf fbtfVar = (fbtf) cause;
            if (fbtfVar.getCause() instanceof NetworkException) {
                Throwable cause2 = fbtfVar.getCause();
                cause2.getClass();
                NetworkException networkException = (NetworkException) cause2;
                linkedHashMap.put("CRONET_NETWORK_ERROR", Integer.valueOf(networkException.getErrorCode()));
                linkedHashMap.put("CRONET_INTERNAL_ERROR", Integer.valueOf(networkException.getCronetInternalErrorCode()));
                if (networkException instanceof QuicException) {
                    linkedHashMap.put("CRONET_QUIC_ERROR", Integer.valueOf(((QuicException) networkException).getQuicDetailedErrorCode()));
                }
            }
        }
        exzkVar.copyOnWrite();
        exzm exzmVar2 = (exzm) exzkVar.instance;
        evub evubVar = exzmVar2.e;
        if (!evubVar.b) {
            exzmVar2.e = evubVar.a();
        }
        exzmVar2.e.putAll(linkedHashMap);
        return exzb.a(exzkVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final eqds t(ezrp ezrpVar, String str) throws eqfl {
        URI uriCreate;
        eqeb eqebVarA = eqec.a();
        ejvj ejvjVarFH = new eqgq().fH();
        felk felkVarB = felk.b(ezrpVar.f);
        if (felkVarB == null) {
            felkVarB = felk.UNRECOGNIZED;
        }
        Object objFM = ejvjVarFH.fM(felkVarB);
        objFM.getClass();
        eqebVarA.e((eqef) objFM);
        if (str == null) {
            ezoz ezozVar = ezrpVar.d;
            if (ezozVar == null) {
                ezozVar = ezoz.a;
            }
            str = ezozVar.b;
            str.getClass();
        }
        eqebVarA.d(str);
        ezoz ezozVar2 = ezrpVar.d;
        if (ezozVar2 == null) {
            ezozVar2 = ezoz.a;
        }
        String str2 = ezozVar2.c;
        eqebVarA.b(str2 != null ? new eqdp(str2) : eqdp.a);
        ezoz ezozVar3 = ezrpVar.d;
        if (ezozVar3 == null) {
            ezozVar3 = ezoz.a;
        }
        Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(ezozVar3.g);
        mapUnmodifiableMap.getClass();
        eqebVarA.c(mapUnmodifiableMap);
        eqed eqedVarA = eqebVarA.a();
        eqdc eqdcVar = new eqdc();
        ezol ezolVar = ezrpVar.c;
        if (ezolVar == null) {
            ezolVar = ezol.a;
        }
        ezolVar.getClass();
        eqdcVar.c(ezolVar);
        String str3 = ezrpVar.g;
        str3.getClass();
        try {
            uriCreate = URI.create(str3);
        } catch (IllegalArgumentException unused) {
            eqej eqejVarD = new eqeg().d();
            ((eqeg) eqejVarD).a = "Failed to parse group conference URI.";
            cmyu.a(eqejVarD.a());
            uriCreate = null;
        }
        if (uriCreate != null) {
            eqdcVar.b(uriCreate);
        }
        eqef eqefVar = eqedVarA.b;
        ejvj ejvjVarFH2 = new eqgp(eqefVar).fH();
        evtg evtgVar = ezrpVar.e;
        evtgVar.getClass();
        ArrayList arrayList = new ArrayList(fcva.p(evtgVar, 10));
        Iterator<E> it = evtgVar.iterator();
        while (it.hasNext()) {
            Object objFM2 = ejvjVarFH2.fM((ezrs) it.next());
            objFM2.getClass();
            arrayList.add((eqea) objFM2);
        }
        ezse ezseVar = ezrpVar.h;
        if (ezseVar == null) {
            ezseVar = ezse.a;
        }
        ezseVar.getClass();
        eqdo eqdoVarA = eqft.a(ezseVar);
        if (eqefVar.a(eqdoVarA)) {
            return new eqds(eqdcVar.a(), eqedVarA, eqdoVarA, ekfv.f(arrayList));
        }
        throw new eqfl();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final List u(ezjv ezjvVar) {
        eznx eznxVar;
        evtg evtgVar = ezjvVar.c;
        evtgVar.getClass();
        int i = 10;
        ArrayList arrayList = new ArrayList(fcva.p(evtgVar, 10));
        Iterator it = evtgVar.iterator();
        while (it.hasNext()) {
            ezqd ezqdVar = (ezqd) it.next();
            ezol ezolVar = ezqdVar.b;
            if (ezolVar == null) {
                ezolVar = ezol.a;
            }
            ezolVar.getClass();
            evtg<ezpn> evtgVar2 = ezqdVar.c;
            evtgVar2.getClass();
            ArrayList arrayList2 = new ArrayList(fcva.p(evtgVar2, i));
            for (ezpn ezpnVar : evtgVar2) {
                ezpnVar.getClass();
                evqs evqsVar = ezpnVar.c;
                evqsVar.getClass();
                ezpb ezpbVar = ezpnVar.f;
                if (ezpbVar == null) {
                    ezpbVar = ezpb.a;
                }
                ezpb ezpbVar2 = ezpbVar;
                ezpbVar2.getClass();
                long j = ezpnVar.g;
                evtg<eznv> evtgVar3 = ezpnVar.e;
                evtgVar3.getClass();
                ArrayList arrayList3 = new ArrayList(fcva.p(evtgVar3, i));
                for (eznv eznvVar : evtgVar3) {
                    eznvVar.getClass();
                    eznx eznxVar2 = eznvVar.c;
                    if (eznxVar2 == null) {
                        eznxVar2 = eznx.a;
                    }
                    Iterator it2 = it;
                    String str = eznxVar2.b == 1 ? (String) eznxVar2.c : "";
                    str.getClass();
                    if ((eznvVar.b & 2) != 0) {
                        eznxVar = eznvVar.d;
                        if (eznxVar == null) {
                            eznxVar = eznx.a;
                        }
                    } else {
                        eznxVar = null;
                    }
                    arrayList3.add(new eqhv(str, eznxVar != null ? eznxVar.b == 1 ? (String) eznxVar.c : "" : null));
                    it = it2;
                }
                evsx evsxVar = ezpnVar.d;
                evsxVar.getClass();
                arrayList2.add(new eqhw(evqsVar, ezpbVar2, j, arrayList3, evsxVar));
                i = 10;
            }
            arrayList.add(new eqhy(ezolVar, arrayList2));
            it = it;
            i = 10;
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void v(eqeq eqeqVar, String str) {
        eqej eqejVarC = new eqeg().c();
        eqeg eqegVar = (eqeg) eqejVarC;
        eqegVar.b = Optional.of(eqeqVar.a);
        eqegVar.a = str;
        cmyu.a(eqejVarC.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.eqfb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(eqdr eqdrVar, Iterable iterable, eqcz eqczVar, fcxy fcxyVar) throws Throwable {
        eqgw eqgwVar;
        if (fcxyVar instanceof eqgw) {
            eqgwVar = (eqgw) fcxyVar;
            int i = eqgwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eqgwVar.c = i - Integer.MIN_VALUE;
            } else {
                eqgwVar = new eqgw(this, fcxyVar);
            }
        }
        eqgw eqgwVar2 = eqgwVar;
        Object objK = eqgwVar2.a;
        Object obj = fcyl.a;
        int i2 = eqgwVar2.c;
        if (i2 == 0) {
            fctl.b(objK);
            if (!fcva.ay(iterable)) {
                return fcvo.a;
            }
            String strP = p();
            eqgk eqgoVar = new eqgo(exzf.ADD_GROUP_USERS, strP, eqczVar);
            fdap eqgxVar = new eqgx(this, strP, eqczVar, eqdrVar, iterable, eqgoVar, null);
            eqgwVar2.c = 1;
            objK = k(eqgoVar, eqgxVar, eqgwVar2);
            if (objK == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objK);
        }
        objK.getClass();
        return objK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfb
    public final Object b(eqdi eqdiVar, fcxy fcxyVar) {
        String strP = p();
        eqgo eqgoVar = new eqgo(exzf.CREATE_GROUP, strP, eqdiVar.d);
        return k(eqgoVar, new eqgy(this, strP, eqdiVar, eqgoVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfb
    public final Object c(eqdr eqdrVar, fcxy fcxyVar) {
        String strP = p();
        eqgo eqgoVar = new eqgo(exzf.GET_GROUP_INFO, strP);
        return k(eqgoVar, new eqhb(this, strP, eqdrVar, eqgoVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfb
    public final Object d(Iterable iterable, fcxy fcxyVar) {
        if (!fcva.ay(iterable)) {
            return fcvo.a;
        }
        String strP = p();
        eqgo eqgoVar = new eqgo(exzf.GET_GROUP_INFOS, strP);
        return k(eqgoVar, new eqhc(this, strP, iterable, eqgoVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfb
    public final Object e(fcxy fcxyVar) {
        String strP = p();
        eqgo eqgoVar = new eqgo(exzf.GET_GROUP_IDS, strP);
        return k(eqgoVar, new eqhd(this, strP, eqgoVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.eqfb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(eqdr eqdrVar, Iterable iterable, eqcz eqczVar, fcxy fcxyVar) throws Throwable {
        eqhj eqhjVar;
        if (fcxyVar instanceof eqhj) {
            eqhjVar = (eqhj) fcxyVar;
            int i = eqhjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eqhjVar.c = i - Integer.MIN_VALUE;
            } else {
                eqhjVar = new eqhj(this, fcxyVar);
            }
        }
        eqhj eqhjVar2 = eqhjVar;
        Object objK = eqhjVar2.a;
        Object obj = fcyl.a;
        int i2 = eqhjVar2.c;
        if (i2 == 0) {
            fctl.b(objK);
            if (!fcva.ay(iterable)) {
                return fcvo.a;
            }
            String strP = p();
            eqgk eqgoVar = new eqgo(exzf.KICK_GROUP_USERS, strP, eqczVar);
            fdap eqhkVar = new eqhk(this, strP, eqczVar, eqdrVar, iterable, eqgoVar, null);
            eqhjVar2.c = 1;
            objK = k(eqgoVar, eqhkVar, eqhjVar2);
            if (objK == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objK);
        }
        objK.getClass();
        return objK;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfb
    public final Object g(eqdr eqdrVar, eqee eqeeVar, fcxy fcxyVar) {
        if (eqeeVar.a()) {
            throw new IllegalArgumentException("Must provide at least one property to update.");
        }
        eqcz eqczVar = eqeeVar.d;
        String strP = p();
        eqgo eqgoVar = new eqgo(exzf.GROUP_PROFILE_UPDATED, strP, eqczVar);
        return k(eqgoVar, new eqhp(this, strP, eqeeVar, eqdrVar, eqgoVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfb
    public final Object h(eqdx eqdxVar, fcxy fcxyVar) {
        String strP = p();
        eqgo eqgoVar = new eqgo(exzf.UPDATE_INVITE_LINK, strP, eqdxVar.b);
        return k(eqgoVar, new eqhq(this, eqdxVar, strP, eqgoVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.eqfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(eqeq eqeqVar, fcxy fcxyVar) throws Throwable {
        eqhl eqhlVar;
        if (fcxyVar instanceof eqhl) {
            eqhlVar = (eqhl) fcxyVar;
            int i = eqhlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eqhlVar.c = i - Integer.MIN_VALUE;
            } else {
                eqhlVar = new eqhl(this, fcxyVar);
            }
        }
        Object objK = eqhlVar.a;
        Object obj = fcyl.a;
        int i2 = eqhlVar.c;
        if (i2 == 0) {
            fctl.b(objK);
            v(eqeqVar, "Revoking message");
            String strP = p();
            eqgt eqgtVar = new eqgt(eqeqVar, strP);
            fdap eqhmVar = new eqhm(this, strP, eqeqVar, eqgtVar, null);
            eqhlVar.c = 1;
            objK = k(eqgtVar, eqhmVar, eqhlVar);
            if (objK == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objK);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqfo
    public final Object j(eqdb eqdbVar, eqeq eqeqVar, fcxy fcxyVar) {
        v(eqeqVar, "Sending message");
        String strP = p();
        eqgs eqgsVar = new eqgs(eqeqVar, eqdbVar, strP, eqeqVar.g);
        return k(eqgsVar, new eqhn(this, strP, eqeqVar, eqdbVar, eqgsVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:30:0x001f */
    /* JADX DEBUG: Multi-variable search result rejected for r5v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(eqgk eqgkVar, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        eqgv eqgvVar;
        if (fcxyVar instanceof eqgv) {
            eqgvVar = (eqgv) fcxyVar;
            int i = eqgvVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                eqgvVar.d = i - Integer.MIN_VALUE;
            } else {
                eqgvVar = new eqgv(this, fcxyVar);
            }
        }
        Object objInvoke = eqgvVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = eqgvVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objInvoke);
                eqgvVar.a = eqgkVar;
                eqgvVar.d = 1;
                objInvoke = fdapVar.invoke(eqgvVar);
                eqgkVar = eqgkVar;
                if (objInvoke == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = eqgvVar.a;
                fctl.b(objInvoke);
                eqgkVar = obj;
            }
            this.a.a(eqgkVar.c());
            return objInvoke;
        } catch (eqcx e) {
            this.a.a(eqgkVar.a(e));
            throw e;
        } catch (StatusException e2) {
            Status status = e2.a;
            status.getClass();
            eqcs eqcsVarA = eqfj.a(status, e2.b);
            status.getClass();
            eqgc eqgcVar = new eqgc("GRPC error in TachygramTransport", eqcsVarA, e2, status);
            this.a.a(eqgkVar.a(eqgcVar));
            throw eqgcVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(String str, eqcz eqczVar, fcxy fcxyVar) throws Throwable {
        eqgz eqgzVar;
        if (fcxyVar instanceof eqgz) {
            eqgzVar = (eqgz) fcxyVar;
            int i = eqgzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eqgzVar.c = i - Integer.MIN_VALUE;
            } else {
                eqgzVar = new eqgz(this, fcxyVar);
            }
        }
        Object objM = eqgzVar.a;
        Object obj = fcyl.a;
        int i2 = eqgzVar.c;
        if (i2 == 0) {
            fctl.b(objM);
            eqgzVar.c = 1;
            objM = m(str, eqczVar, eqgzVar);
            if (objM != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objM);
            return objM;
        }
        fctl.b(objM);
        ezpp ezppVar = (ezpp) objM;
        if (!this.d.c) {
            return ezppVar;
        }
        eqfw eqfwVar = this.f;
        eqgzVar.c = 2;
        Object objB = eqfwVar.b(ezppVar, eqgzVar);
        return objB == obj ? obj : objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(String str, eqcz eqczVar, fcxy fcxyVar) throws Throwable {
        eqha eqhaVar;
        eqcz eqczVar2;
        eyzl eyzlVar;
        eyzl eyzlVar2;
        String str2;
        eyzl eyzlVar3;
        if (fcxyVar instanceof eqha) {
            eqhaVar = (eqha) fcxyVar;
            int i = eqhaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eqhaVar.c = i - Integer.MIN_VALUE;
            } else {
                eqhaVar = new eqha(this, fcxyVar);
            }
        }
        Object obj = eqhaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = eqhaVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eyzl eyzlVarA = eyzk.a((ezpo) ezpp.a.createBuilder());
            eqcl eqclVar = this.d;
            ezpo ezpoVar = eyzlVarA.a;
            ezpoVar.copyOnWrite();
            ((ezpp) ezpoVar.instance).e = eqclVar.b;
            ezod ezodVar = (ezod) eqclVar.a.toBuilder();
            ezodVar.getClass();
            ezodVar.copyOnWrite();
            ((ezoe) ezodVar.instance).e = 4;
            evsn evsnVarBuild = ezodVar.build();
            evsnVarBuild.getClass();
            ezpoVar.copyOnWrite();
            ezpp ezppVar = (ezpp) ezpoVar.instance;
            ezppVar.g = (ezoe) evsnVarBuild;
            ezppVar.b |= 1;
            eqcb eqcbVar = this.e;
            eqhaVar.d = str;
            eqhaVar.e = eqczVar;
            eqhaVar.f = eyzlVarA;
            eqhaVar.g = eyzlVarA;
            eqhaVar.h = eyzlVarA;
            eqhaVar.c = 1;
            Object objB = eqcbVar.b(eqhaVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
            eqczVar2 = eqczVar;
            eyzlVar = eyzlVarA;
            eyzlVar2 = eyzlVar;
            obj = objB;
            str2 = str;
            eyzlVar3 = eyzlVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eyzlVar3 = eqhaVar.h;
            eyzlVar = eqhaVar.g;
            eyzlVar2 = eqhaVar.f;
            eqczVar2 = eqhaVar.e;
            str2 = eqhaVar.d;
            fctl.b(obj);
        }
        eyzlVar3.b((evqs) obj);
        str2.getClass();
        ezpo ezpoVar2 = eyzlVar.a;
        ezpoVar2.copyOnWrite();
        ezpp ezppVar2 = (ezpp) ezpoVar2.instance;
        ezpp ezppVar3 = ezpp.a;
        ezppVar2.c = str2;
        if (eqczVar2 != null) {
            fhbb fhbbVar = (fhbb) fhbc.a.createBuilder();
            fhbbVar.getClass();
            fhbbVar.copyOnWrite();
            ((fhbc) fhbbVar.instance).d = fhba.a(27);
            fhay fhayVar = (fhay) fhaz.a.createBuilder();
            fhayVar.copyOnWrite();
            ((fhaz) fhayVar.instance).b = eqczVar2.a;
            fhaz fhazVar = (fhaz) fhayVar.build();
            fhazVar.getClass();
            fhbbVar.copyOnWrite();
            fhbc fhbcVar = (fhbc) fhbbVar.instance;
            fhbcVar.c = fhazVar;
            fhbcVar.b |= 1;
            evsn evsnVarBuild2 = fhbbVar.build();
            evsnVarBuild2.getClass();
            ezpoVar2.copyOnWrite();
            ezpp ezppVar4 = (ezpp) ezpoVar2.instance;
            ezppVar4.i = (fhbc) evsnVarBuild2;
            ezppVar4.b |= 32;
        }
        int iA = this.g.a() - 1;
        felf felfVar = (iA == 0 || iA == 1) ? felf.ACCESS_NETWORK_TYPE_UNSPECIFIED : iA != 2 ? iA != 3 ? felf.ETHERNET : felf.WIFI : felf.MOBILE;
        felfVar.getClass();
        eyzlVar.c(felfVar);
        return eyzlVar2.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(eqdx eqdxVar, String str, fcxy fcxyVar) throws Throwable {
        eqho eqhoVar;
        eqfh eqfhVar;
        eykh eykhVar;
        eykh eykhVar2;
        Object obj;
        eykh eykhVar3;
        if (fcxyVar instanceof eqho) {
            eqhoVar = (eqho) fcxyVar;
            int i = eqhoVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                eqhoVar.d = i - Integer.MIN_VALUE;
            } else {
                eqhoVar = new eqho(this, fcxyVar);
            }
        }
        Object obj2 = eqhoVar.b;
        Object obj3 = fcyl.a;
        int i2 = eqhoVar.d;
        if (i2 == 0) {
            fctl.b(obj2);
            eqfhVar = this.b;
            eykh eykhVarA = eykg.a((ezqs) ezqt.a.createBuilder());
            eqcz eqczVar = eqdxVar.b;
            eqhoVar.e = eqdxVar;
            eqhoVar.f = eykhVarA;
            eqhoVar.g = eykhVarA;
            eqhoVar.h = eykhVarA;
            eqhoVar.a = eqfhVar;
            eqhoVar.d = 1;
            Object objL = l(str, eqczVar, eqhoVar);
            if (objL != obj3) {
                eykhVar = eykhVarA;
                eykhVar2 = eykhVar;
                obj = objL;
                eykhVar3 = eykhVar2;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return obj2;
        }
        Object obj4 = eqhoVar.a;
        eykhVar3 = eqhoVar.h;
        eykh eykhVar4 = eqhoVar.g;
        eykh eykhVar5 = eqhoVar.f;
        eqdx eqdxVar2 = eqhoVar.e;
        fctl.b(obj2);
        eqfhVar = obj4;
        eqdxVar = eqdxVar2;
        eykhVar2 = eykhVar5;
        eykhVar = eykhVar4;
        obj = obj2;
        eykhVar3.c((ezpp) obj);
        eykhVar.b(eqdxVar.a.a);
        ezqs ezqsVar = eykhVar.a;
        ezqsVar.copyOnWrite();
        ezqt ezqtVar = (ezqt) ezqsVar.instance;
        ezqt ezqtVar2 = ezqt.a;
        ezqtVar.f = eqdxVar.c - 2;
        Object objA = eykhVar2.a();
        eqhoVar.e = null;
        eqhoVar.f = null;
        eqhoVar.g = null;
        eqhoVar.h = null;
        eqhoVar.a = null;
        eqhoVar.d = 2;
        eqfhVar.a();
        return objA == obj3 ? obj3 : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.eqhu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(ezol ezolVar, int i, fcxy fcxyVar) throws Throwable {
        eqhh eqhhVar;
        if (fcxyVar instanceof eqhh) {
            eqhhVar = (eqhh) fcxyVar;
            int i2 = eqhhVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eqhhVar.c = i2 - Integer.MIN_VALUE;
            } else {
                eqhhVar = new eqhh(this, fcxyVar);
            }
        }
        Object objK = eqhhVar.a;
        Object obj = fcyl.a;
        int i3 = eqhhVar.c;
        if (i3 == 0) {
            fctl.b(objK);
            String strP = p();
            eqgk eqguVar = new eqgu(5, strP);
            fdap eqhiVar = new eqhi(this, strP, ezolVar, i, eqguVar, null);
            eqhhVar.c = 1;
            objK = k(eqguVar, eqhiVar, eqhhVar);
            if (objK == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objK);
        }
        return fctx.a;
    }
}
