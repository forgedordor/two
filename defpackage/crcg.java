package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.impl.SmartSuggestionItemSuggestionData;
import j$.util.Optional;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crcg extends fcyz implements fdat {
    int a;
    final /* synthetic */ crcm b;
    final /* synthetic */ ConversationIdType c;
    final /* synthetic */ long d;
    final /* synthetic */ fdap e;
    Object f;
    Object g;
    Object h;
    Object i;
    Object j;
    int k;
    private /* synthetic */ Object l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public crcg(fcxy fcxyVar, crcm crcmVar, ConversationIdType conversationIdType, long j, fdap fdapVar) {
        super(2, fcxyVar);
        this.b = crcmVar;
        this.c = conversationIdType;
        this.d = j;
        this.e = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((crcg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x022d, code lost:
    
        if (r7 == r0) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0086 A[PHI: r1 r2 r3 r5
      0x0086: PHI (r1v15 com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData) = 
      (r1v12 com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData)
      (r1v18 com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData)
     binds: [B:43:0x01c6, B:8:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0086: PHI (r2v10 fdkf) = (r2v7 fdkf), (r2v16 fdkf) binds: [B:43:0x01c6, B:8:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0086: PHI (r3v9 emhu) = (r3v6 emhu), (r3v12 emhu) binds: [B:43:0x01c6, B:8:0x0076] A[DONT_GENERATE, DONT_INLINE]
      0x0086: PHI (r5v29 java.lang.Object) = (r5v28 java.lang.Object), (r5v32 java.lang.Object) binds: [B:43:0x01c6, B:8:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objA;
        MessageCoreData messageCoreData;
        fdkf fdkfVarB;
        Object objA2;
        SuggestionData suggestionData;
        fcyh fcyhVarA;
        crcj crcjVar;
        fdkf fdkfVar;
        emhu emhuVar;
        Object objA3;
        crcp crcpVar;
        elny elnyVar;
        Object objC;
        MessageCoreData messageCoreData2;
        fdkf fdkfVar2;
        emhu emhuVar2;
        emig emigVar;
        int size;
        Object objC2;
        elny elnyVar2;
        List list;
        Object objC3;
        fcyl fcylVar = fcyl.a;
        boolean z = true;
        switch (this.a) {
            case 0:
                fctl.b(obj);
                crcm crcmVar = this.b;
                ConversationIdType conversationIdType = this.c;
                long j = this.d;
                fcyh fcyhVarA2 = eicg.a(crcmVar.c);
                crch crchVar = new crch(null, crcmVar, conversationIdType, j);
                this.a = 1;
                objA = fdin.a(fcyhVarA2, crchVar, this);
                if (objA != fcylVar) {
                    messageCoreData = (MessageCoreData) objA;
                    if (messageCoreData == null) {
                        crcm crcmVar2 = this.b;
                        crif crifVar = (crif) crcmVar2.b.b();
                        fdkfVarB = fdin.b(crcmVar2.d, eicg.a(fcyi.a), fdjz.a, new crcl(null, crifVar, messageCoreData));
                        fcyh fcyhVarA3 = eicg.a(crcmVar2.c);
                        crci crciVar = new crci(null, crcmVar2, messageCoreData);
                        this.l = fdkfVarB;
                        this.f = messageCoreData;
                        this.a = 2;
                        objA2 = fdin.a(fcyhVarA3, crciVar, this);
                        if (objA2 != fcylVar) {
                            suggestionData = (SuggestionData) objA2;
                            emhu emhuVar3 = (emhu) emhv.a.createBuilder();
                            emhuVar3.getClass();
                            if (suggestionData != null) {
                                ezgi ezgiVar = ((SmartSuggestionItemSuggestionData) suggestionData).c;
                                Uri uri = Uri.parse((ezgiVar.c == 17 ? (ezfv) ezgiVar.d : ezfv.a).b);
                                fdap fdapVar = this.e;
                                uri.getClass();
                                boolean zBooleanValue = ((Boolean) fdapVar.invoke(uri)).booleanValue();
                                emhuVar3.copyOnWrite();
                                emhv emhvVar = (emhv) emhuVar3.instance;
                                emhvVar.b |= 1;
                                emhvVar.c = zBooleanValue;
                                if (zBooleanValue) {
                                    emhuVar3.copyOnWrite();
                                    emhv emhvVar2 = (emhv) emhuVar3.instance;
                                    emhvVar2.b = 2 | emhvVar2.b;
                                    emhvVar2.d = true;
                                } else {
                                    List listM = messageCoreData.M();
                                    if (!listM.isEmpty()) {
                                        Iterator it = listM.iterator();
                                        while (it.hasNext()) {
                                            if (((MessagePartCoreData) it.next()).bj()) {
                                                emhuVar3.copyOnWrite();
                                                emhv emhvVar3 = (emhv) emhuVar3.instance;
                                                emhvVar3.b = 2 | emhvVar3.b;
                                                emhvVar3.d = z;
                                            }
                                        }
                                    }
                                    z = false;
                                    emhuVar3.copyOnWrite();
                                    emhv emhvVar32 = (emhv) emhuVar3.instance;
                                    emhvVar32.b = 2 | emhvVar32.b;
                                    emhvVar32.d = z;
                                }
                            }
                            crcm crcmVar3 = this.b;
                            fcyhVarA = eicg.a(crcmVar3.c);
                            crcjVar = new crcj(null, crcmVar3, fdkfVarB);
                            this.l = emhuVar3;
                            this.f = fdkfVarB;
                            this.g = messageCoreData;
                            this.a = 3;
                            if (fdin.a(fcyhVarA, crcjVar, this) != fcylVar) {
                                fdkfVar = fdkfVarB;
                                emhuVar = emhuVar3;
                                crcm crcmVar4 = this.b;
                                fcyh fcyhVarA4 = eicg.a(crcmVar4.c);
                                crck crckVar = new crck(null, crcmVar4, messageCoreData);
                                this.l = emhuVar;
                                this.f = fdkfVar;
                                this.g = messageCoreData;
                                this.a = 4;
                                objA3 = fdin.a(fcyhVarA4, crckVar, this);
                                if (objA3 != fcylVar) {
                                    fdkf fdkfVar3 = fdkfVar;
                                    emig emigVar2 = (emig) objA3;
                                    crcpVar = (crcp) this.b.g.b();
                                    elnyVar = elny.CONVERSATION_ACTIVITY;
                                    this.l = emhuVar;
                                    this.f = fdkfVar3;
                                    this.g = messageCoreData;
                                    this.h = elnyVar;
                                    this.i = emigVar2;
                                    this.j = crcpVar;
                                    this.a = 5;
                                    objC = fdkfVar3.c(this);
                                    if (objC != fcylVar) {
                                        messageCoreData2 = messageCoreData;
                                        fdkfVar2 = fdkfVar3;
                                        emhuVar2 = emhuVar;
                                        emigVar = emigVar2;
                                        size = ((List) objC).size();
                                        this.l = emhuVar2;
                                        this.f = messageCoreData2;
                                        this.g = elnyVar;
                                        this.h = emigVar;
                                        this.i = crcpVar;
                                        this.j = null;
                                        this.k = size;
                                        this.a = 6;
                                        objC2 = fdkfVar2.c(this);
                                        if (objC2 != fcylVar) {
                                            elnyVar2 = elnyVar;
                                            list = (List) objC2;
                                            fdkf fdkfVarO = this.b.o(messageCoreData2);
                                            this.l = emhuVar2;
                                            this.f = messageCoreData2;
                                            this.g = elnyVar2;
                                            this.h = emigVar;
                                            this.i = crcpVar;
                                            this.j = list;
                                            this.k = size;
                                            this.a = 7;
                                            objC3 = fdkfVarO.c(this);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        return fctx.a;
                    }
                }
                return fcylVar;
            case 1:
                fctl.b(obj);
                objA = obj;
                messageCoreData = (MessageCoreData) objA;
                if (messageCoreData == null) {
                }
                break;
            case 2:
                messageCoreData = (MessageCoreData) this.f;
                fdkf fdkfVar4 = (fdkf) this.l;
                fctl.b(obj);
                fdkfVarB = fdkfVar4;
                objA2 = obj;
                suggestionData = (SuggestionData) objA2;
                emhu emhuVar32 = (emhu) emhv.a.createBuilder();
                emhuVar32.getClass();
                if (suggestionData != null) {
                }
                crcm crcmVar32 = this.b;
                fcyhVarA = eicg.a(crcmVar32.c);
                crcjVar = new crcj(null, crcmVar32, fdkfVarB);
                this.l = emhuVar32;
                this.f = fdkfVarB;
                this.g = messageCoreData;
                this.a = 3;
                if (fdin.a(fcyhVarA, crcjVar, this) != fcylVar) {
                }
                return fcylVar;
            case 3:
                messageCoreData = (MessageCoreData) this.g;
                fdkfVar = (fdkf) this.f;
                emhuVar = (emhu) this.l;
                fctl.b(obj);
                crcm crcmVar42 = this.b;
                fcyh fcyhVarA42 = eicg.a(crcmVar42.c);
                crck crckVar2 = new crck(null, crcmVar42, messageCoreData);
                this.l = emhuVar;
                this.f = fdkfVar;
                this.g = messageCoreData;
                this.a = 4;
                objA3 = fdin.a(fcyhVarA42, crckVar2, this);
                if (objA3 != fcylVar) {
                }
                return fcylVar;
            case 4:
                messageCoreData = (MessageCoreData) this.g;
                fdkfVar = (fdkf) this.f;
                emhuVar = (emhu) this.l;
                fctl.b(obj);
                objA3 = obj;
                fdkf fdkfVar32 = fdkfVar;
                emig emigVar22 = (emig) objA3;
                crcpVar = (crcp) this.b.g.b();
                elnyVar = elny.CONVERSATION_ACTIVITY;
                this.l = emhuVar;
                this.f = fdkfVar32;
                this.g = messageCoreData;
                this.h = elnyVar;
                this.i = emigVar22;
                this.j = crcpVar;
                this.a = 5;
                objC = fdkfVar32.c(this);
                if (objC != fcylVar) {
                }
                return fcylVar;
            case 5:
                crcp crcpVar2 = (crcp) this.j;
                emig emigVar3 = (emig) this.i;
                elny elnyVar3 = (elny) this.h;
                messageCoreData2 = (MessageCoreData) this.g;
                fdkf fdkfVar5 = (fdkf) this.f;
                emhu emhuVar4 = (emhu) this.l;
                fctl.b(obj);
                crcpVar = crcpVar2;
                fdkfVar2 = fdkfVar5;
                emhuVar2 = emhuVar4;
                elnyVar = elnyVar3;
                emigVar = emigVar3;
                objC = obj;
                size = ((List) objC).size();
                this.l = emhuVar2;
                this.f = messageCoreData2;
                this.g = elnyVar;
                this.h = emigVar;
                this.i = crcpVar;
                this.j = null;
                this.k = size;
                this.a = 6;
                objC2 = fdkfVar2.c(this);
                if (objC2 != fcylVar) {
                }
                return fcylVar;
            case 6:
                int i = this.k;
                crcpVar = (crcp) this.i;
                emigVar = (emig) this.h;
                elnyVar2 = (elny) this.g;
                messageCoreData2 = (MessageCoreData) this.f;
                emhuVar2 = (emhu) this.l;
                fctl.b(obj);
                size = i;
                objC2 = obj;
                list = (List) objC2;
                fdkf fdkfVarO2 = this.b.o(messageCoreData2);
                this.l = emhuVar2;
                this.f = messageCoreData2;
                this.g = elnyVar2;
                this.h = emigVar;
                this.i = crcpVar;
                this.j = list;
                this.k = size;
                this.a = 7;
                objC3 = fdkfVarO2.c(this);
                break;
            default:
                list = (List) this.j;
                crcpVar = (crcp) this.i;
                emigVar = (emig) this.h;
                elnyVar2 = (elny) this.g;
                messageCoreData2 = (MessageCoreData) this.f;
                emhuVar2 = (emhu) this.l;
                fctl.b(obj);
                objC3 = obj;
                crcpVar.g(emigVar, elnyVar2, list, (List) objC3, Optional.of(emhuVar2.build()), messageCoreData2);
                return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        crcg crcgVar = new crcg(fcxyVar, this.b, this.c, this.d, this.e);
        crcgVar.l = obj;
        return crcgVar;
    }
}
