package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vod implements vdy {
    public final Context a;
    public final fdjx b;
    public final Conversation c;
    public final ConversationId d;
    public final fcsu e;
    public final fcsu f;
    public final ahax g;
    public final fcsu h;
    private final fdpl i;
    private final fcsu j;
    private final fdvc k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vod(Context context, fdjx fdjxVar, fdpl fdplVar, Conversation conversation, ConversationId conversationId, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, ahax ahaxVar, fcsu fcsuVar4) {
        context.getClass();
        fdjxVar.getClass();
        fdplVar.getClass();
        conversation.getClass();
        conversationId.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        ahaxVar.getClass();
        fcsuVar4.getClass();
        this.a = context;
        this.b = fdjxVar;
        this.i = fdplVar;
        this.c = conversation;
        this.d = conversationId;
        this.e = fcsuVar;
        this.j = fcsuVar2;
        this.f = fcsuVar3;
        this.g = ahaxVar;
        this.h = fcsuVar4;
        this.k = fdtg.b(new voc(fdplVar, this), fdjxVar, fdur.a(0L, 3), true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vdy
    public final Set a() {
        return fcwm.b(zqx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vdy
    public final fdpl b() {
        return new fdua(this.i, this.k, new vnx(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        vny vnyVar;
        if (fcxyVar instanceof vny) {
            vnyVar = (vny) fcxyVar;
            int i = vnyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                vnyVar.c = i - Integer.MIN_VALUE;
            } else {
                vnyVar = new vny(this, fcxyVar);
            }
        }
        Object objC = vnyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vnyVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            Conversation conversation = this.c;
            if (conversation.c() instanceof alza) {
                ajmh ajmhVarC = conversation.c();
                ajmhVarC.getClass();
                Object objE = crvx.j.e();
                objE.getClass();
                eiju eijuVarZ = ((alza) ajmhVarC).Z(((Number) objE).intValue());
                vnyVar.c = 1;
                objC = fdxs.c(eijuVarZ, vnyVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objC);
        if (((Boolean) objC).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ekgb ekgbVar, fcxy fcxyVar) throws Throwable {
        vnz vnzVar;
        ResolvedRecipient resolvedRecipient;
        if (fcxyVar instanceof vnz) {
            vnzVar = (vnz) fcxyVar;
            int i = vnzVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                vnzVar.d = i - Integer.MIN_VALUE;
            } else {
                vnzVar = new vnz(this, fcxyVar);
            }
        }
        Object objE = vnzVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = vnzVar.d;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objE);
            ResolvedRecipient resolvedRecipient2 = (ResolvedRecipient) fcva.Y(ekgbVar);
            if (resolvedRecipient2 == null) {
                return true;
            }
            crwr crwrVar = (crwr) this.j.b();
            anue anueVarF = resolvedRecipient2.F();
            vnzVar.a = resolvedRecipient2;
            vnzVar.d = 1;
            objE = crwrVar.e(anueVarF, vnzVar);
            resolvedRecipient = resolvedRecipient2;
            if (objE == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = vnzVar.a;
            fctl.b(objE);
            resolvedRecipient = obj;
        }
        crwh crwhVar = (crwh) objE;
        if (crwhVar == null) {
            return true;
        }
        int iOrdinal = crwhVar.c.ordinal();
        if (iOrdinal == 3 ? resolvedRecipient.D() : iOrdinal == 4) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
