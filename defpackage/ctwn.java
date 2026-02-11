package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctwn implements ctwi {
    public static final cqce a = cqce.g("BugleContacts", "AddPeopleToGroupHandlerImpl");
    public final afzc b;
    public final cisv c;
    public final fcsu d;
    public final fcsu e;
    private final Context f;
    private final fcyh g;
    private final ctvb h;
    private final cubp i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctwn(Context context, fcyh fcyhVar, cubp cubpVar, ctvb ctvbVar, afzc afzcVar, cisv cisvVar, fcsu fcsuVar, fcsu fcsuVar2) {
        context.getClass();
        fcyhVar.getClass();
        cubpVar.getClass();
        ctvbVar.getClass();
        afzcVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.f = context;
        this.g = fcyhVar;
        this.i = cubpVar;
        this.h = ctvbVar;
        this.b = afzcVar;
        this.c = cisvVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctwi
    public final Object a(fdae fdaeVar, ConversationId conversationId, cudx cudxVar, fcxy fcxyVar) {
        if (!cudxVar.d.c()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        List list = cudxVar.e;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Object objA = fdin.a(eicg.a(this.g), new ctwj(null, this, list, cudxVar, conversationId, fdaeVar), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, fcxy fcxyVar) {
        ctwm ctwmVar;
        if (fcxyVar instanceof ctwm) {
            ctwmVar = (ctwm) fcxyVar;
            int i = ctwmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctwmVar.c = i - Integer.MIN_VALUE;
            } else {
                ctwmVar = new ctwm(this, fcxyVar);
            }
        }
        Object objB = ctwmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctwmVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objB);
            ctvb ctvbVar = this.h;
            ctwmVar.c = 1;
            objB = ctvbVar.b(list, ctwmVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        Iterable iterable = (Iterable) objB;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (!((ctva) it.next()).b) {
                    z = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str) {
        String string = str != null ? this.f.getString(R.string.user_inviting_failed, str) : this.f.getString(R.string.user_inviting_failed_plural);
        string.getClass();
        this.i.a(string);
    }
}
