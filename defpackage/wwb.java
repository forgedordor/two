package defpackage;

import com.google.android.apps.messaging.shared.conversation.draft.IncomingDraft;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wwb extends fcyz implements fdat {
    int a;
    final /* synthetic */ IncomingDraft b;
    final /* synthetic */ wwd c;
    final /* synthetic */ fdap d;
    Object e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wwb(fcxy fcxyVar, IncomingDraft incomingDraft, wwd wwdVar, fdap fdapVar) {
        super(2, fcxyVar);
        this.b = incomingDraft;
        this.c = wwdVar;
        this.d = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wwb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x004d, code lost:
    
        if (r10 != r0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00ab, code lost:
    
        if (r10.c.d(r7, r9) != r0) goto L18;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        vvw vvwVarC;
        Object obj2;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            IncomingDraft incomingDraft = this.b;
            fdvc fdvcVar = this.c.b.a;
            vvwVarC = wrb.c(incomingDraft, 5);
            vvw vvwVar = (vvw) fdvcVar.c();
            boolean zA = vvwVar.a();
            obj2 = vvwVar;
            if (zA) {
                fdap fdapVar = this.d;
                this.f = vvwVarC;
                this.e = vvwVar;
                this.a = 1;
                obj = fdapVar.invoke(this);
                obj3 = vvwVar;
            } else {
                ekrw ekrwVarE = wwd.a.e();
                ekrwVarE.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/replacer/DraftReplacerImpl$replaceDraft$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 58, "DraftReplacerImpl.kt")).D("Replacing draft with incoming %s parsed as %s", this.b, vvwVarC);
                wwd wwdVar = this.c;
                wwdVar.b.c(new wwc((vvw) obj2, vvwVarC));
                this.f = null;
                this.e = null;
                this.a = 2;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return true;
        }
        Object obj4 = this.e;
        vvwVarC = (vvw) this.f;
        fctl.b(obj);
        obj3 = obj4;
        obj2 = obj3;
        if (!((Boolean) obj).booleanValue()) {
            ekrw ekrwVarE2 = wwd.a.e();
            ekrwVarE2.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/replacer/DraftReplacerImpl$replaceDraft$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 53, "DraftReplacerImpl.kt")).t("Choosing not to replace existing draft %s", obj3);
            return false;
        }
        ekrw ekrwVarE3 = wwd.a.e();
        ekrwVarE3.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/replacer/DraftReplacerImpl$replaceDraft$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 58, "DraftReplacerImpl.kt")).D("Replacing draft with incoming %s parsed as %s", this.b, vvwVarC);
        wwd wwdVar2 = this.c;
        wwdVar2.b.c(new wwc((vvw) obj2, vvwVarC));
        this.f = null;
        this.e = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        wwb wwbVar = new wwb(fcxyVar, this.b, this.c, this.d);
        wwbVar.f = obj;
        return wwbVar;
    }
}
