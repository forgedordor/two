package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.util.Optional;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aguf extends fcyz implements fdat {
    int a;
    final /* synthetic */ BugleConversation b;
    final /* synthetic */ agug c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aguf(fcxy fcxyVar, BugleConversation bugleConversation, agug agugVar) {
        super(2, fcxyVar);
        this.b = bugleConversation;
        this.c = agugVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aguf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00db A[ORIG_RETURN, RETURN] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        boolean z = true;
        fctl.b(obj);
        if (i == 0) {
            BugleConversation bugleConversation = this.b;
            DefaultConversation defaultConversation = (DefaultConversation) bugleConversation;
            eiju eijuVarB = defaultConversation.f.b();
            eijuVarB.getClass();
            eiju eijuVarB2 = defaultConversation.d.b();
            eijuVarB2.getClass();
            eiju eijuVarB3 = bugleConversation.a().c().b();
            eijuVarB3.getClass();
            fdkf[] fdkfVarArr = {auvw.e(eijuVarB), auvw.e(eijuVarB2), auvw.e(eijuVarB3)};
            this.a = 1;
            obj = fdii.b(fdkfVarArr, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            return null;
        }
        List list = (List) obj;
        Object obj2 = list.get(0);
        obj2.getClass();
        Object obj3 = list.get(1);
        obj3.getClass();
        ekgb ekgbVar = (ekgb) obj3;
        Object obj4 = list.get(2);
        obj4.getClass();
        ajlh ajlhVar = (ajlh) obj4;
        if (((ajlk) obj2).c() != ajlj.ONE_ON_ONE || ekgbVar.isEmpty()) {
            z = false;
            aoer aoerVarG = ajlhVar.g();
            if (z) {
                return null;
            }
            fcsu fcsuVar = this.c.a;
            if (!((Optional) fcsuVar.b()).isPresent() || aoerVarG == null) {
                return null;
            }
            aguh aguhVar = (aguh) ((Optional) fcsuVar.b()).get();
            BugleConversation bugleConversation2 = this.b;
            E e = ekgbVar.get(0);
            e.getClass();
            this.a = 2;
            if (aguhVar.a(((DefaultConversation) bugleConversation2).a, aoerVarG, (ResolvedRecipient) e, this) != fcylVar) {
                return null;
            }
        } else {
            Iterator<E> it = ekgbVar.iterator();
            while (it.hasNext()) {
                if (((ResolvedRecipient) it.next()).g().z()) {
                    break;
                }
            }
            z = false;
            aoer aoerVarG2 = ajlhVar.g();
            if (z) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        aguf agufVar = new aguf(fcxyVar, this.b, this.c);
        agufVar.d = obj;
        return agufVar;
    }
}
