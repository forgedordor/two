package defpackage;

import java.util.Collection;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class aoal extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ aoan d;
    final /* synthetic */ ekhx e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aoal(aoan aoanVar, ekhx ekhxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = aoanVar;
        this.e = ekhxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aoal) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object aoadVar;
        ekgb ekgbVarA;
        aoan aoanVar;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            aoadVar = new aoad();
            aoan aoanVar2 = this.d;
            ekhx ekhxVar = this.e;
            this.a = aoadVar;
            this.c = 1;
            obj = aoanVar2.h(ekhxVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                obj2 = this.b;
                aoadVar = this.a;
                fctl.b(obj);
                ekrw ekrwVarH = aoan.a.h();
                ekrwVarH.X(eksq.a, "BugleRecipientSync");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientContactDataServiceImpl$syncRecipientsWithDeletedContacts$1", "invokeSuspend", 124, "RecipientContactDataServiceImpl.kt")).r("Cleared contact data for %d recipients linked to deleted contacts", ((ekgb) obj2).size());
                this.d.l((aoad) aoadVar);
                return null;
            }
            aoadVar = this.a;
            fctl.b(obj);
            ekgbVarA = ekfv.a((Collection) obj);
            ((aoad) aoadVar).f += ekgbVarA.size();
            aoanVar = this.d;
            this.a = aoadVar;
            this.b = ekgbVarA;
            this.c = 3;
            if (aoan.n(aoanVar, null, ekgbVarA, this, 1) != fcylVar) {
                obj2 = ekgbVarA;
                ekrw ekrwVarH2 = aoan.a.h();
                ekrwVarH2.X(eksq.a, "BugleRecipientSync");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/api/messaging/recipient/sync/RecipientContactDataServiceImpl$syncRecipientsWithDeletedContacts$1", "invokeSuspend", 124, "RecipientContactDataServiceImpl.kt")).r("Cleared contact data for %d recipients linked to deleted contacts", ((ekgb) obj2).size());
                this.d.l((aoad) aoadVar);
                return null;
            }
            return fcylVar;
        }
        aoadVar = this.a;
        fctl.b(obj);
        this.a = aoadVar;
        this.c = 2;
        obj = this.d.e((List) obj, this);
        if (obj != fcylVar) {
            ekgbVarA = ekfv.a((Collection) obj);
            ((aoad) aoadVar).f += ekgbVarA.size();
            aoanVar = this.d;
            this.a = aoadVar;
            this.b = ekgbVarA;
            this.c = 3;
            if (aoan.n(aoanVar, null, ekgbVarA, this, 1) != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new aoal(this.d, this.e, fcxyVar);
    }
}
