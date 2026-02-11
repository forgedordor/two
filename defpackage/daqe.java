package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class daqe extends fcyz implements fdat {
    int a;
    final /* synthetic */ aeum b;
    final /* synthetic */ daql c;
    final /* synthetic */ List d;
    Object e;
    Object f;
    Object g;
    private /* synthetic */ Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public daqe(fcxy fcxyVar, aeum aeumVar, daql daqlVar, List list) {
        super(2, fcxyVar);
        this.b = aeumVar;
        this.c = daqlVar;
        this.d = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((daqe) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r3v9. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009d A[Catch: all -> 0x00f1, TryCatch #0 {all -> 0x00f1, blocks: (B:12:0x0094, B:14:0x009d, B:16:0x00a6, B:17:0x00af, B:19:0x00b5, B:15:0x00a2), top: B:34:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a2 A[Catch: all -> 0x00f1, TryCatch #0 {all -> 0x00f1, blocks: (B:12:0x0094, B:14:0x009d, B:16:0x00a6, B:17:0x00af, B:19:0x00b5, B:15:0x00a2), top: B:34:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b5 A[Catch: all -> 0x00f1, LOOP:0: B:17:0x00af->B:19:0x00b5, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x00f1, blocks: (B:12:0x0094, B:14:0x009d, B:16:0x00a6, B:17:0x00af, B:19:0x00b5, B:15:0x00a2), top: B:34:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003f  */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.Collection] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0067 -> B:11:0x006a). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ArrayList arrayList;
        Iterator it;
        fcyl fcylVar = fcyl.a;
        if (this.a != 0) {
            ?? r1 = this.g;
            ?? r2 = this.f;
            ?? r3 = this.e;
            ?? r4 = (Collection) this.h;
            fctl.b(obj);
            ArrayList arrayList2 = r1;
            arrayList = r4;
            Iterator it2 = r3;
            adtz adtzVar = r2;
            cszo cszoVar = (cszo) ((cszp) obj).toBuilder();
            eksp ekspVar = daql.a;
            daql daqlVar = this.c;
            cszw cszwVar = (cszw) daqlVar.e.b();
            ConversationIdType conversationIdTypeE = adtzVar.e();
            Context context = (Context) daqlVar.f.b();
            eieu eieuVarK = eiiy.k("WearableConversationBuilder#getMessageDataPayload");
            List list = this.d;
            try {
                List listD = !cszwVar.g.a() ? cszwVar.d(conversationIdTypeE, 0) : cszwVar.c(conversationIdTypeE, 0);
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = listD.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(cszwVar.a((baea) it3.next(), list, context));
                }
                eieuVarK.close();
                cszoVar.copyOnWrite();
                cszp cszpVar = (cszp) cszoVar.instance;
                cszp cszpVar2 = cszp.a;
                evtg evtgVar = cszpVar.x;
                if (!evtgVar.c()) {
                    cszpVar.x = evsn.mutableCopy(evtgVar);
                }
                evpz.addAll(arrayList3, cszpVar.x);
                evsn evsnVarBuild = cszoVar.build();
                evsnVarBuild.getClass();
                arrayList2.add((cszp) evsnVarBuild);
                it = it2;
                if (it.hasNext()) {
                    adtz adtzVar2 = (adtz) it.next();
                    daql daqlVar2 = this.c;
                    eksp ekspVar2 = daql.a;
                    acyx acyxVarAj = acyx.aj(adtzVar2, (cogw) daqlVar2.b.b());
                    this.h = arrayList;
                    this.e = it;
                    this.f = adtzVar2;
                    this.g = arrayList;
                    this.a = 1;
                    obj = daqlVar2.d(acyxVarAj, this);
                    if (obj == fcylVar) {
                        return fcylVar;
                    }
                    it2 = it;
                    adtzVar = adtzVar2;
                    arrayList2 = arrayList;
                    cszo cszoVar2 = (cszo) ((cszp) obj).toBuilder();
                    eksp ekspVar3 = daql.a;
                    daql daqlVar3 = this.c;
                    cszw cszwVar2 = (cszw) daqlVar3.e.b();
                    ConversationIdType conversationIdTypeE2 = adtzVar.e();
                    Context context2 = (Context) daqlVar3.f.b();
                    eieu eieuVarK2 = eiiy.k("WearableConversationBuilder#getMessageDataPayload");
                    List list2 = this.d;
                    if (!cszwVar2.g.a()) {
                    }
                    ArrayList arrayList32 = new ArrayList();
                    Iterator it32 = listD.iterator();
                    while (it32.hasNext()) {
                    }
                    eieuVarK2.close();
                    cszoVar2.copyOnWrite();
                    cszp cszpVar3 = (cszp) cszoVar2.instance;
                    cszp cszpVar22 = cszp.a;
                    evtg evtgVar2 = cszpVar3.x;
                    if (!evtgVar2.c()) {
                    }
                    evpz.addAll(arrayList32, cszpVar3.x);
                    evsn evsnVarBuild2 = cszoVar2.build();
                    evsnVarBuild2.getClass();
                    arrayList2.add((cszp) evsnVarBuild2);
                    it = it2;
                    if (it.hasNext()) {
                        return arrayList;
                    }
                }
            } catch (Throwable th) {
                try {
                    eieuVarK2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            fctl.b(obj);
            ekgb ekgbVarZ = this.b.z();
            ekgbVarZ.getClass();
            arrayList = new ArrayList(fcva.p(ekgbVarZ, 10));
            it = ekgbVarZ.iterator();
            if (it.hasNext()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        daqe daqeVar = new daqe(fcxyVar, this.b, this.c, this.d);
        daqeVar.h = obj;
        return daqeVar;
    }
}
