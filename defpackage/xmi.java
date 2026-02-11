package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class xmi extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ xmm d;
    final /* synthetic */ String e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xmi(xmm xmmVar, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = xmmVar;
        this.e = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((xmi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x009c, code lost:
    
        if (r8.c(r2, r1, r7) != r0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        aoer aoerVar;
        alqm alqmVar;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            xmm xmmVar = this.d;
            this.c = 1;
            obj = fdtc.c(xmmVar.c, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            Object obj2 = this.b;
            Object obj3 = this.a;
            fctl.b(obj);
            alqmVar = obj2;
            aoerVar = obj3;
            xmm xmmVar2 = this.d;
            SelfIdentityId selfIdentityIdH = aoerVar.h();
            alqmVar.getClass();
            this.a = null;
            this.b = null;
            this.c = 3;
        }
        aoer aoerVar2 = (aoer) obj;
        if (aoerVar2 != null) {
            ekrw ekrwVarE = xmm.a.e();
            ekrwVarE.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/selfphonenumber/EnterSelfPhoneNumberDialogImpl$savePhoneNumber$1", "invokeSuspend", 71, "EnterSelfPhoneNumberDialogImpl.kt")).t("Updating phone number for selfId: %s", aoerVar2.h());
            xmm xmmVar3 = this.d;
            alqm alqmVarN = ((alrj) xmmVar3.d.b()).n(this.e);
            eiju eijuVarB = xmmVar3.e.a(aoerVar2.b()).b(Optional.of(alqmVarN));
            this.a = aoerVar2;
            this.b = alqmVarN;
            this.c = 2;
            Object objC = fdxs.c(eijuVarB, this);
            if (objC != fcylVar) {
                aoerVar = aoerVar2;
                obj = objC;
                alqmVar = alqmVarN;
                xmm xmmVar22 = this.d;
                SelfIdentityId selfIdentityIdH2 = aoerVar.h();
                alqmVar.getClass();
                this.a = null;
                this.b = null;
                this.c = 3;
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new xmi(this.d, this.e, fcxyVar);
    }
}
