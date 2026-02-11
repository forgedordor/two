package defpackage;

import android.text.TextUtils;
import com.android.vcard.VCardConstants;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.TreeMap;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzdv extends fcyz implements fdat {
    int a;
    final /* synthetic */ bzdx b;
    final /* synthetic */ cprt c;
    final /* synthetic */ bnar d;
    final /* synthetic */ boolean e;
    Object f;
    Object g;
    Object h;
    private /* synthetic */ Object i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzdv(fcxy fcxyVar, bzdx bzdxVar, cprt cprtVar, bnar bnarVar, boolean z) {
        super(2, fcxyVar);
        this.b = bzdxVar;
        this.c = cprtVar;
        this.d = bnarVar;
        this.e = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bzdv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v21, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0042  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0070 -> B:14:0x0073). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cpts cptsVarA;
        cpth cpltVar;
        Iterator it;
        boolean z;
        cpts cptsVar;
        TreeMap treeMap;
        eqnc eqncVar;
        bojh bojhVar;
        String strAl;
        eplh eplhVarB;
        epll epllVarC;
        fcyl fcylVar = fcyl.a;
        if (this.a == 0) {
            fctl.b(obj);
            bzdx bzdxVar = this.b;
            cprt cprtVar = this.c;
            cptsVarA = bzdxVar.b.a(cprtVar, this.d);
            cpltVar = new cplt();
            it = cprtVar.a().M().iterator();
            while (it.hasNext()) {
            }
            cptsVarA.b(cpltVar.a());
            cptsVarA.getClass();
            z = this.e;
            ejwl.l(!ecem.g());
            eqnr eqnrVar = (eqnr) eqns.a.createBuilder();
            cptsVar = cptsVarA;
            eqnu eqnuVarF = cptsVar.f();
            eqnu eqnuVarE = cptsVar.e();
            treeMap = new TreeMap();
            treeMap.put(Integer.valueOf(cpts.c(cptl.OBJECT_PAYLOAD_PART_ENCRYPTED_FREQ_CHANGED)), eqnuVarE);
            treeMap.put(Integer.valueOf(cpts.c(cptl.OBJECT_PAYLOAD_PART_ENCRYPTED_RARELY_CHANGED)), eqnuVarF);
            if (cptsVar.c.a()) {
                treeMap.put(Integer.valueOf(cpts.c(cptl.OBJECT_PAYLOAD_PART_ADDITIONAL_FIELDS)), cptsVar.d());
            }
            Collection collectionValues = treeMap.values();
            eqnrVar.copyOnWrite();
            eqns eqnsVar = (eqns) eqnrVar.instance;
            eqnsVar.a();
            evpz.addAll(collectionValues, eqnsVar.b);
            eqns eqnsVar2 = (eqns) eqnrVar.build();
            eqncVar = (eqnc) eqnd.a.createBuilder();
            eqncVar.copyOnWrite();
            eqnd eqndVar = (eqnd) eqncVar.instance;
            eqnsVar2.getClass();
            eqndVar.i = eqnsVar2;
            eqndVar.b |= 4;
            eqncVar.copyOnWrite();
            ((eqnd) eqncVar.instance).e = eqnh.a(3);
            eqncVar.copyOnWrite();
            ((eqnd) eqncVar.instance).d = "inbox";
            eqncVar.b(VCardConstants.PROPERTY_SOURCE, "MESSAGES");
            if (cpyl.a()) {
                MessageCoreData messageCoreData = cptsVar.b;
                eqncVar.b("STATUS", String.valueOf(messageCoreData.k()));
                eplhVarB = cptt.b(messageCoreData.d());
                if (eplhVarB != null) {
                }
                epllVarC = cptt.c(messageCoreData.b());
                if (epllVarC != null) {
                    eqncVar.b("PRIORITY", String.valueOf(epllVarC.a()));
                }
                eqncVar.b("ERROR", String.valueOf(messageCoreData.j()));
                eqncVar.b("PARTS_COUNT", String.valueOf(messageCoreData.M().size()));
                if (z) {
                }
            }
            bojhVar = cptsVar.d;
            if (bojhVar != null) {
            }
            MessageCoreData messageCoreData2 = cptsVar.b;
            strAl = messageCoreData2.al();
            if (!TextUtils.isEmpty(strAl)) {
            }
            long jO = messageCoreData2.o();
            eqmk eqmkVar = (eqmk) eqml.a.createBuilder();
            evvo evvoVar = (evvo) evvp.a.createBuilder();
            long jRound = Math.round((jO / 1000.0d) / 3600.0d) * 3600;
            evvoVar.copyOnWrite();
            ((evvp) evvoVar.instance).b = jRound;
            evvp evvpVar = (evvp) evvoVar.build();
            eqmkVar.copyOnWrite();
            eqml eqmlVar = (eqml) eqmkVar.instance;
            evvpVar.getClass();
            eqmlVar.c = evvpVar;
            eqmlVar.b |= 1;
            eqmkVar.copyOnWrite();
            ((eqml) eqmkVar.instance).e = 2;
            eqmkVar.copyOnWrite();
            ((eqml) eqmkVar.instance).d = 5;
            eqml eqmlVar2 = (eqml) eqmkVar.build();
            eqncVar.copyOnWrite();
            eqnd eqndVar2 = (eqnd) eqncVar.instance;
            eqmlVar2.getClass();
            eqndVar2.f = eqmlVar2;
            eqndVar2.b |= 1;
            String strAk = messageCoreData2.ak();
            String.format(Locale.US, "CorrelationId of message is not set. Message id = %s", messageCoreData2.C());
            strAk.getClass();
            eqncVar.copyOnWrite();
            ((eqnd) eqncVar.instance).k = strAk;
            return (eqnd) eqncVar.build();
        }
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.f;
        cpltVar = (cpth) this.i;
        fctl.b(obj);
        MessagePartCoreData messagePartCoreData = obj2;
        Iterator it2 = obj3;
        cpts cptsVar2 = obj4;
        String strW = messagePartCoreData.W();
        cplv cplvVar = new cplv();
        cplvVar.a = (evqs) obj;
        cpltVar.c(strW, cplvVar.a());
        it = it2;
        cptsVarA = cptsVar2;
        while (it.hasNext()) {
            MessagePartCoreData messagePartCoreData2 = (MessagePartCoreData) it.next();
            if (messagePartCoreData2.bj()) {
                eiju eijuVarE = ((cehg) this.b.c.b()).e(messagePartCoreData2);
                eijuVarE.getClass();
                this.i = cpltVar;
                this.f = cptsVarA;
                this.g = it;
                this.h = messagePartCoreData2;
                this.a = 1;
                Object objC = fdxs.c(eijuVarE, this);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                messagePartCoreData = messagePartCoreData2;
                obj = objC;
                it2 = it;
                cptsVar2 = cptsVarA;
                String strW2 = messagePartCoreData.W();
                cplv cplvVar2 = new cplv();
                cplvVar2.a = (evqs) obj;
                cpltVar.c(strW2, cplvVar2.a());
                it = it2;
                cptsVarA = cptsVar2;
                while (it.hasNext()) {
                }
            }
        }
        cptsVarA.b(cpltVar.a());
        cptsVarA.getClass();
        z = this.e;
        ejwl.l(!ecem.g());
        eqnr eqnrVar2 = (eqnr) eqns.a.createBuilder();
        cptsVar = cptsVarA;
        eqnu eqnuVarF2 = cptsVar.f();
        eqnu eqnuVarE2 = cptsVar.e();
        treeMap = new TreeMap();
        treeMap.put(Integer.valueOf(cpts.c(cptl.OBJECT_PAYLOAD_PART_ENCRYPTED_FREQ_CHANGED)), eqnuVarE2);
        treeMap.put(Integer.valueOf(cpts.c(cptl.OBJECT_PAYLOAD_PART_ENCRYPTED_RARELY_CHANGED)), eqnuVarF2);
        if (cptsVar.c.a() && cpyl.a()) {
            treeMap.put(Integer.valueOf(cpts.c(cptl.OBJECT_PAYLOAD_PART_ADDITIONAL_FIELDS)), cptsVar.d());
        }
        Collection collectionValues2 = treeMap.values();
        eqnrVar2.copyOnWrite();
        eqns eqnsVar3 = (eqns) eqnrVar2.instance;
        eqnsVar3.a();
        evpz.addAll(collectionValues2, eqnsVar3.b);
        eqns eqnsVar22 = (eqns) eqnrVar2.build();
        eqncVar = (eqnc) eqnd.a.createBuilder();
        eqncVar.copyOnWrite();
        eqnd eqndVar3 = (eqnd) eqncVar.instance;
        eqnsVar22.getClass();
        eqndVar3.i = eqnsVar22;
        eqndVar3.b |= 4;
        eqncVar.copyOnWrite();
        ((eqnd) eqncVar.instance).e = eqnh.a(3);
        eqncVar.copyOnWrite();
        ((eqnd) eqncVar.instance).d = "inbox";
        eqncVar.b(VCardConstants.PROPERTY_SOURCE, "MESSAGES");
        if (cpyl.a() && ((Boolean) ((cczi) cpyl.s.get()).e()).booleanValue()) {
            MessageCoreData messageCoreData3 = cptsVar.b;
            eqncVar.b("STATUS", String.valueOf(messageCoreData3.k()));
            eplhVarB = cptt.b(messageCoreData3.d());
            if (eplhVarB != null) {
                eqncVar.b(VCardConstants.PARAM_TYPE, String.valueOf(eplhVarB.a()));
            }
            epllVarC = cptt.c(messageCoreData3.b());
            if (epllVarC != null && !epll.PRIORITY_NORMAL.equals(epllVarC)) {
                eqncVar.b("PRIORITY", String.valueOf(epllVarC.a()));
            }
            eqncVar.b("ERROR", String.valueOf(messageCoreData3.j()));
            eqncVar.b("PARTS_COUNT", String.valueOf(messageCoreData3.M().size()));
            if (z) {
                eqncVar.b("CREATED_BY", "Bugle");
            }
        }
        bojhVar = cptsVar.d;
        if (bojhVar != null) {
            String strS = bojhVar.S();
            if (TextUtils.isEmpty(strS)) {
                cpts.k(bojhVar.C().a(), 2);
            } else {
                eqncVar.copyOnWrite();
                eqnd eqndVar4 = (eqnd) eqncVar.instance;
                strS.getClass();
                eqndVar4.m = strS;
            }
        }
        MessageCoreData messageCoreData22 = cptsVar.b;
        strAl = messageCoreData22.al();
        if (!TextUtils.isEmpty(strAl)) {
            eqncVar.copyOnWrite();
            eqnd eqndVar5 = (eqnd) eqncVar.instance;
            strAl.getClass();
            eqndVar5.c = strAl;
        }
        long jO2 = messageCoreData22.o();
        eqmk eqmkVar2 = (eqmk) eqml.a.createBuilder();
        evvo evvoVar2 = (evvo) evvp.a.createBuilder();
        long jRound2 = Math.round((jO2 / 1000.0d) / 3600.0d) * 3600;
        evvoVar2.copyOnWrite();
        ((evvp) evvoVar2.instance).b = jRound2;
        evvp evvpVar2 = (evvp) evvoVar2.build();
        eqmkVar2.copyOnWrite();
        eqml eqmlVar3 = (eqml) eqmkVar2.instance;
        evvpVar2.getClass();
        eqmlVar3.c = evvpVar2;
        eqmlVar3.b |= 1;
        eqmkVar2.copyOnWrite();
        ((eqml) eqmkVar2.instance).e = 2;
        eqmkVar2.copyOnWrite();
        ((eqml) eqmkVar2.instance).d = 5;
        eqml eqmlVar22 = (eqml) eqmkVar2.build();
        eqncVar.copyOnWrite();
        eqnd eqndVar22 = (eqnd) eqncVar.instance;
        eqmlVar22.getClass();
        eqndVar22.f = eqmlVar22;
        eqndVar22.b |= 1;
        String strAk2 = messageCoreData22.ak();
        String.format(Locale.US, "CorrelationId of message is not set. Message id = %s", messageCoreData22.C());
        strAk2.getClass();
        eqncVar.copyOnWrite();
        ((eqnd) eqncVar.instance).k = strAk2;
        return (eqnd) eqncVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        bzdv bzdvVar = new bzdv(fcxyVar, this.b, this.c, this.d, this.e);
        bzdvVar.i = obj;
        return bzdvVar;
    }
}
