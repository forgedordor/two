package defpackage;

import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdnw extends fcyz implements fdat {
    int a;
    final /* synthetic */ cdoa b;
    final /* synthetic */ cdnk c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cdnw(fcxy fcxyVar, cdoa cdoaVar, cdnk cdnkVar) {
        super(2, fcxyVar);
        this.b = cdoaVar;
        this.c = cdnkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cdnw) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0075, code lost:
    
        if (r7.l(r6) == r0) goto L20;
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
        dqsn dqsnVar = (dqsn) cdoaVar.g.b();
        cdnk cdnkVar = this.c;
        dqsnVar.d("ParentAllowlistUpdateHandler#updateConversationAllowlistStatusInDb", new cdnx(cdoaVar, cdnkVar));
        this.a = 1;
        if (cdoaVar.n(cdnkVar.a, cdnkVar.b, this) != fcylVar) {
        }
        return fcylVar;
        cdoa cdoaVar2 = this.b;
        cdnk cdnkVar2 = this.c;
        Set set = cdnkVar2.a;
        cdoaVar2.q(set);
        if (cdnkVar2.b.isEmpty() && set.isEmpty()) {
            ekrw ekrwVarH = cdoa.a.h();
            ekrwVarH.X(eksq.a, "BugleTrustedContacts");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/kids/handler/ParentAllowlistUpdateHandler$updateConversationAllowlistStatusInDb$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 573, "ParentAllowlistUpdateHandler.kt")).q("No DB update has been made from this Trusted Contact update.");
            return fctx.a;
        }
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cdnw cdnwVar = new cdnw(fcxyVar, this.b, this.c);
        cdnwVar.d = obj;
        return cdnwVar;
    }
}
