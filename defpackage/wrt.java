package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.conversation.draft.EditingData;
import j$.time.Duration;
import j$.time.Instant;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wrt implements wsb {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/persistence/ConversationDraftPersistence");
    public final ConversationId b;
    public final fcyh c;
    public final fcyh d;
    public final Set e;
    public final byeq f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wrt(ConversationId conversationId, fcyh fcyhVar, fcyh fcyhVar2, byeq byeqVar, Set set) {
        conversationId.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        byeqVar.getClass();
        set.getClass();
        this.b = conversationId;
        this.c = fcyhVar;
        this.d = fcyhVar2;
        this.f = byeqVar;
        this.e = set;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final bpbj a(fdap fdapVar) {
        String[] strArr = bpcy.a;
        bpbm bpbmVar = new bpbm();
        bpbmVar.c(barn.b(this.b.b()));
        fdapVar.invoke(bpbmVar);
        return bpbmVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wsb
    public final Object b(fcxy fcxyVar) {
        return fdin.a(eicg.a(this.c), new wri(null, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wsb
    public final Object c(fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.d), new wrk(null, this), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wsb
    public final Object d(vvw vvwVar, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.c), new wrm(null, this, vvwVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(bpbj bpbjVar, fcxy fcxyVar) throws Throwable {
        wrq wrqVar;
        vvk vvkVar;
        Object obj;
        Iterator it;
        if (fcxyVar instanceof wrq) {
            wrqVar = (wrq) fcxyVar;
            int i = wrqVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                wrqVar.e = i - Integer.MIN_VALUE;
            } else {
                wrqVar = new wrq(this, fcxyVar);
            }
        }
        Object obj2 = wrqVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = wrqVar.e;
        if (i2 == 0) {
            fctl.b(obj2);
            vvkVar = new vvk();
            obj = bpbjVar;
            it = this.e.iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = wrqVar.b;
            vvkVar = wrqVar.f;
            obj = wrqVar.a;
            fctl.b(obj2);
            it = obj3;
        }
        while (it.hasNext()) {
            wsl wslVar = (wsl) it.next();
            wrqVar.a = obj;
            wrqVar.f = vvkVar;
            wrqVar.b = it;
            wrqVar.e = 1;
            if (wslVar.a(vvkVar, (bpbj) obj, wrqVar) == fcylVar) {
                return fcylVar;
            }
        }
        vvkVar.h = 3;
        int i3 = vvkVar.g | 256;
        vvkVar.g = (short) i3;
        return new vvw(vvkVar.a, vvkVar.b, vvkVar.c, vvkVar.d, vvkVar.e, (EditingData) null, (Instant) null, vvkVar.f, 3, false, (~i3) & 2047);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.wsb
    public final Object f(fdjx fdjxVar, fdpl fdplVar, Duration duration) {
        return auvw.k(fdjxVar, this.c, null, new wrp(this, duration, fdplVar, null), 2);
    }
}
