package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.penpal.PenpalBotConversationId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zvv extends fcyz implements fdav {
    /* synthetic */ Object a;
    /* synthetic */ boolean b;
    /* synthetic */ Object c;
    final /* synthetic */ zvx d;
    final /* synthetic */ ajlt e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zvv(zvx zvxVar, ajlt ajltVar, fcxy fcxyVar) {
        super(4, fcxyVar);
        this.d = zvxVar;
        this.e = ajltVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdav
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        zvv zvvVar = new zvv(this.d, this.e, (fcxy) obj4);
        zvvVar.a = (aoer) obj;
        zvvVar.b = zBooleanValue;
        zvvVar.c = (dnvg) obj3;
        return zvvVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: angr */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: angr */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Type inference failed for: r6v1, types: [aoer, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        anho anhoVar;
        angr angrVarI;
        angr angrVarI2;
        fctl.b(obj);
        ?? r6 = this.a;
        boolean z = this.b;
        Object obj2 = this.c;
        zvx zvxVar = this.d;
        if ((zvxVar.b instanceof PenpalBotConversationId) || !z) {
            return null;
        }
        if (((arxn) zvxVar.g.b()).a()) {
            anhoVar = (r6 == 0 || (angrVarI2 = this.e.i()) == 0) ? null : angrVarI2.c(r6);
        } else {
            anhj anhjVarB = (r6 == 0 || (angrVarI = this.e.i()) == 0) ? null : angrVarI.b(r6);
            if (anhjVarB != null) {
                anhoVar = new anho(anhjVarB, null);
            }
        }
        return zvxVar.a(this.e, anhoVar, obj2 != null ? anhp.b((dnvg) obj2) : null);
    }
}
