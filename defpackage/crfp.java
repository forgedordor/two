package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crfp extends fcyz implements fdat {
    int a;
    final /* synthetic */ crgd b;
    final /* synthetic */ MessageCoreData c;
    final /* synthetic */ List d;
    Object e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crfp(fcxy fcxyVar, crgd crgdVar, MessageCoreData messageCoreData, List list) {
        super(2, fcxyVar);
        this.b = crgdVar;
        this.c = messageCoreData;
        this.d = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((crfp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0080, code lost:
    
        if (r10 != r0) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01b6 A[LOOP:0: B:21:0x01b0->B:23:0x01b6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01fd  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ejqq ejqqVar;
        Set setAu;
        Object objC;
        Set set;
        Iterator it;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            crgd crgdVar = this.b;
            this.a = 1;
            crhm crhmVar = crgdVar.i;
            obj = fdin.a(eicg.a(crhmVar.a), new crhl(null, crhmVar), this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                Object obj2 = this.e;
                ejqqVar = (ejqq) this.f;
                fctl.b(obj);
                set = obj2;
                ezgm ezgmVar = (ezgm) obj;
                ezcx ezcxVar = (ezcx) ezcy.b.createBuilder();
                ezcxVar.copyOnWrite();
                ((ezcy) ezcxVar.instance).e = 1;
                crgd crgdVar2 = this.b;
                ezdx ezdxVarB = ((crbb) crgdVar2.a.b()).b(this.d, true, false);
                ezcxVar.copyOnWrite();
                ezcy ezcyVar = (ezcy) ezcxVar.instance;
                ezcyVar.f = ezdxVarB;
                ezcyVar.c = 2 | ezcyVar.c;
                String strValueOf = String.valueOf(((cqpz) crgdVar2.e.b()).c("android_id", 0L));
                ezcxVar.copyOnWrite();
                ezcy ezcyVar2 = (ezcy) ezcxVar.instance;
                strValueOf.getClass();
                ezcyVar2.g = strValueOf;
                Object objE = crbf.b.e();
                objE.getClass();
                int iIntValue = ((Number) objE).intValue();
                ezcxVar.copyOnWrite();
                ((ezcy) ezcxVar.instance).h = iIntValue;
                MessageCoreData messageCoreData = this.c;
                String strC = crbh.c(messageCoreData);
                ezcxVar.copyOnWrite();
                ((ezcy) ezcxVar.instance).m = strC;
                String strB = messageCoreData.C().b();
                ezcxVar.copyOnWrite();
                ezcy ezcyVar3 = (ezcy) ezcxVar.instance;
                strB.getClass();
                ezcyVar3.i = strB;
                ezpo ezpoVarA = ((cenj) crgdVar2.f.b()).a("Bugle");
                ezcxVar.copyOnWrite();
                ezcy ezcyVar4 = (ezcy) ezcxVar.instance;
                ezpp ezppVar = (ezpp) ezpoVarA.build();
                ezppVar.getClass();
                ezcyVar4.d = ezppVar;
                ezcyVar4.c |= 1;
                String languageTag = crgdVar2.r.toLanguageTag();
                languageTag.getClass();
                ezcxVar.copyOnWrite();
                ((ezcy) ezcxVar.instance).j = languageTag;
                long epochMilli = crgdVar2.h.f().toEpochMilli();
                ezcxVar.copyOnWrite();
                ((ezcy) ezcxVar.instance).l = epochMilli;
                ezcxVar.copyOnWrite();
                ezcy ezcyVar5 = (ezcy) ezcxVar.instance;
                ezcyVar5.a();
                it = set.iterator();
                while (it.hasNext()) {
                    ezcyVar5.k.h(((ezan) it.next()).a());
                }
                ezcxVar.copyOnWrite();
                ezcy ezcyVar6 = (ezcy) ezcxVar.instance;
                ejqqVar.getClass();
                ezcyVar6.n = ejqqVar;
                ezcyVar6.c |= 16;
                ezcxVar.copyOnWrite();
                ezcy ezcyVar7 = (ezcy) ezcxVar.instance;
                ezgmVar.getClass();
                ezcyVar7.o = ezgmVar;
                ezcyVar7.c |= 32;
                ezcxVar.a(ezan.SILENT);
                if (((Boolean) creq.a.e()).booleanValue()) {
                    ezcxVar.a(ezan.EXPIRATION_SENTINEL);
                }
                return ezcxVar.build();
            }
            ejqqVar = (ejqq) this.f;
            fctl.b(obj);
            setAu = fcva.au((Iterable) obj);
            crbb crbbVar = (crbb) this.b.a.b();
            ConversationIdType conversationIdTypeA = this.c.A();
            conversationIdTypeA.getClass();
            this.f = ejqqVar;
            this.e = setAu;
            this.a = 3;
            objC = crbbVar.c(conversationIdTypeA, this);
            if (objC != fcylVar) {
                set = setAu;
                obj = objC;
                ezgm ezgmVar2 = (ezgm) obj;
                ezcx ezcxVar2 = (ezcx) ezcy.b.createBuilder();
                ezcxVar2.copyOnWrite();
                ((ezcy) ezcxVar2.instance).e = 1;
                crgd crgdVar22 = this.b;
                ezdx ezdxVarB2 = ((crbb) crgdVar22.a.b()).b(this.d, true, false);
                ezcxVar2.copyOnWrite();
                ezcy ezcyVar8 = (ezcy) ezcxVar2.instance;
                ezcyVar8.f = ezdxVarB2;
                ezcyVar8.c = 2 | ezcyVar8.c;
                String strValueOf2 = String.valueOf(((cqpz) crgdVar22.e.b()).c("android_id", 0L));
                ezcxVar2.copyOnWrite();
                ezcy ezcyVar22 = (ezcy) ezcxVar2.instance;
                strValueOf2.getClass();
                ezcyVar22.g = strValueOf2;
                Object objE2 = crbf.b.e();
                objE2.getClass();
                int iIntValue2 = ((Number) objE2).intValue();
                ezcxVar2.copyOnWrite();
                ((ezcy) ezcxVar2.instance).h = iIntValue2;
                MessageCoreData messageCoreData2 = this.c;
                String strC2 = crbh.c(messageCoreData2);
                ezcxVar2.copyOnWrite();
                ((ezcy) ezcxVar2.instance).m = strC2;
                String strB2 = messageCoreData2.C().b();
                ezcxVar2.copyOnWrite();
                ezcy ezcyVar32 = (ezcy) ezcxVar2.instance;
                strB2.getClass();
                ezcyVar32.i = strB2;
                ezpo ezpoVarA2 = ((cenj) crgdVar22.f.b()).a("Bugle");
                ezcxVar2.copyOnWrite();
                ezcy ezcyVar42 = (ezcy) ezcxVar2.instance;
                ezpp ezppVar2 = (ezpp) ezpoVarA2.build();
                ezppVar2.getClass();
                ezcyVar42.d = ezppVar2;
                ezcyVar42.c |= 1;
                String languageTag2 = crgdVar22.r.toLanguageTag();
                languageTag2.getClass();
                ezcxVar2.copyOnWrite();
                ((ezcy) ezcxVar2.instance).j = languageTag2;
                long epochMilli2 = crgdVar22.h.f().toEpochMilli();
                ezcxVar2.copyOnWrite();
                ((ezcy) ezcxVar2.instance).l = epochMilli2;
                ezcxVar2.copyOnWrite();
                ezcy ezcyVar52 = (ezcy) ezcxVar2.instance;
                ezcyVar52.a();
                it = set.iterator();
                while (it.hasNext()) {
                }
                ezcxVar2.copyOnWrite();
                ezcy ezcyVar62 = (ezcy) ezcxVar2.instance;
                ejqqVar.getClass();
                ezcyVar62.n = ejqqVar;
                ezcyVar62.c |= 16;
                ezcxVar2.copyOnWrite();
                ezcy ezcyVar72 = (ezcy) ezcxVar2.instance;
                ezgmVar2.getClass();
                ezcyVar72.o = ezgmVar2;
                ezcyVar72.c |= 32;
                ezcxVar2.a(ezan.SILENT);
                if (((Boolean) creq.a.e()).booleanValue()) {
                }
                return ezcxVar2.build();
            }
            return fcylVar;
        }
        fctl.b(obj);
        ejqqVar = (ejqq) obj;
        if (!((Boolean) ((cczi) crbf.ad.get()).e()).booleanValue()) {
            crgd crgdVar3 = this.b;
            setAu = fcva.au(((crej) crgdVar3.b.b()).c(((crbb) crgdVar3.a.b()).a(this.c)));
            crbb crbbVar2 = (crbb) this.b.a.b();
            ConversationIdType conversationIdTypeA2 = this.c.A();
            conversationIdTypeA2.getClass();
            this.f = ejqqVar;
            this.e = setAu;
            this.a = 3;
            objC = crbbVar2.c(conversationIdTypeA2, this);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        crgd crgdVar4 = this.b;
        crej crejVar = (crej) crgdVar4.b.b();
        MessageCoreData messageCoreData3 = this.c;
        MessageIdType messageIdTypeC = messageCoreData3.C();
        messageIdTypeC.getClass();
        emig emigVarA = ((crbb) crgdVar4.a.b()).a(messageCoreData3);
        this.f = ejqqVar;
        this.a = 2;
        obj = crejVar.b(messageIdTypeC, emigVarA, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        crfp crfpVar = new crfp(fcxyVar, this.b, this.c, this.d);
        crfpVar.f = obj;
        return crfpVar;
    }
}
