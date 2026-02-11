package defpackage;

import android.app.Activity;
import android.content.Context;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agbz implements afyw {
    private final Activity a;
    private final fcsu b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agbz(Activity activity, fcsu fcsuVar, fcsu fcsuVar2) {
        fcsuVar.getClass();
        this.a = activity;
        this.b = fcsuVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afyw
    public final /* bridge */ /* synthetic */ Object a(afzv afzvVar, fcxy fcxyVar) throws Throwable {
        Object objB = b((agbx) afzvVar, fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(agbx agbxVar, fcxy fcxyVar) throws Throwable {
        agby agbyVar;
        avmp avmpVar;
        agbx agbxVar2;
        Context context;
        avmp avmpVar2;
        agbx agbxVar3;
        Object obj;
        if (fcxyVar instanceof agby) {
            agbyVar = (agby) fcxyVar;
            int i = agbyVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                agbyVar.e = i - Integer.MIN_VALUE;
            } else {
                agbyVar = new agby(this, fcxyVar);
            }
        }
        Object obj2 = agbyVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = agbyVar.e;
        if (i2 == 0) {
            fctl.b(obj2);
            if (agbxVar.d) {
                avmp avmpVar3 = (avmp) this.b.b();
                Activity activity = this.a;
                agbe agbeVar = (agbe) this.c.b();
                ConversationIdType conversationIdType = agbxVar.a;
                agbyVar.f = agbxVar;
                agbyVar.a = avmpVar3;
                agbyVar.b = activity;
                agbyVar.e = 1;
                Object objA = agbeVar.a(conversationIdType, agbyVar);
                if (objA != fcylVar) {
                    avmpVar2 = avmpVar3;
                    obj2 = objA;
                    agbxVar3 = agbxVar;
                    obj = activity;
                    avmpVar2.u((Context) obj, (ConversationId) obj2, agbxVar3.b, agbxVar3.c);
                }
            } else {
                avmp avmpVar4 = (avmp) this.b.b();
                Activity activity2 = this.a;
                agbe agbeVar2 = (agbe) this.c.b();
                ConversationIdType conversationIdType2 = agbxVar.a;
                agbyVar.f = agbxVar;
                agbyVar.a = avmpVar4;
                agbyVar.b = activity2;
                agbyVar.e = 2;
                Object objA2 = agbeVar2.a(conversationIdType2, agbyVar);
                if (objA2 != fcylVar) {
                    avmpVar = avmpVar4;
                    obj2 = objA2;
                    agbxVar2 = agbxVar;
                    context = activity2;
                    Context context2 = context;
                    avmpVar.w(context2, (ConversationId) obj2, agbxVar2.b, null, new batr(null), null, null, agbxVar2.c);
                }
            }
            return fcylVar;
        }
        if (i2 == 1) {
            obj = agbyVar.b;
            ?? r1 = agbyVar.a;
            agbxVar3 = agbyVar.f;
            fctl.b(obj2);
            avmpVar2 = r1;
            avmpVar2.u((Context) obj, (ConversationId) obj2, agbxVar3.b, agbxVar3.c);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = agbyVar.b;
            ?? r12 = agbyVar.a;
            agbxVar2 = agbyVar.f;
            fctl.b(obj2);
            avmpVar = r12;
            Context context22 = context;
            avmpVar.w(context22, (ConversationId) obj2, agbxVar2.b, null, new batr(null), null, null, agbxVar2.c);
        }
        return fctx.a;
    }
}
