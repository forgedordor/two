package defpackage;

import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import j$.util.function.Consumer$CC;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csrb {
    public static final /* synthetic */ int f = 0;
    private static final ekrg g = ekrg.c("com/google/android/apps/messaging/shared/util/spam/tachyon/TachyonSpamGrpc");
    private static final cczi h = cdag.h(cdag.b, "send_raw_normalized_destination_for_group_member", true);
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcyh e;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final fcsu n;
    private final fcsu o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        cdag.x("tachyon_spam_grpc_send_protocol_for_enforcement_signal");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csrb(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcyh fcyhVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        fcyhVar.getClass();
        this.a = fcsuVar;
        this.i = fcsuVar2;
        this.j = fcsuVar3;
        this.b = fcsuVar4;
        this.k = fcsuVar5;
        this.l = fcsuVar6;
        this.c = fcsuVar7;
        this.d = fcsuVar8;
        this.m = fcsuVar9;
        this.n = fcsuVar10;
        this.o = fcsuVar11;
        this.e = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String m(String str, String str2) {
        str.getClass();
        str2.getClass();
        int i = elcz.a;
        return elcx.a.c(str2.concat(str), StandardCharsets.UTF_8).toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Object q(csrb csrbVar, felv felvVar, ParticipantsTable.BindData bindData, csoc csocVar, List list, csrn csrnVar, cspj cspjVar, eykc eykcVar, fcxy fcxyVar, int i) {
        return fdin.a(eicg.a(csrbVar.e), new csra(null, felvVar, bindData, csrbVar, csocVar, (i & 8) != 0 ? null : list, csrnVar, cspjVar, (i & 64) != 0 ? null : eykcVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final long r(long j) {
        return TimeUnit.SECONDS.toMillis(TimeUnit.MILLISECONDS.toSeconds(j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final ezto s(MessageCoreData messageCoreData, ezol ezolVar, ezol ezolVar2, String str, int i) {
        int iB = csqm.b(messageCoreData.d());
        eztn eztnVar = (eztn) ezto.a.createBuilder();
        eztnVar.getClass();
        final ezbb ezbbVar = new ezbb(eztnVar);
        ezolVar.getClass();
        eztn eztnVar2 = ezbbVar.a;
        eztnVar2.copyOnWrite();
        ezto eztoVar = (ezto) eztnVar2.instance;
        eztoVar.f = ezolVar;
        eztoVar.b |= 1;
        ezolVar2.getClass();
        eztnVar2.copyOnWrite();
        ezto eztoVar2 = (ezto) eztnVar2.instance;
        eztoVar2.g = ezolVar2;
        eztoVar2.b |= 2;
        evvp evvpVarA = cssu.a(r(messageCoreData.o()));
        evvpVarA.getClass();
        eztnVar2.copyOnWrite();
        ezto eztoVar3 = (ezto) eztnVar2.instance;
        eztoVar3.h = evvpVarA;
        eztoVar3.b |= 8;
        eztnVar2.copyOnWrite();
        ((ezto) eztnVar2.instance).j = felp.a(iB);
        if (messageCoreData.d() == 3) {
            messageCoreData.F().g(new Consumer() { // from class: csqk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    int i2 = csrb.f;
                    String strF = ((basd) obj).f();
                    eztn eztnVar3 = ezbbVar.a;
                    eztnVar3.copyOnWrite();
                    ezto eztoVar4 = (ezto) eztnVar3.instance;
                    ezto eztoVar5 = ezto.a;
                    eztoVar4.e = strF;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        if (str != null) {
            eztnVar2.copyOnWrite();
            ezto eztoVar4 = (ezto) eztnVar2.instance;
            eztoVar4.c = 8;
            eztoVar4.d = str;
        }
        eztnVar2.copyOnWrite();
        ((ezto) eztnVar2.instance).i = i - 2;
        evsn evsnVarBuild = eztnVar2.build();
        evsnVarBuild.getClass();
        return (ezto) evsnVarBuild;
    }

    /* JADX DEBUG: Class process forced to load method for inline: eymt.a(ezok):ezol */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ezol a(String str) {
        felm felmVar;
        ezok ezokVar = (ezok) ezol.a.createBuilder();
        ezokVar.getClass();
        cqce cqceVar = cmvy.a;
        if (alwh.i(str)) {
            felmVar = felm.EMAIL;
        } else {
            fcsu fcsuVar = this.i;
            felmVar = alwh.k(str) ? felm.SHORT_CODE : ((cmvy) fcsuVar.b()).g(str) ? felm.PHONE_NUMBER : felm.NOT_KNOWN;
        }
        eymt.d(felmVar, ezokVar);
        if (str == null) {
            str = "-1";
        }
        eymt.c(str, ezokVar);
        eymt.b("Bugle", ezokVar);
        return eymt.a(ezokVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ezpp b() {
        ezpo ezpoVarA = ((cenj) this.k.b()).a("Bugle");
        ezpp ezppVar = (ezpp) ezpoVarA.instance;
        String str = ezppVar.c;
        str.getClass();
        ezol ezolVar = ezppVar.h;
        if (ezolVar == null) {
            ezolVar = ezol.a;
        }
        if (ezolVar == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (str.length() <= 0) {
            throw new IllegalStateException("Check failed.");
        }
        evsn evsnVarBuild = ezpoVarA.build();
        evsnVarBuild.getClass();
        return (ezpp) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(boolean z, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.e), new csqp(null, this, z), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(String str, fcxy fcxyVar) {
        return ((csrc) this.c.b()).b(ceoy.b(str), "tachyon_registration", fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object e(ezsn ezsnVar, String str, eykc eykcVar, fcxy fcxyVar) {
        csrc csrcVar = (csrc) this.c.b();
        evvp evvpVar = ezsnVar.f;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        evvpVar.getClass();
        String strValueOf = String.valueOf(evxd.d(evvpVar).toEpochMilli());
        fcti[] fctiVarArr = new fcti[4];
        felv felvVarB = felv.b(ezsnVar.c);
        if (felvVarB == null) {
            felvVarB = felv.UNRECOGNIZED;
        }
        fcti fctiVar = new fcti(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, m(strValueOf, felvVarB.name()));
        int i = 0;
        fctiVarArr[0] = fctiVar;
        ezol ezolVar = ezsnVar.d;
        if (ezolVar == null) {
            ezolVar = ezol.a;
        }
        String str2 = ezolVar.c;
        str2.getClass();
        fctiVarArr[1] = new fcti("reported_id", m(strValueOf, str2));
        fctiVarArr[2] = new fcti("reporter_id", m(strValueOf, str));
        fctiVarArr[3] = new fcti("salt", m(strValueOf, ""));
        Map mapH = fcwa.h(fctiVarArr);
        felv felvVarB2 = felv.b(ezsnVar.c);
        if (felvVarB2 == null) {
            felvVarB2 = felv.UNRECOGNIZED;
        }
        if (felvVarB2 == felv.USER_MARKED_AS_SPAM) {
            for (ezto eztoVar : ezsnVar.e) {
                int i2 = i + 1;
                String strG = a.g(i, "content_");
                ezol ezolVar2 = eztoVar.f;
                if (ezolVar2 == null) {
                    ezolVar2 = ezol.a;
                }
                mapH.put(strG, m(strValueOf, a.q(eztoVar.c == 8 ? (String) eztoVar.d : "", ezolVar2.c, ":")));
                i = i2;
            }
        }
        if ((ezsnVar.b & 64) != 0) {
            ezol ezolVar3 = ezsnVar.j;
            if (ezolVar3 == null) {
                ezolVar3 = ezol.a;
            }
            if (!fdbq.f(ezolVar3.c, "")) {
                ezol ezolVar4 = ezsnVar.j;
                if (ezolVar4 == null) {
                    ezolVar4 = ezol.a;
                }
                String str3 = ezolVar4.c;
                str3.getClass();
                mapH.put("group_id", m(strValueOf, str3));
            }
        }
        if (eykcVar != null) {
            int iA = csqm.a(eykcVar);
            mapH.put("enforcement_action_type", m(strValueOf, iA != 2 ? iA != 3 ? "ALLOWLIST" : "SPAM_FOLDER" : "SHOW_WARNING"));
        }
        return csrcVar.b(mapH, "tachyon_spam_signal", fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(eztc eztcVar, fcxy fcxyVar) throws Throwable {
        csqs csqsVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof csqs) {
            csqsVar = (csqs) fcxyVar;
            int i = csqsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csqsVar.c = i - Integer.MIN_VALUE;
            } else {
                csqsVar = new csqs(this, fcxyVar);
            }
        }
        Object obj = csqsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csqsVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = csqsVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        if (!eicg.b(csqsVar.u())) {
            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
        }
        eieu eieuVarH = eiiy.h("TachyonSpamGrpc#getUrlSpamState#fetchFuzzyMatchingTemplates");
        try {
            eyjy eyjyVarA = ((csqj) this.a.b()).a();
            if (eyjyVarA == null) {
                fczl.a(eieuVarH, null);
                return null;
            }
            ezpp ezppVarB = b();
            csrc csrcVar = (csrc) this.c.b();
            eztb eztbVar = (eztb) eztcVar.toBuilder();
            eztbVar.copyOnWrite();
            eztc eztcVar2 = (eztc) eztbVar.instance;
            eztcVar2.e = ezppVarB;
            eztcVar2.b |= 1;
            evsn evsnVarBuild = eztbVar.build();
            evsnVarBuild.getClass();
            csqsVar.d = eieuVarH;
            csqsVar.c = 1;
            Object objC = csrcVar.c(eyjyVarA, (eztc) evsnVarBuild, csqsVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            obj = objC;
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarH;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(boolean z, fcxy fcxyVar) throws Throwable {
        csqt csqtVar;
        String str;
        if (fcxyVar instanceof csqt) {
            csqtVar = (csqt) fcxyVar;
            int i = csqtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csqtVar.c = i - Integer.MIN_VALUE;
            } else {
                csqtVar = new csqt(this, fcxyVar);
            }
        }
        Object objF = csqtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csqtVar.c;
        if (i2 == 0) {
            fctl.b(objF);
            if (z) {
                crzf crzfVar = (crzf) this.m.b();
                csqtVar.c = 1;
                objF = crzfVar.g(csqtVar);
            } else {
                crzf crzfVar2 = (crzf) this.m.b();
                csqtVar.c = 2;
                objF = crzfVar2.f(csqtVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objF);
            str = (String) objF;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
            str = (String) objF;
        }
        ezok ezokVar = (ezok) ezol.a.createBuilder();
        ezokVar.getClass();
        eymt.d(felm.OPAQUE_ID, ezokVar);
        eymt.c(str, ezokVar);
        eymt.b("Bugle", ezokVar);
        return eymt.a(ezokVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(boolean z, fcxy fcxyVar) throws Throwable {
        csqu csquVar;
        String str;
        if (fcxyVar instanceof csqu) {
            csquVar = (csqu) fcxyVar;
            int i = csquVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csquVar.c = i - Integer.MIN_VALUE;
            } else {
                csquVar = new csqu(this, fcxyVar);
            }
        }
        Object objF = csquVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csquVar.c;
        if (i2 == 0) {
            fctl.b(objF);
            if (z) {
                crzf crzfVar = (crzf) this.m.b();
                csquVar.c = 1;
                objF = crzfVar.g(csquVar);
            } else {
                crzf crzfVar2 = (crzf) this.m.b();
                csquVar.c = 2;
                objF = crzfVar2.f(csquVar);
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objF);
            str = (String) objF;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
            str = (String) objF;
        }
        ezpu ezpuVar = (ezpu) ezpx.a.createBuilder();
        ezpuVar.getClass();
        ezpv ezpvVar = (ezpv) ezpw.a.createBuilder();
        evqs evqsVarY = evqs.y(str, StandardCharsets.US_ASCII);
        ezpvVar.copyOnWrite();
        ((ezpw) ezpvVar.instance).b = evqsVarY;
        crzd crzdVar = crzf.b;
        Object objE = crzd.b.e();
        objE.getClass();
        int iIntValue = ((Number) objE).intValue();
        ezpvVar.copyOnWrite();
        ((ezpw) ezpvVar.instance).c = iIntValue;
        evsn evsnVarBuild = ezpvVar.build();
        evsnVarBuild.getClass();
        ezpuVar.copyOnWrite();
        ezpx ezpxVar = (ezpx) ezpuVar.instance;
        ezpxVar.c = (ezpw) evsnVarBuild;
        ezpxVar.b |= 1;
        evsn evsnVarBuild2 = ezpuVar.build();
        evsnVarBuild2.getClass();
        return (ezpx) evsnVarBuild2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(evyv evyvVar, ConversationIdType conversationIdType, MessageIdType messageIdType) {
        crzm crzmVarB = ((crzf) this.m.b()).b(conversationIdType, messageIdType);
        if (crzmVarB == null) {
            return;
        }
        evyn evynVar = (evyn) evyo.a.createBuilder();
        evynVar.getClass();
        String strM = crzmVarB.m();
        if (strM != null && strM.length() != 0) {
            crzd crzdVar = crzf.b;
            String strM2 = crzmVarB.m();
            strM2.getClass();
            evqs evqsVarA = crzdVar.a(strM2);
            evynVar.copyOnWrite();
            evyo evyoVar = (evyo) evynVar.instance;
            evyoVar.b |= 2;
            evyoVar.d = evqsVarA;
        }
        String strN = crzmVarB.n();
        if (strN != null && strN.length() != 0) {
            crzd crzdVar2 = crzf.b;
            String strN2 = crzmVarB.n();
            strN2.getClass();
            evqs evqsVarA2 = crzdVar2.a(strN2);
            evynVar.copyOnWrite();
            evyo evyoVar2 = (evyo) evynVar.instance;
            evyoVar2.b |= 1;
            evyoVar2.c = evqsVarA2;
        }
        evyo evyoVar3 = (evyo) evynVar.build();
        evyvVar.copyOnWrite();
        evyx evyxVar = (evyx) evyvVar.instance;
        evyx evyxVar2 = evyx.a;
        evyoVar3.getClass();
        evyxVar.n = evyoVar3;
        evyxVar.b |= 2048;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(evyv evyvVar, ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        csqn csqnVar;
        cspf cspfVarA;
        if (fcxyVar instanceof csqn) {
            csqnVar = (csqn) fcxyVar;
            int i = csqnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csqnVar.c = i - Integer.MIN_VALUE;
            } else {
                csqnVar = new csqn(this, fcxyVar);
            }
        }
        Object objC = csqnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csqnVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            cczi ccziVar = crtr.a;
            if (!((Boolean) ((cczi) crtr.W.get()).e()).booleanValue() || (cspfVarA = ((cspg) this.o.b()).a(conversationIdType)) == null) {
                return evyvVar;
            }
            fdkf fdkfVarF = cspfVarA.f();
            csqnVar.d = evyvVar;
            csqnVar.c = 1;
            objC = fdkfVarF.c(csqnVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            evyvVar = csqnVar.d;
            fctl.b(objC);
        }
        List list = (List) objC;
        int size = list.size();
        evyvVar.copyOnWrite();
        evyx evyxVar = (evyx) evyvVar.instance;
        evyx evyxVar2 = evyx.a;
        evyxVar.b |= 64;
        evyxVar.h = size;
        int i3 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((csoc) it.next()).i() && (i3 = i3 + 1) < 0) {
                    fcva.l();
                }
            }
        }
        evyvVar.copyOnWrite();
        evyx evyxVar3 = (evyx) evyvVar.instance;
        evyxVar3.b |= 128;
        evyxVar3.i = i3;
        return evyvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(evyv evyvVar) {
        String strS = ((crny) this.n.b()).j().s();
        strS.getClass();
        if (strS.length() > 0) {
            evyl evylVar = (evyl) evym.a.createBuilder();
            String strD = ejuf.d(strS);
            strD.getClass();
            evylVar.copyOnWrite();
            evym evymVar = (evym) evylVar.instance;
            evymVar.b |= 1;
            evymVar.c = strD;
            evyvVar.copyOnWrite();
            evyx evyxVar = (evyx) evyvVar.instance;
            evym evymVar2 = (evym) evylVar.build();
            evyx evyxVar2 = evyx.a;
            evymVar2.getClass();
            evyxVar.f = evymVar2;
            evyxVar.b |= 8;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v23, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(felv felvVar, ParticipantsTable.BindData bindData, csoc csocVar, List list, csrn csrnVar, ezol ezolVar, ezol ezolVar2, cspj cspjVar, eykc eykcVar, Integer num, fcxy fcxyVar) throws Throwable {
        csqo csqoVar;
        int i;
        int i2;
        felv felvVar2;
        ParticipantsTable.BindData bindData2;
        Object obj;
        List list2;
        ezol ezolVar3;
        eykc eykcVar2;
        csrn csrnVar2;
        evyv evyvVar;
        ezol ezolVar4;
        ezol ezolVar5;
        ezsm ezsmVar;
        felv felvVar3;
        Object obj2;
        int i3;
        ezol ezolVarA;
        int i4;
        Iterator it;
        String str;
        int i5;
        csrb csrbVar = this;
        if (fcxyVar instanceof csqo) {
            csqoVar = (csqo) fcxyVar;
            int i6 = csqoVar.f;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                csqoVar.f = i6 - Integer.MIN_VALUE;
            } else {
                csqoVar = new csqo(csrbVar, fcxyVar);
            }
        }
        Object obj3 = csqoVar.d;
        fcyl fcylVar = fcyl.a;
        int i7 = csqoVar.f;
        int i8 = 2;
        if (i7 == 0) {
            fctl.b(obj3);
            ezsm ezsmVar2 = (ezsm) ezsn.a.createBuilder();
            ezsmVar2.copyOnWrite();
            ((ezsn) ezsmVar2.instance).c = felvVar.a();
            ezsmVar2.copyOnWrite();
            ezsn ezsnVar = (ezsn) ezsmVar2.instance;
            ezolVar2.getClass();
            ezsnVar.d = ezolVar2;
            ezsnVar.b |= 1;
            if (num != null) {
                int iB = csqm.b(num.intValue());
                ezsmVar2.copyOnWrite();
                ((ezsn) ezsmVar2.instance).g = felp.a(iB);
            }
            evyv evyvVar2 = (evyv) evyx.a.createBuilder();
            int i9 = csrnVar.f;
            evyvVar2.copyOnWrite();
            evyx evyxVar = (evyx) evyvVar2.instance;
            evyxVar.b |= 2;
            evyxVar.d = i9;
            int i10 = csrnVar.e;
            evyvVar2.copyOnWrite();
            evyx evyxVar2 = (evyx) evyvVar2.instance;
            evyxVar2.b |= 1;
            evyxVar2.c = i10;
            int i11 = csrnVar.g;
            evyvVar2.copyOnWrite();
            evyx evyxVar3 = (evyx) evyvVar2.instance;
            evyxVar3.b |= 4;
            evyxVar3.e = i11;
            List<csnw> list3 = csrnVar.d;
            ArrayList arrayList = new ArrayList();
            for (csnw csnwVar : list3) {
                evyt evytVar = (evyt) evyu.a.createBuilder();
                int i12 = i8;
                String str2 = csnwVar.d;
                evytVar.copyOnWrite();
                evyu evyuVar = (evyu) evytVar.instance;
                evyuVar.b |= 2;
                evyuVar.d = str2;
                csdl csdlVar = csnwVar.a;
                switch (csdlVar.ordinal()) {
                    case 0:
                    case 1:
                        i3 = 1;
                        break;
                    case 2:
                        i3 = i12;
                        break;
                    case 3:
                        i3 = 3;
                        break;
                    case 4:
                        i3 = 4;
                        break;
                    case 5:
                        i3 = 5;
                        break;
                    case 6:
                        i3 = 6;
                        break;
                    case 7:
                        i3 = 7;
                        break;
                    case 8:
                        i3 = 8;
                        break;
                    case 9:
                        i3 = 9;
                        break;
                    case 10:
                        i3 = 10;
                        break;
                    case 11:
                        i3 = 11;
                        break;
                    default:
                        Objects.toString(csdlVar);
                        throw new IllegalStateException(csdlVar.toString().concat(" unsupported for AbuseMechanism"));
                }
                evytVar.copyOnWrite();
                evyu evyuVar2 = (evyu) evytVar.instance;
                evyuVar2.c = i3 - 1;
                evyuVar2.b |= 1;
                arrayList.add(evytVar.build());
                i8 = i12;
            }
            i = i8;
            i2 = 3;
            evyvVar2.copyOnWrite();
            evyx evyxVar4 = (evyx) evyvVar2.instance;
            evtg evtgVar = evyxVar4.l;
            if (!evtgVar.c()) {
                evyxVar4.l = evsn.mutableCopy(evtgVar);
            }
            evpz.addAll(arrayList, evyxVar4.l);
            boolean z = csrnVar.a;
            evyvVar2.copyOnWrite();
            evyx evyxVar5 = (evyx) evyvVar2.instance;
            evyxVar5.b |= 32;
            evyxVar5.g = z;
            long j = csrnVar.b;
            if (j > 0) {
                long jR = r(j);
                evyvVar2.copyOnWrite();
                evyx evyxVar6 = (evyx) evyvVar2.instance;
                evyxVar6.b |= 256;
                evyxVar6.j = jR;
            }
            long j2 = csrnVar.c;
            if (j2 > 0) {
                long jR2 = r(j2);
                evyvVar2.copyOnWrite();
                evyx evyxVar7 = (evyx) evyvVar2.instance;
                evyxVar7.b |= 512;
                evyxVar7.k = jR2;
            }
            csrbVar.k(evyvVar2);
            if (cspjVar != null) {
                MessageIdType messageIdType = cspjVar.c;
                ConversationIdType conversationIdType = cspjVar.e;
                csrbVar.i(evyvVar2, conversationIdType, messageIdType);
                felvVar2 = felvVar;
                csqoVar.g = felvVar2;
                bindData2 = bindData;
                csqoVar.a = bindData2;
                obj = csocVar;
                csqoVar.b = obj;
                list2 = list;
                csqoVar.c = list2;
                csqoVar.h = csrnVar;
                ezolVar3 = ezolVar;
                csqoVar.i = ezolVar3;
                csqoVar.j = ezolVar2;
                eykcVar2 = eykcVar;
                csqoVar.k = eykcVar2;
                csqoVar.l = ezsmVar2;
                csqoVar.m = evyvVar2;
                csqoVar.f = 1;
                if (csrbVar.j(evyvVar2, conversationIdType, csqoVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                felvVar2 = felvVar;
                bindData2 = bindData;
                obj = csocVar;
                list2 = list;
                ezolVar3 = ezolVar;
                eykcVar2 = eykcVar;
            }
            ezol ezolVar6 = ezolVar3;
            csrnVar2 = csrnVar;
            evyvVar = evyvVar2;
            ezolVar4 = ezolVar6;
            ezolVar5 = ezolVar2;
            ezsmVar = ezsmVar2;
            felvVar3 = felvVar2;
            obj2 = bindData2;
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            evyvVar = csqoVar.m;
            ezsmVar = csqoVar.l;
            eykc eykcVar3 = csqoVar.k;
            ezolVar5 = csqoVar.j;
            ezolVar4 = csqoVar.i;
            csrnVar2 = csqoVar.h;
            Object obj4 = csqoVar.c;
            Object obj5 = csqoVar.b;
            obj2 = csqoVar.a;
            felvVar3 = csqoVar.g;
            fctl.b(obj3);
            i = 2;
            list2 = obj4;
            obj = obj5;
            i2 = 3;
            eykcVar2 = eykcVar3;
        }
        if (eykcVar2 != null) {
            int iA = csqm.a(eykcVar2);
            evyvVar.copyOnWrite();
            evyx evyxVar8 = (evyx) evyvVar.instance;
            evyx evyxVar9 = evyx.a;
            evyxVar8.m = iA - 1;
            evyxVar8.b |= 1024;
        }
        String str3 = csrnVar2.i;
        if (csrnVar2.h > 1 || !TextUtils.isEmpty(str3)) {
            ezok ezokVar = (ezok) ezol.a.createBuilder();
            ezokVar.getClass();
            eymt.b("Bugle", ezokVar);
            eymt.d(felm.GROUP_ID, ezokVar);
            if (str3.length() > 0) {
                eymt.c(str3, ezokVar);
            }
            ezol ezolVarA2 = eymt.a(ezokVar);
            ezsmVar.copyOnWrite();
            ezsn ezsnVar2 = (ezsn) ezsmVar.instance;
            ezsn ezsnVar3 = ezsn.a;
            ezsnVar2.j = ezolVarA2;
            ezsnVar2.b |= 64;
        }
        evvp evvpVarA = cssu.a(((cogw) csrbVar.b.b()).f().toEpochMilli());
        ezsmVar.copyOnWrite();
        ezsn ezsnVar4 = (ezsn) ezsmVar.instance;
        ezsn ezsnVar5 = ezsn.a;
        evvpVarA.getClass();
        ezsnVar4.f = evvpVarA;
        ezsnVar4.b |= 2;
        ezsmVar.copyOnWrite();
        ((ezsn) ezsmVar.instance).i = felg.a(i2);
        evqs byteString = ((evyx) evyvVar.build()).toByteString();
        ezsmVar.copyOnWrite();
        ((ezsn) ezsmVar.instance).h = byteString;
        if (felvVar3 == felv.USER_MARKED_AS_SPAM && list2 != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                MessageCoreData messageCoreData = (MessageCoreData) it2.next();
                String strAA = ((Boolean) crtr.P.e()).booleanValue() ? messageCoreData.aA() : messageCoreData.as();
                String strAB = messageCoreData.aB();
                String str4 = null;
                if ((obj != null && csds.a().booleanValue() && fdbq.f(((cspo) obj).a, strAB)) || fdbq.f(((ParticipantsTable.BindData) obj2).R(), strAB)) {
                    ezolVarA = ezolVar5;
                } else if (((Boolean) h.e()).booleanValue()) {
                    ParticipantsTable.BindData bindDataB = ((bbca) csrbVar.l.b()).b(strAB);
                    ezolVarA = bindDataB == null ? csrbVar.a(null) : csrbVar.a(bindDataB.T());
                } else {
                    ezok ezokVar2 = (ezok) ezol.a.createBuilder();
                    ezokVar2.getClass();
                    eymt.d(felm.OPAQUE_ID, ezokVar2);
                    eymt.c(String.valueOf(((aika) csrbVar.j.b()).c(strAB)), ezokVar2);
                    eymt.b("Bugle", ezokVar2);
                    ezolVarA = eymt.a(ezokVar2);
                }
                if (strAA == null || strAA.length() == 0) {
                    i4 = i2;
                } else {
                    i4 = i2;
                    arrayList2.add(s(messageCoreData, ezolVarA, ezolVar4, strAA, i4));
                }
                if (messageCoreData.cl()) {
                    for (MessagePartCoreData messagePartCoreData : messageCoreData.M()) {
                        if (messagePartCoreData.aX()) {
                            messagePartCoreData.getClass();
                            if (messagePartCoreData.bk() || messagePartCoreData.bo()) {
                                it = it2;
                                str = str4;
                                i5 = 7;
                            } else if (messagePartCoreData.bl()) {
                                it = it2;
                                str = str4;
                                i5 = 8;
                            } else {
                                ekrw ekrwVarH = g.h();
                                ekrwVarH.X(eksq.a, "BugleSpam");
                                it = it2;
                                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/tachyon/TachyonSpamGrpc", "getContentType", 871, "TachyonSpamGrpc.kt")).t("Spam reporting: unable to add content type, content type: %s", messagePartCoreData.L() == null ? "unknown type" : messagePartCoreData.L());
                                i5 = i;
                                str = null;
                            }
                            arrayList2.add(s(messageCoreData, ezolVarA, ezolVar4, str, i5));
                            str4 = str;
                            i4 = 3;
                            it2 = it;
                        }
                    }
                }
                csrbVar = this;
                i2 = i4;
            }
            ezsmVar.copyOnWrite();
            ezsn ezsnVar6 = (ezsn) ezsmVar.instance;
            evtg evtgVar2 = ezsnVar6.e;
            if (!evtgVar2.c()) {
                ezsnVar6.e = evsn.mutableCopy(evtgVar2);
            }
            evpz.addAll(arrayList2, ezsnVar6.e);
        }
        evsn evsnVarBuild = ezsmVar.build();
        evsnVarBuild.getClass();
        return evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(ParticipantsTable.BindData bindData, csrn csrnVar, eykc eykcVar, cspj cspjVar, fcxy fcxyVar) throws Throwable {
        csqy csqyVar;
        if (fcxyVar instanceof csqy) {
            csqyVar = (csqy) fcxyVar;
            int i = csqyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csqyVar.c = i - Integer.MIN_VALUE;
            } else {
                csqyVar = new csqy(this, fcxyVar);
            }
        }
        csqy csqyVar2 = csqyVar;
        Object objQ = csqyVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csqyVar2.c;
        if (i2 == 0) {
            fctl.b(objQ);
            felv felvVar = felv.DEVICE_SPAM_SIGNAL;
            csqyVar2.c = 1;
            objQ = q(this, felvVar, bindData, null, null, csrnVar, cspjVar, eykcVar, csqyVar2, 8);
            if (objQ == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objQ);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(csoc csocVar, csrn csrnVar, eykc eykcVar, cspj cspjVar, fcxy fcxyVar) throws Throwable {
        csqz csqzVar;
        if (fcxyVar instanceof csqz) {
            csqzVar = (csqz) fcxyVar;
            int i = csqzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csqzVar.c = i - Integer.MIN_VALUE;
            } else {
                csqzVar = new csqz(this, fcxyVar);
            }
        }
        csqz csqzVar2 = csqzVar;
        Object objQ = csqzVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csqzVar2.c;
        if (i2 == 0) {
            fctl.b(objQ);
            csocVar.l();
            ParticipantsTable.BindData bindDataB = ((bbca) this.l.b()).b(csocVar.l().a);
            if (bindDataB == null) {
                return fctx.a;
            }
            felv felvVar = felv.DEVICE_SPAM_SIGNAL;
            csqzVar2.c = 1;
            objQ = q(this, felvVar, bindDataB, csocVar, null, csrnVar, cspjVar, eykcVar, csqzVar2, 8);
            if (objQ == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objQ);
        }
        return fctx.a;
    }
}
