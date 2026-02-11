package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bxti extends fcyz implements fdat {
    int a;
    final /* synthetic */ bxtj b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxti(bxtj bxtjVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = bxtjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bxti) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (defpackage.fdxs.c(r12, r11) == r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0092, code lost:
    
        if (r12 != r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00cc, code lost:
    
        if (r12 != r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0148, code lost:
    
        if (r12 != r0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01a0, code lost:
    
        if (r12 == r0) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014d  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            bxtj bxtjVar = this.b;
            if (!bxtjVar.b.a()) {
                ekrw ekrwVarH = bxtj.a.h();
                ekrwVarH.X(eksq.a, "BugleSearch");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/search/appsearch/restore/AppSearchIndexableRestoreSynclet$sync$1", "invokeSuspend", 37, "AppSearchIndexableRestoreSynclet.kt")).q("On-device index restore is disabled. Reset AppSearch states.");
                bxso bxsoVar = (bxso) bxtjVar.c.b();
                this.a = 1;
                if (bxsoVar.i(this) != fcylVar) {
                    if (craf.f) {
                    }
                }
            } else if (craf.f) {
                bxso bxsoVar2 = (bxso) bxtjVar.c.b();
                this.a = 3;
                obj = bxsoVar2.g(this);
            } else if (craf.f) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
            if (craf.f) {
                eiju eijuVarC = ((bxrp) this.b.e.b()).c();
                this.a = 2;
            }
        } else {
            if (i != 2) {
                if (i == 3) {
                    fctl.b(obj);
                    if (((Boolean) obj).booleanValue()) {
                        ekrw ekrwVarH2 = bxtj.a.h();
                        ekrwVarH2.X(eksq.a, "BugleSearch");
                        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/search/appsearch/restore/AppSearchIndexableRestoreSynclet$sync$1", "invokeSuspend", 46, "AppSearchIndexableRestoreSynclet.kt")).q("Skip all index restore since the restore has been executed.");
                        return fctx.a;
                    }
                    if (craf.f) {
                        bxso bxsoVar3 = (bxso) this.b.c.b();
                        this.a = 4;
                        obj = bxsoVar3.h(this);
                    } else if (craf.f) {
                    }
                    return fcylVar;
                }
                fctl.b(obj);
                if (i != 4) {
                    if (i != 5) {
                    }
                }
                if (((Boolean) obj).booleanValue()) {
                    ekrw ekrwVarH3 = bxtj.a.h();
                    ekrwVarH3.X(eksq.a, "BugleSearch");
                    ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/datamodel/search/appsearch/restore/AppSearchIndexableRestoreSynclet$sync$1", "invokeSuspend", 51, "AppSearchIndexableRestoreSynclet.kt")).q("Skip Icing index restore since the restore has been executed.");
                    return fctx.a;
                }
                if (craf.f) {
                    bxtj bxtjVar2 = this.b;
                    bybn bybnVar = (bybn) bxtjVar2.d.b();
                    bybl byblVar = (bybl) bybm.a.createBuilder();
                    byblVar.copyOnWrite();
                    ((bybm) byblVar.instance).b = bycu.a(3);
                    bybnVar.b((bybm) byblVar.build());
                    ekrw ekrwVarH4 = bxtj.a.h();
                    ekrwVarH4.X(eksq.a, "BugleSearch");
                    ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/datamodel/search/appsearch/restore/AppSearchIndexableRestoreSynclet$sync$1", "invokeSuspend", 69, "AppSearchIndexableRestoreSynclet.kt")).q("Initializing Icing index restore.");
                    eiju eijuVarF = ((bxso) bxtjVar2.c.b()).f();
                    this.a = 6;
                    obj = fdxs.c(eijuVarF, this);
                } else {
                    bxtj bxtjVar3 = this.b;
                    bybn bybnVar2 = (bybn) bxtjVar3.d.b();
                    bybl byblVar2 = (bybl) bybm.a.createBuilder();
                    byblVar2.copyOnWrite();
                    ((bybm) byblVar2.instance).b = bycu.a(4);
                    bybnVar2.b((bybm) byblVar2.build());
                    ekrw ekrwVarH5 = bxtj.a.h();
                    ekrwVarH5.X(eksq.a, "BugleSearch");
                    ((ekrd) ekrwVarH5.h("com/google/android/apps/messaging/shared/datamodel/search/appsearch/restore/AppSearchIndexableRestoreSynclet$sync$1", "invokeSuspend", 62, "AppSearchIndexableRestoreSynclet.kt")).q("Initializing AppSearch and Icing index restore.");
                    eiju eijuVarD = ((bxso) bxtjVar3.c.b()).d();
                    this.a = 5;
                    obj = fdxs.c(eijuVarD, this);
                }
                return fcylVar;
            }
            fctl.b(obj);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bxti(this.b, fcxyVar);
    }
}
