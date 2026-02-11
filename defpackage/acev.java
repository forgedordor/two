package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class acev extends fcyz implements fdat {
    int a;
    final /* synthetic */ acex b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public acev(acex acexVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = acexVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((acev) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00dc, code lost:
    
        if (defpackage.fdxs.c(r12, r11) == r0) goto L28;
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
            if (i != 1) {
                this.b.e.h(agfx.a);
            }
            return fctx.a;
        }
        ekrw ekrwVarH = acex.a.h();
        ekrwVarH.X(eksq.a, "BugleAccountSignOut");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/gaia/signoutaccount/screen/SignOutAccountScreenUiAdapterImpl$onPositiveClick$1", "invokeSuspend", 107, "SignOutAccountScreenUiAdapterImpl.kt")).q("User clicked positive button on sign out screen");
        acex acexVar = this.b;
        acexVar.l.f(false);
        this.a = 1;
        obj = acexVar.d.a(this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        accp accpVar = (accp) obj;
        accq accqVarB = accq.b(accpVar.b);
        if (accqVarB == null) {
            accqVarB = accq.UNRECOGNIZED;
        }
        accqVarB.getClass();
        accq accqVar = accq.PAS_READY_TO_SIGN_OUT;
        acdi acdiVar = accqVarB == accqVar ? acdi.SOAFS_SIGNING_OUT_NO_D13Y_TOGGLE : acdi.SOAFS_FAILED_TO_SIGN_OUT_UNKNOWN;
        ekrw ekrwVarH2 = acex.a.h();
        ekrwVarH2.X(eksq.a, "BugleAccountSignOut");
        ekrd ekrdVar = (ekrd) ekrwVarH2;
        ekrdVar.X(new ekrz("sign_out_account_finish_state", acdi.class, false, false), acdiVar);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/gaia/signoutaccount/screen/SignOutAccountScreenUiAdapterImpl$onPositiveClick$1", "invokeSuspend", 120, "SignOutAccountScreenUiAdapterImpl.kt")).q("Finishing sign out");
        acex acexVar2 = this.b;
        acei aceiVar = (acei) acexVar2.f.b();
        acdiVar.getClass();
        ((ains) aceiVar.a.b()).e("Bugle.SignOutAccount.SignOutClicked.Count", acdiVar.a());
        accq accqVarB2 = accq.b(accpVar.b);
        if (accqVarB2 == null) {
            accqVarB2 = accq.UNRECOGNIZED;
        }
        if (accqVarB2 == accqVar) {
            if (acexVar2.c.a == null) {
                Optional optional = (Optional) acexVar2.g.b();
                final fdap fdapVar = new fdap() { // from class: acet
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        ((chlb) obj2).a();
                        return fctx.a;
                    }
                };
                optional.ifPresent(new Consumer() { // from class: aceu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj2) {
                        fdapVar.invoke(obj2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
            eiju eijuVarD = ((cdku) acexVar2.k.b()).d(cdjs.GSOS_INTENTIONALLY_SIGNED_OUT);
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new acev(this.b, fcxyVar);
    }
}
