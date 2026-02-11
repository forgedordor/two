package defpackage;

import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.tensorflow.lite.support.text.tokenizers.SentencePieceTokenizer;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vcq implements vch {
    public final fcsu a;
    public final dzuc b;
    public final fcsu c;
    public final fcyh d;
    public final fdjx e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final fcsu m;
    public final ekrg n;
    private final ejcf o;
    private final fcsu p;
    private final fdjx q;
    private final fcsu r;
    private final fcsu s;
    private final fcsu t;
    private final fcsu u;
    private final fcsu v;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vcq(ejcf ejcfVar, fcsu fcsuVar, dzuc dzucVar, fcsu fcsuVar2, fcsu fcsuVar3, fdjx fdjxVar, fcyh fcyhVar, fdjx fdjxVar2, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16) {
        fcsuVar.getClass();
        dzucVar.getClass();
        fcsuVar2.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        fdjxVar2.getClass();
        fcsuVar5.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        fcsuVar12.getClass();
        fcsuVar13.getClass();
        fcsuVar14.getClass();
        fcsuVar15.getClass();
        fcsuVar16.getClass();
        this.o = ejcfVar;
        this.a = fcsuVar;
        this.b = dzucVar;
        this.p = fcsuVar2;
        this.c = fcsuVar3;
        this.q = fdjxVar;
        this.d = fcyhVar;
        this.e = fdjxVar2;
        this.f = fcsuVar4;
        this.r = fcsuVar5;
        this.g = fcsuVar6;
        this.h = fcsuVar7;
        this.s = fcsuVar8;
        this.i = fcsuVar9;
        this.j = fcsuVar10;
        this.k = fcsuVar11;
        this.l = fcsuVar12;
        this.m = fcsuVar13;
        this.t = fcsuVar14;
        this.u = fcsuVar15;
        this.v = fcsuVar16;
        this.n = ekrg.c("com/google/android/apps/messaging/conversation/suggestions/smarterreplies/SmarterRepliesUiHandlerWithAccountImpl");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vch
    public final eiju a(List list) {
        return auvw.c(this.q, fcyi.a, fdjz.a, new vco(this, list, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final epix b(epix epixVar) {
        if (!((Boolean) this.s.b()).booleanValue() || epixVar.b.size() <= 0) {
            return epixVar;
        }
        try {
            evtg evtgVar = epixVar.b;
            evtgVar.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : evtgVar) {
                ezgi ezgiVar = (ezgi) obj;
                uwn uwnVar = (uwn) this.g.b();
                String str = (ezgiVar.c == 2 ? (ezgk) ezgiVar.d : ezgk.a).c;
                str.getClass();
                if (!uwnVar.a(str)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                epiw epiwVar = (epiw) epix.a.createBuilder();
                epiwVar.getClass();
                epiy.c(10, epiwVar);
                return epiy.a(epiwVar);
            }
            epiw epiwVar2 = (epiw) epix.a.createBuilder();
            epiwVar2.getClass();
            DesugarCollections.unmodifiableList(((epix) epiwVar2.instance).b).getClass();
            epiy.b(arrayList, epiwVar2);
            return epiy.a(epiwVar2);
        } catch (Exception e) {
            ekrw ekrwVarJ = this.n.j();
            ekrwVarJ.X(eksq.a, "BuglePenpal");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/conversation/suggestions/smarterreplies/SmarterRepliesUiHandlerWithAccountImpl", "filterSensitiveOutput", BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, "SmarterRepliesUiHandlerWithAccountImpl.kt")).q("Exception running sensitive classifier");
            if (!((Boolean) this.i.b()).booleanValue()) {
                return epixVar;
            }
            epiw epiwVar3 = (epiw) epix.a.createBuilder();
            epiwVar3.getClass();
            epiy.c(10, epiwVar3);
            return epiy.a(epiwVar3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ezdx ezdxVar, fcxy fcxyVar) throws Throwable {
        vci vciVar;
        if (fcxyVar instanceof vci) {
            vciVar = (vci) fcxyVar;
            int i = vciVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                vciVar.c = i - Integer.MIN_VALUE;
            } else {
                vciVar = new vci(this, fcxyVar);
            }
        }
        vci vciVar2 = vciVar;
        Object objB = vciVar2.a;
        Object obj = fcyl.a;
        int i2 = vciVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            if (((Boolean) this.u.b()).booleanValue()) {
                ejcj ejcjVar = (ejcj) ((Optional) this.f.b()).get();
                int iLongValue = (int) ((Number) crbf.be.e()).longValue();
                Object objB2 = this.v.b();
                objB2.getClass();
                long jLongValue = ((Number) objB2).longValue();
                vciVar2.d = ezdxVar;
                vciVar2.c = 1;
                objB = ejcjVar.b(ezdxVar, iLongValue, jLongValue, vciVar2);
                if (objB != obj) {
                }
            } else {
                vciVar2.c = 3;
                Object objD = d(ezdxVar, vciVar2);
                if (objD != obj) {
                    return objD;
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(objB);
                return objB;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
            return objB;
        }
        ezdxVar = vciVar2.d;
        fctl.b(objB);
        Integer num = (Integer) objB;
        if (num != null) {
            return num;
        }
        vciVar2.d = null;
        vciVar2.c = 2;
        Object objD2 = d(ezdxVar, vciVar2);
        return objD2 == obj ? obj : objD2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ezdx ezdxVar, fcxy fcxyVar) throws Throwable {
        vcj vcjVar;
        String strE;
        if (fcxyVar instanceof vcj) {
            vcjVar = (vcj) fcxyVar;
            int i = vcjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                vcjVar.c = i - Integer.MIN_VALUE;
            } else {
                vcjVar = new vcj(this, fcxyVar);
            }
        }
        Object objInvoke = vcjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vcjVar.c;
        if (i2 == 0) {
            fctl.b(objInvoke);
            fcsu fcsuVar = this.t;
            if (((Number) fcsuVar.b()).longValue() < 0) {
                throw new IllegalArgumentException("promptTokenCount must be non-negative");
            }
            strE = ((Number) fcsuVar.b()).longValue() > 0 ? ((ejcj) ((Optional) this.f.b()).get()).e(ezdxVar) : ((ejcj) ((Optional) this.f.b()).get()).f(ezdxVar);
            vce vceVar = (vce) this.p.b();
            vcjVar.d = strE;
            vcjVar.c = 1;
            objInvoke = vceVar.h.invoke(vcjVar);
            if (objInvoke == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strE = vcjVar.d;
            fctl.b(objInvoke);
        }
        SentencePieceTokenizer sentencePieceTokenizer = (SentencePieceTokenizer) objInvoke;
        if (sentencePieceTokenizer == null) {
            return null;
        }
        if (sentencePieceTokenizer.b) {
            strE = strE.toLowerCase();
        }
        List listAsList = Arrays.asList(sentencePieceTokenizer.nativeTokenize(sentencePieceTokenizer.a, strE));
        if (listAsList != null) {
            return new Integer(listAsList.size() + ((int) ((Number) this.t.b()).longValue()));
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ezdx ezdxVar, fcxy fcxyVar) throws Throwable {
        vck vckVar;
        if (fcxyVar instanceof vck) {
            vckVar = (vck) fcxyVar;
            int i = vckVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                vckVar.c = i - Integer.MIN_VALUE;
            } else {
                vckVar = new vck(this, fcxyVar);
            }
        }
        Object objC = vckVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vckVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ejcf ejcfVar = this.o;
            epil epilVar = (epil) epim.a.createBuilder();
            epilVar.getClass();
            ezdxVar.getClass();
            epilVar.copyOnWrite();
            epim epimVar = (epim) epilVar.instance;
            epimVar.c = ezdxVar;
            epimVar.b |= 1;
            Object objE = crbf.aT.e();
            objE.getClass();
            int iB = epik.b((String) objE);
            epilVar.copyOnWrite();
            ((epim) epilVar.instance).d = epik.a(iB);
            evsn evsnVarBuild = epilVar.build();
            evsnVarBuild.getClass();
            exsq exsqVar = (exsq) exsr.a.createBuilder();
            evqd evqdVar = (evqd) evqe.a.createBuilder();
            evqdVar.copyOnWrite();
            ((evqe) evqdVar.instance).b = "type.googleapis.com/communication.messages.penpal.SmarterRepliesInput";
            evqs byteString = ((epim) evsnVarBuild).toByteString();
            evqdVar.copyOnWrite();
            ((evqe) evqdVar.instance).c = byteString;
            evqe evqeVar = (evqe) evqdVar.build();
            exsqVar.copyOnWrite();
            exsr exsrVar = (exsr) exsqVar.instance;
            evqeVar.getClass();
            exsrVar.c = evqeVar;
            exsrVar.b = 3;
            ejci ejciVar = (ejci) ejcfVar;
            eiju eijuVarI = eiju.g(ejciVar.a().b(ejciVar.b((exsr) exsqVar.build(), 3))).i(new eooz() { // from class: ejch
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    epio epioVar;
                    evqe evqeVarC = ejci.c((exte) obj);
                    if (evqeVarC != null) {
                        epioVar = (epio) evsn.parseFrom(epio.a, evqeVarC.c, evrr.a());
                    } else {
                        epioVar = null;
                    }
                    return eork.i(epioVar);
                }
            }, eoqg.a);
            vckVar.c = 1;
            objC = fdxs.c(eijuVarI, vckVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        epio epioVar = (epio) objC;
        if (epioVar == null) {
            epiw epiwVar = (epiw) epix.a.createBuilder();
            epiwVar.getClass();
            return epiy.a(epiwVar);
        }
        epiw epiwVar2 = (epiw) epix.a.createBuilder();
        epiwVar2.getClass();
        DesugarCollections.unmodifiableList(((epix) epiwVar2.instance).b).getClass();
        evtg evtgVar = epioVar.b;
        evtgVar.getClass();
        epiy.b(evtgVar, epiwVar2);
        int iC = eqqv.c(epioVar.c);
        epiy.c(iC != 0 ? iC : 1, epiwVar2);
        return epiy.a(epiwVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(ezdx ezdxVar, fcxy fcxyVar) throws Throwable {
        vcl vclVar;
        if (fcxyVar instanceof vcl) {
            vclVar = (vcl) fcxyVar;
            int i = vclVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                vclVar.c = i - Integer.MIN_VALUE;
            } else {
                vclVar = new vcl(this, fcxyVar);
            }
        }
        vcl vclVar2 = vclVar;
        Object objD = vclVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vclVar2.c;
        if (i2 == 0) {
            fctl.b(objD);
            ejcj ejcjVar = (ejcj) ((Optional) this.f.b()).get();
            int iLongValue = (int) ((Number) crbf.be.e()).longValue();
            int iLongValue2 = (int) ((Number) this.r.b()).longValue();
            cczi ccziVar = crbf.bf;
            Integer num = ((Number) ccziVar.e()).longValue() > 0 ? new Integer((int) ((Number) ccziVar.e()).longValue()) : null;
            vclVar2.c = 1;
            objD = ejcjVar.d(ezdxVar, iLongValue, iLongValue2, num, 10L, vclVar2);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        List<String> list = (List) objD;
        epiw epiwVar = (epiw) epix.a.createBuilder();
        epiwVar.getClass();
        DesugarCollections.unmodifiableList(((epix) epiwVar.instance).b).getClass();
        ArrayList arrayList = new ArrayList(fcva.p(list, 10));
        for (String str : list) {
            ezgh ezghVar = (ezgh) ezgi.a.createBuilder();
            ezghVar.getClass();
            ezgj ezgjVar = (ezgj) ezgk.a.createBuilder();
            ezgjVar.getClass();
            ezav.b(str, ezgjVar);
            ezau.d(ezav.a(ezgjVar), ezghVar);
            arrayList.add(ezau.a(ezghVar));
        }
        epiy.b(arrayList, epiwVar);
        epiy.c(2, epiwVar);
        return epiy.a(epiwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        if (r1 != r8) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00fa -> B:34:0x00fe). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(ezdx ezdxVar, long j, long j2, fcxy fcxyVar) throws Throwable {
        vcp vcpVar;
        fdci fdciVar;
        Object objC;
        Integer num;
        fdcg fdcgVar;
        long j3 = j;
        long j4 = j2;
        if (fcxyVar instanceof vcp) {
            vcpVar = (vcp) fcxyVar;
            int i = vcpVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                vcpVar.e = i - Integer.MIN_VALUE;
            } else {
                vcpVar = new vcp(this, fcxyVar);
            }
        }
        Object obj = vcpVar.c;
        Object obj2 = fcyl.a;
        int i2 = vcpVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            if (j3 <= 0 || j4 >= ezdxVar.b.size()) {
                return ezdxVar;
            }
            fdciVar = new fdci();
            fdciVar.a = ezdxVar;
            ezdx ezdxVar2 = (ezdx) fdciVar.a;
            vcpVar.f = fdciVar;
            vcpVar.a = j3;
            vcpVar.b = j4;
            vcpVar.e = 1;
            objC = c(ezdxVar2, vcpVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j5 = vcpVar.b;
                long j6 = vcpVar.a;
                fdcg fdcgVar2 = vcpVar.g;
                fdci fdciVar2 = vcpVar.f;
                fctl.b(obj);
                fdcg fdcgVar3 = fdcgVar2;
                j3 = j6;
                j4 = j5;
                fdcgVar3.a = ((ezdx) fdciVar2.a).b.size();
                fdci fdciVar3 = fdciVar2;
                fdcgVar = fdcgVar3;
                num = (Integer) obj;
                fdciVar = fdciVar3;
                if ((num != null ? num.intValue() : 0) > j3 || fdcgVar.a <= j4) {
                    return fdciVar.a;
                }
                ezdw ezdwVar = (ezdw) ((ezdx) fdciVar.a).toBuilder();
                ezdwVar.getClass();
                DesugarCollections.unmodifiableList(((ezdx) ezdwVar.instance).b).getClass();
                ezdwVar.copyOnWrite();
                ezdx ezdxVar3 = (ezdx) ezdwVar.instance;
                ezdx ezdxVar4 = ezdx.a;
                ezdxVar3.b = ezdx.emptyProtobufList();
                DesugarCollections.unmodifiableList(((ezdx) ezdwVar.instance).b).getClass();
                eyvx.b(((ezdx) fdciVar.a).b.subList(1, fdcgVar.a), ezdwVar);
                fdciVar.a = eyvx.a(ezdwVar);
                ezdx ezdxVar5 = (ezdx) fdciVar.a;
                vcpVar.f = fdciVar;
                vcpVar.g = fdcgVar;
                vcpVar.a = j3;
                vcpVar.b = j4;
                vcpVar.e = 2;
                Object objC2 = c(ezdxVar5, vcpVar);
                if (objC2 != obj2) {
                    fdci fdciVar4 = fdciVar;
                    obj = objC2;
                    fdcgVar3 = fdcgVar;
                    fdciVar2 = fdciVar4;
                    fdcgVar3.a = ((ezdx) fdciVar2.a).b.size();
                    fdci fdciVar32 = fdciVar2;
                    fdcgVar = fdcgVar3;
                    num = (Integer) obj;
                    fdciVar = fdciVar32;
                    if ((num != null ? num.intValue() : 0) > j3) {
                    }
                    return fdciVar.a;
                }
                return obj2;
            }
            long j7 = vcpVar.b;
            long j8 = vcpVar.a;
            fdci fdciVar5 = vcpVar.f;
            fctl.b(obj);
            fdciVar = fdciVar5;
            objC = obj;
            j3 = j8;
            j4 = j7;
        }
        num = (Integer) objC;
        fdcgVar = new fdcg();
        fdcgVar.a = ((ezdx) fdciVar.a).b.size();
        if ((num != null ? num.intValue() : 0) > j3) {
        }
        return fdciVar.a;
    }
}
