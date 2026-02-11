package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cdnu extends fcyz implements fdat {
    int a;
    final /* synthetic */ cdoa b;
    final /* synthetic */ cdnl c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cdnu(cdoa cdoaVar, cdnl cdnlVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cdoaVar;
        this.c = cdnlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cdnu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
    
        if (r5.l(r4) == r0) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        cdoa cdoaVar = this.b;
        cdnl cdnlVar = this.c;
        this.a = 1;
        if (cdoaVar.m(cdnlVar, this) != fcylVar) {
        }
        return fcylVar;
        cdoa cdoaVar2 = this.b;
        cdnl cdnlVar2 = this.c;
        Map map = cdnlVar2.b;
        cdoaVar2.q(map.keySet());
        if (map.isEmpty() && cdnlVar2.a.isEmpty()) {
            ekrw ekrwVarH = cdoa.a.h();
            ekrwVarH.X(eksq.a, "BugleTrustedContacts");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.S, "ParentAllowlistUpdateHandler");
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler$postConversationParentStateChangeDbUpdateWork$2", "invokeSuspend", 532, "ParentAllowlistUpdateHandler.kt")).q("No DB update has been made from this Trusted Contact update.");
        } else {
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cdnu(this.b, this.c, fcxyVar);
    }
}
