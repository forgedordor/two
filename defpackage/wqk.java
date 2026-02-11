package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class wqk extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ wqm c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wqk(wqm wqmVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = wqmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wqk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00dc, code lost:
    
        if (r13.b((defpackage.vvw) r1, r12) != r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00fd, code lost:
    
        if (defpackage.fdxs.c(r13, r12) != r0) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0090  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            wqm wqmVar = this.c;
            this.b = 1;
            wsf wsfVar = wqmVar.f;
            Object objA = fdin.a(eicg.a(wsfVar.b), new wse(null, wsfVar), this);
            if (objA != fcylVar) {
                objA = fctx.a;
            }
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i == 2) {
                fctl.b(obj);
                if (!((ajlk) obj).z()) {
                    ekrw ekrwVarE = wqm.a.e();
                    ekrwVarE.X(eksq.a, "BugleComposeRow2");
                    ekrd ekrdVar = (ekrd) ekrwVarE;
                    ekrdVar.X(cqnc.t, this.c.b);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/DraftCloser$close$1", "invokeSuspend", 98, "DraftCloser.kt")).q("Skipping persistence for closing draft of deleted conversation");
                    return fctx.a;
                }
                wqm wqmVar2 = this.c;
                vvw vvwVar = (vvw) wqmVar2.g.a.c();
                ekrw ekrwVarE2 = wqm.a.e();
                ekrwVarE2.X(eksq.a, "BugleComposeRow2");
                ekrd ekrdVar2 = (ekrd) ekrwVarE2;
                ekrdVar2.X(cqnc.t, wqmVar2.b);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/DraftCloser$close$1", "invokeSuspend", 105, "DraftCloser.kt")).t("Closing draft %s", vvwVar);
                if (vvwVar.a()) {
                    wsb wsbVar = wqmVar2.e;
                    this.a = vvwVar;
                    this.b = 3;
                    if (wsbVar.d(vvwVar, this) != fcylVar) {
                        obj2 = vvwVar;
                        wqm wqmVar3 = this.c;
                        this.a = null;
                        this.b = 4;
                    }
                } else {
                    wsb wsbVar2 = wqmVar2.e;
                    this.b = 5;
                    if (wsbVar2.c(this) != fcylVar) {
                        wqm wqmVar4 = this.c;
                        eiju eijuVarE = wqmVar4.d.e(wqmVar4.b);
                        eijuVarE.getClass();
                        this.b = 6;
                    }
                }
                return fcylVar;
            }
            if (i == 3) {
                obj2 = this.a;
                fctl.b(obj);
                wqm wqmVar32 = this.c;
                this.a = null;
                this.b = 4;
            } else {
                if (i == 4 || i != 5) {
                    fctl.b(obj);
                    return fctx.a;
                }
                fctl.b(obj);
                wqm wqmVar42 = this.c;
                eiju eijuVarE2 = wqmVar42.d.e(wqmVar42.b);
                eijuVarE2.getClass();
                this.b = 6;
            }
        }
        wqm wqmVar5 = this.c;
        this.b = 2;
        obj = fdtc.a(wqmVar5.c, this);
        if (obj != fcylVar) {
            if (!((ajlk) obj).z()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new wqk(this.c, fcxyVar);
    }
}
