package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class anzs extends fcyz implements fdat {
    int a;
    final /* synthetic */ anzt b;
    final /* synthetic */ String c;
    final /* synthetic */ ParticipantsTable.BindData d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public anzs(anzt anztVar, String str, ParticipantsTable.BindData bindData, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = anztVar;
        this.c = str;
        this.d = bindData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((anzs) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x009f, code lost:
    
        if (defpackage.fdin.a((defpackage.fcyh) r2, r4, r7) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00df, code lost:
    
        if (r8 == r0) goto L25;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (Throwable th) {
            ekrw ekrwVarI = anzt.a.i();
            ekrwVarI.X(eksq.a, "BugleRecipientSync");
            ((ekrd) ((ekrd) ekrwVarI).g(th).h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/ParticipantContactUpdater$queueContactsSyncForCreatedParticipant$1", "invokeSuspend", 96, "ParticipantContactUpdater.kt")).q("Failed to queue ParticipantContactSync");
            aoap aoapVar = (aoap) this.b.d.b();
            this.a = 3;
            Object objA = aoapVar.a(3, this);
            if (objA != fcyl.a) {
                objA = fctx.a;
            }
        }
        if (i == 0) {
            fctl.b(obj);
            aoap aoapVar2 = (aoap) this.b.d.b();
            this.a = 1;
            Object objA2 = aoapVar2.a(2, this);
            if (objA2 != fcylVar) {
                objA2 = fctx.a;
            }
            if (objA2 == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
            } else {
                fctl.b(obj);
            }
            return fctx.a;
        }
        fctl.b(obj);
        String str = this.c;
        ParticipantsTable.BindData bindData = this.d;
        anzo anzoVar = (anzo) anzp.a.createBuilder();
        anzoVar.getClass();
        anzoVar.copyOnWrite();
        anzp anzpVar = (anzp) anzoVar.instance;
        anzpVar.b = 1 | anzpVar.b;
        anzpVar.c = str;
        long jU = bindData.u();
        anzoVar.copyOnWrite();
        anzp anzpVar2 = (anzp) anzoVar.instance;
        anzpVar2.b |= 2;
        anzpVar2.d = jU;
        String strN = bindData.N();
        strN.getClass();
        anzoVar.copyOnWrite();
        anzp anzpVar3 = (anzp) anzoVar.instance;
        anzpVar3.b |= 4;
        anzpVar3.e = strN;
        evsn evsnVarBuild = anzoVar.build();
        evsnVarBuild.getClass();
        anzt anztVar = this.b;
        Object objB = anztVar.b.b();
        objB.getClass();
        anzr anzrVar = new anzr(anztVar, (anzp) evsnVarBuild, null);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new anzs(this.b, this.c, this.d, fcxyVar);
    }
}
