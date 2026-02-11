package defpackage;

import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class chkw extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ egbv c;
    final /* synthetic */ chkx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chkw(egbv egbvVar, chkx chkxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = egbvVar;
        this.d = chkxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((chkw) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        efwo efwoVar;
        fcyl fcylVar = fcyl.a;
        if (this.b != 0) {
            obj2 = this.a;
            fctl.b(obj);
        } else {
            fctl.b(obj);
            egbv egbvVar = this.c;
            Object objB = this.d.c.b();
            objB.getClass();
            ctcm ctcmVar = (ctcm) fdct.b((Optional) objB);
            efwo efwoVar2 = ((egdc) egbvVar).a;
            if (ctcmVar == null) {
                obj2 = efwoVar2;
                efwoVar = null;
                if (efwoVar != null || fdbq.f(efwoVar, obj2)) {
                    ekrw ekrwVarH = chkx.a.h();
                    ekrwVarH.X(eksq.a, "BugleProfiles");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/profile/cleanup/ProfilesAccountCleanupInterceptor$cleanUpAccount$1", "invokeSuspend", 60, "ProfilesAccountCleanupInterceptor.kt")).q("Account disabled/removed, cleaning up profiles data");
                    Optional optional = (Optional) this.d.b.b();
                    final fdap fdapVar = new fdap() { // from class: chku
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj3) {
                            ((chlb) obj3).a();
                            return fctx.a;
                        }
                    };
                    optional.ifPresent(new Consumer() { // from class: chkv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj3) {
                            fdapVar.invoke(obj3);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                } else {
                    ekrw ekrwVarH2 = chkx.a.h();
                    ekrwVarH2.X(eksq.a, "BugleProfiles");
                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/profile/cleanup/ProfilesAccountCleanupInterceptor$cleanUpAccount$1", "invokeSuspend", 65, "ProfilesAccountCleanupInterceptor.kt")).q("Account disabled/removed but not current signed in account, not cleaning up data");
                }
                return fctx.a;
            }
            this.a = efwoVar2;
            this.b = 1;
            Object objA = ctcmVar.a(this);
            if (objA == fcylVar) {
                return fcylVar;
            }
            obj2 = efwoVar2;
            obj = objA;
        }
        efwoVar = (efwo) obj;
        if (efwoVar != null) {
            ekrw ekrwVarH3 = chkx.a.h();
            ekrwVarH3.X(eksq.a, "BugleProfiles");
            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/profile/cleanup/ProfilesAccountCleanupInterceptor$cleanUpAccount$1", "invokeSuspend", 60, "ProfilesAccountCleanupInterceptor.kt")).q("Account disabled/removed, cleaning up profiles data");
            Optional optional2 = (Optional) this.d.b.b();
            final fdap fdapVar2 = new fdap() { // from class: chku
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj3) {
                    ((chlb) obj3).a();
                    return fctx.a;
                }
            };
            optional2.ifPresent(new Consumer() { // from class: chkv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj3) {
                    fdapVar2.invoke(obj3);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new chkw(this.c, this.d, fcxyVar);
    }
}
