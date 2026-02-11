package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class abzg extends fcyz implements fdat {
    int a;
    final /* synthetic */ abzk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abzg(abzk abzkVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = abzkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((abzg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        if (r6 == r0) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        abzf abzfVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            abzk abzkVar = this.b;
            this.a = 1;
            obj = crrj.a(abzkVar.d, new fdap() { // from class: abzd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    abza abzaVar = (abza) obj2;
                    abzaVar.getClass();
                    return Boolean.valueOf(abzaVar.c);
                }
            }, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i != 2) {
                if (((Boolean) obj).booleanValue()) {
                    abzfVar = abzf.d;
                } else {
                    abzk abzkVar2 = this.b;
                    if (abzkVar2.f) {
                        abzfVar = abzf.b;
                    } else {
                        abzkVar2.f = true;
                        abzfVar = abzf.c;
                    }
                }
            }
            ekrw ekrwVarE = abzk.a.e();
            ekrwVarE.X(eksq.a, "BugleGaia");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/gaia/autosignin/AutoSignInDataService$dataSource$1$loadData$1", "invokeSuspend", 59, "AutoSignInDataService.kt")).t("[Auto sign-in] Auto sign-in state checked. Value: %s", abzfVar.name());
            return abzfVar;
        }
        if (((Boolean) obj).booleanValue()) {
            abzfVar = abzf.e;
            ekrw ekrwVarE2 = abzk.a.e();
            ekrwVarE2.X(eksq.a, "BugleGaia");
            ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/gaia/autosignin/AutoSignInDataService$dataSource$1$loadData$1", "invokeSuspend", 59, "AutoSignInDataService.kt")).t("[Auto sign-in] Auto sign-in state checked. Value: %s", abzfVar.name());
            return abzfVar;
        }
        abzk abzkVar3 = this.b;
        this.a = 3;
        obj = crrj.a(abzkVar3.d, new fdap() { // from class: abzb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                abza abzaVar = (abza) obj2;
                abzaVar.getClass();
                return Boolean.valueOf(abzaVar.d);
            }
        }, this);
        if (!((Boolean) obj).booleanValue()) {
            abzfVar = abzf.a;
            ekrw ekrwVarE22 = abzk.a.e();
            ekrwVarE22.X(eksq.a, "BugleGaia");
            ((ekrd) ekrwVarE22.h("com/google/android/apps/messaging/gaia/autosignin/AutoSignInDataService$dataSource$1$loadData$1", "invokeSuspend", 59, "AutoSignInDataService.kt")).t("[Auto sign-in] Auto sign-in state checked. Value: %s", abzfVar.name());
            return abzfVar;
        }
        dath dathVar = (dath) this.b.e.b();
        this.a = 2;
        obj = dathVar.a(this);
        if (obj != fcylVar) {
            if (((Boolean) obj).booleanValue()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new abzg(this.b, fcxyVar);
    }
}
