package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class wpt extends fcyz implements fdat {
    int a;
    final /* synthetic */ wqd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wpt(wqd wqdVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = wqdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wpt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        wqx wqxVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            wqxVar = (wqx) obj;
            if (wqxVar != null) {
                if ((wqxVar.b & 1) != 0) {
                    evvp evvpVar = wqxVar.c;
                    if (evvpVar == null) {
                        evvpVar = evvp.a;
                    }
                    evvpVar.getClass();
                    return evxd.d(evvpVar);
                }
                ekrw ekrwVarJ = wqd.a.j();
                ekrwVarJ.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/ComposeRowStateParser$getLastAcceptedDraftTimestamp$2", "invokeSuspend", 145, "ComposeRowStateParser.kt")).q("ComposeRowStateParser#getLastAcceptedDraftTimestamp: last accepted draft timestamp was not present");
            }
        } else {
            Object objB = this.b.d.b();
            objB.getClass();
            cmfo cmfoVar = (cmfo) fdct.b((Optional) objB);
            if (cmfoVar != null) {
                this.a = 1;
                obj = cmfoVar.c(this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
                wqxVar = (wqx) obj;
                if (wqxVar != null) {
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new wpt(this.b, fcxyVar);
    }
}
