package defpackage;

import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dauo extends fcyz implements fdat {
    Object a;
    Object b;
    boolean c;
    int d;
    final /* synthetic */ daut e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dauo(daut dautVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = dautVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dauo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objB;
        ctch ctchVar;
        Object objA;
        daut dautVar;
        efwo efwoVar;
        Object objC;
        ctch ctchVar2;
        efwo efwoVar2;
        Object objB2;
        boolean z;
        dauh dauhVar;
        Object objB3;
        ctcj ctcjVar;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        if (i == 0) {
            fctl.b(obj);
            daut dautVar2 = this.e;
            Optional optional = (Optional) dautVar2.k.b();
            final fdap fdapVar = new fdap() { // from class: daum
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(((aidh) obj2).b());
                }
            };
            if (((Boolean) optional.map(new Function() { // from class: daun
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return fdapVar.invoke(obj2);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).orElse(false)).booleanValue()) {
                ekrw ekrwVarH = daut.b.h();
                ekrwVarH.X(eksq.a, "BugleWelcome");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/welcome/v1/WelcomeFlowV1EntryPointImpl$getWelcomeFlowLaunchPathDataSource$1$loadData$1", "invokeSuspend", 109, "WelcomeFlowV1EntryPointImpl.kt")).q("Skip welcome flow due to retail mode or manually disabled.");
                return new daui(dauh.a, ctcj.WELCOME_FLOW_UNSPECIFIED, false);
            }
            ctcm ctcmVar = (ctcm) dautVar2.f.b();
            this.d = 1;
            objB = ctcmVar.b(this);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else if (i == 1) {
            fctl.b(obj);
            objB = obj;
        } else {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        ctcjVar = (ctcj) this.b;
                        dauhVar = (dauh) this.a;
                        fctl.b(obj);
                        objB3 = obj;
                        return new daui(dauhVar, ctcjVar, ((Boolean) objB3).booleanValue());
                    }
                    z = this.c;
                    fctl.b(obj);
                    objB2 = obj;
                    if (((Boolean) objB2).booleanValue()) {
                        ekrw ekrwVarH2 = daut.b.h();
                        ekrwVarH2.X(eksq.a, "BugleWelcome");
                        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/welcome/v1/WelcomeFlowV1EntryPointImpl$getWelcomeFlowLaunchPathDataSource$1$loadData$1", "invokeSuspend", 152, "WelcomeFlowV1EntryPointImpl.kt")).q("Launch the flow since user took the action to use without an account before adding the account to the device.");
                        return new daui(dauh.c, z ? ctcj.WELCOME_FLOW_EXPRESS_SIGN_IN_NEW_USER : ctcj.WELCOME_FLOW_EXPRESS_SIGN_IN_EXISTING_USER, true);
                    }
                    return new daui(dauh.a, ctcj.WELCOME_FLOW_UNSPECIFIED, false);
                }
                efwoVar2 = (efwo) this.b;
                ctch ctchVar3 = (ctch) this.a;
                fctl.b(obj);
                ctchVar2 = ctchVar3;
                objC = obj;
                boolean zBooleanValue = ((Boolean) objC).booleanValue();
                daut dautVar3 = this.e;
                boolean z2 = ((crqv) dautVar3.i.b()).e("conversation_list_last_popup_show_timestamp_ms", 0L) > 0;
                if (ctchVar2 != ctch.ACTION_UNSPECIFIED) {
                    ekrw ekrwVarH3 = daut.b.h();
                    ekrwVarH3.X(eksq.a, "BugleWelcome");
                    ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/welcome/v1/WelcomeFlowV1EntryPointImpl$getWelcomeFlowLaunchPathDataSource$1$loadData$1", "invokeSuspend", 121, "WelcomeFlowV1EntryPointImpl.kt")).q("launch the flow for the 1st time.");
                    if (!zBooleanValue) {
                        return new daui(dauh.b, ctcj.WELCOME_FLOW_ALREADY_SIGNED_IN, true);
                    }
                    dauhVar = dauh.c;
                    ctcj ctcjVar2 = z2 ? ctcj.WELCOME_FLOW_EXPRESS_SIGN_IN_NEW_USER : ctcj.WELCOME_FLOW_EXPRESS_SIGN_IN_EXISTING_USER;
                    this.a = dauhVar;
                    this.b = ctcjVar2;
                    this.d = 4;
                    objB3 = dautVar3.b(this);
                    if (objB3 == fcylVar) {
                        return fcylVar;
                    }
                    ctcjVar = ctcjVar2;
                    return new daui(dauhVar, ctcjVar, ((Boolean) objB3).booleanValue());
                }
                if (!zBooleanValue && !fdbq.f(dautVar3.d, efwoVar2)) {
                    ekrw ekrwVarH4 = daut.b.h();
                    ekrwVarH4.X(eksq.a, "BugleWelcome");
                    ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/welcome/v1/WelcomeFlowV1EntryPointImpl$getWelcomeFlowLaunchPathDataSource$1$loadData$1", "invokeSuspend", 142, "WelcomeFlowV1EntryPointImpl.kt")).q("launch the flow since the account has changed.");
                    return new daui(dauh.b, ctcj.WELCOME_FLOW_ACCOUNT_SWITCH, true);
                }
                if (ctchVar2 == ctch.ACTION_USE_WITHOUT_AN_ACCOUNT) {
                    this.a = null;
                    this.b = null;
                    this.c = z2;
                    this.d = 5;
                    objB2 = dautVar3.b(this);
                    if (objB2 == fcylVar) {
                        return fcylVar;
                    }
                    z = z2;
                    if (((Boolean) objB2).booleanValue()) {
                    }
                }
                return new daui(dauh.a, ctcj.WELCOME_FLOW_UNSPECIFIED, false);
            }
            ctchVar = (ctch) this.a;
            fctl.b(obj);
            objA = obj;
            dautVar = this.e;
            efwoVar = (efwo) objA;
            if (!fdbq.f(efwoVar, dautVar.d) && ctchVar == ctch.ACTION_ACCEPT_NOTICE) {
                ekrw ekrwVarH5 = daut.b.h();
                ekrwVarH5.X(eksq.a, "BugleWelcome");
                ((ekrd) ekrwVarH5.h("com/google/android/apps/messaging/welcome/v1/WelcomeFlowV1EntryPointImpl$getWelcomeFlowLaunchPathDataSource$1$loadData$1", "invokeSuspend", 115, "WelcomeFlowV1EntryPointImpl.kt")).q("Skip welcome flow since user has already accepted the notice.");
                return new daui(dauh.a, ctcj.WELCOME_FLOW_UNSPECIFIED, false);
            }
            this.a = ctchVar;
            this.b = efwoVar;
            this.d = 3;
            objC = dautVar.c(this);
            if (objC != fcylVar) {
                return fcylVar;
            }
            ctchVar2 = ctchVar;
            efwoVar2 = efwoVar;
            boolean zBooleanValue2 = ((Boolean) objC).booleanValue();
            daut dautVar32 = this.e;
            if (((crqv) dautVar32.i.b()).e("conversation_list_last_popup_show_timestamp_ms", 0L) > 0) {
            }
            if (ctchVar2 != ctch.ACTION_UNSPECIFIED) {
            }
        }
        ctchVar = (ctch) objB;
        ctcm ctcmVar2 = (ctcm) this.e.f.b();
        this.a = ctchVar;
        this.d = 2;
        objA = ctcmVar2.a(this);
        if (objA == fcylVar) {
            return fcylVar;
        }
        dautVar = this.e;
        efwoVar = (efwo) objA;
        if (!fdbq.f(efwoVar, dautVar.d)) {
        }
        this.a = ctchVar;
        this.b = efwoVar;
        this.d = 3;
        objC = dautVar.c(this);
        if (objC != fcylVar) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dauo(this.e, fcxyVar);
    }
}
