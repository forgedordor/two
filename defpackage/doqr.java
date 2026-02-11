package defpackage;

import android.app.Activity;
import android.content.Intent;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class doqr {
    private static final ekrg b = ekrg.c("com/google/android/libraries/compose/photos/ui/requirements/MissingPhotosAppRequirementRecovery");
    public final eg a;
    private final dopm c;
    private final fctc d;
    private final adgp e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public doqr(Activity activity, dopm dopmVar, adgp adgpVar) {
        dopmVar.getClass();
        this.c = dopmVar;
        this.e = adgpVar;
        if (!(activity instanceof eg)) {
            throw new IllegalStateException("Check failed.");
        }
        this.a = (eg) activity;
        this.d = fctd.a(new fdae() { // from class: doqm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Intent launchIntentForPackage = this.a.a.getPackageManager().getLaunchIntentForPackage("com.google.android.apps.photos");
                launchIntentForPackage.getClass();
                return launchIntentForPackage;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Intent d() {
        return (Intent) this.d.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, int i2, int i3, dooy dooyVar, fcxy fcxyVar) throws Throwable {
        doqo doqoVar;
        if (fcxyVar instanceof doqo) {
            doqoVar = (doqo) fcxyVar;
            int i4 = doqoVar.c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                doqoVar.c = i4 - Integer.MIN_VALUE;
            } else {
                doqoVar = new doqo(this, fcxyVar);
            }
        }
        doqo doqoVar2 = doqoVar;
        Object objB = doqoVar2.a;
        Object obj = fcyl.a;
        int i5 = doqoVar2.c;
        if (i5 == 0) {
            fctl.b(objB);
            eg egVar = this.a;
            String string = egVar.getString(i);
            string.getClass();
            String string2 = egVar.getString(i2);
            string2.getClass();
            String string3 = egVar.getString(i3);
            string3.getClass();
            doqoVar2.c = 1;
            objB = b(string, string2, string3, dooyVar, doqoVar2);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        Boolean bool = (Boolean) objB;
        bool.booleanValue();
        return bool;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(final String str, String str2, String str3, dooy dooyVar, fcxy fcxyVar) throws Throwable {
        doqp doqpVar;
        if (fcxyVar instanceof doqp) {
            doqpVar = (doqp) fcxyVar;
            int i = doqpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                doqpVar.c = i - Integer.MIN_VALUE;
            } else {
                doqpVar = new doqp(this, fcxyVar);
            }
        }
        doqp doqpVar2 = doqpVar;
        Object objA = doqpVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = doqpVar2.c;
        if (i2 == 0) {
            fctl.b(objA);
            this.e.c(new doqb(dooyVar));
            eg egVar = this.a;
            fdap fdapVar = new fdap() { // from class: doqn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    eeji eejiVar = (eeji) obj;
                    eejiVar.getClass();
                    eejiVar.v(str);
                    return fctx.a;
                }
            };
            doqpVar2.d = dooyVar;
            doqpVar2.c = 1;
            objA = dphc.a(egVar, str2, str3, fdapVar, doqpVar2, 4);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dooyVar = doqpVar2.d;
            fctl.b(objA);
        }
        if (((Boolean) objA).booleanValue()) {
            this.e.c(new dopz(dooyVar));
            return objA;
        }
        this.e.c(new doqa(dooyVar));
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r13v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r13v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r13v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bf, code lost:
    
        if (defpackage.dpgw.b(r15, r14, r6) == r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0115, code lost:
    
        if (defpackage.dpgw.b(r15, r14, r6) == r0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0165, code lost:
    
        if (defpackage.dpgw.a(r15, "com.google.android.apps.photos", r6) != r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0175, code lost:
    
        if (r15 == r0) goto L71;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dlsu dlsuVar, dooy dooyVar, fcxy fcxyVar) throws Throwable {
        doqq doqqVar;
        eg egVar;
        doqr doqrVar;
        Object objA;
        Object objB;
        Object objA2;
        Object obj;
        Object obj2;
        dlsu dlsuVar2;
        if (fcxyVar instanceof doqq) {
            doqqVar = (doqq) fcxyVar;
            int i = doqqVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                doqqVar.e = i - Integer.MIN_VALUE;
            } else {
                doqqVar = new doqq(this, fcxyVar);
            }
        }
        doqq doqqVar2 = doqqVar;
        Object objA3 = doqqVar2.c;
        fcyl fcylVar = fcyl.a;
        switch (doqqVar2.e) {
            case 0:
                fctl.b(objA3);
                egVar = this.a;
                int iOrdinal = dooyVar.ordinal();
                if (iOrdinal == 0) {
                    doqqVar2.a = dlsuVar;
                    doqqVar2.b = egVar;
                    doqqVar2.e = 1;
                    doqrVar = this;
                    objA = doqrVar.a(R.string.install_photos_app_title, R.string.install_photos_app_to_continue, R.string.install_photos_app, dooyVar, doqqVar2);
                    if (objA != fcylVar) {
                        if (((Boolean) objA).booleanValue()) {
                            doqqVar2.a = dlsuVar;
                            doqqVar2.b = egVar;
                            doqqVar2.e = 2;
                            break;
                        }
                        dlsuVar2 = dlsuVar;
                        obj = egVar;
                        dopm dopmVar = doqrVar.c;
                        doqqVar2.a = obj;
                        doqqVar2.b = null;
                        doqqVar2.e = 7;
                        objA3 = dopmVar.a(dlsuVar2, doqqVar2);
                    }
                    return fcylVar;
                }
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        String string = egVar.getString(R.string.sign_into_photos_app_title);
                        string.getClass();
                        String string2 = egVar.getString(R.string.sign_into_photos_app_with_x_to_continue, new Object[]{dlsuVar.a});
                        string2.getClass();
                        String string3 = egVar.getString(R.string.sign_into_photos_app);
                        string3.getClass();
                        doqqVar2.a = dlsuVar;
                        doqqVar2.b = egVar;
                        doqqVar2.e = 3;
                        objB = b(string, string2, string3, dooyVar, doqqVar2);
                        if (objB != fcylVar) {
                            if (((Boolean) objB).booleanValue()) {
                                Intent intentD = d();
                                doqqVar2.a = dlsuVar;
                                doqqVar2.b = egVar;
                                doqqVar2.e = 4;
                                break;
                            }
                            doqrVar = this;
                            dlsuVar2 = dlsuVar;
                            obj = egVar;
                            dopm dopmVar2 = doqrVar.c;
                            doqqVar2.a = obj;
                            doqqVar2.b = null;
                            doqqVar2.e = 7;
                            objA3 = dopmVar2.a(dlsuVar2, doqqVar2);
                        }
                    } else {
                        if (iOrdinal != 3) {
                            throw new fctg();
                        }
                        doqqVar2.a = dlsuVar;
                        doqqVar2.b = egVar;
                        doqqVar2.e = 5;
                        objA2 = a(R.string.complete_photos_app_onboarding_title, R.string.complete_photos_app_onboarding_to_continue, R.string.complete_photos_app_onboarding, dooyVar, doqqVar2);
                        if (objA2 != fcylVar) {
                            if (((Boolean) objA2).booleanValue()) {
                                Intent intentD2 = d();
                                doqqVar2.a = dlsuVar;
                                doqqVar2.b = egVar;
                                doqqVar2.e = 6;
                                break;
                            }
                            doqrVar = this;
                            dlsuVar2 = dlsuVar;
                            obj = egVar;
                            dopm dopmVar22 = doqrVar.c;
                            doqqVar2.a = obj;
                            doqqVar2.b = null;
                            doqqVar2.e = 7;
                            objA3 = dopmVar22.a(dlsuVar2, doqqVar2);
                            break;
                        }
                    }
                    return fcylVar;
                }
                ((ekrd) b.i().h("com/google/android/libraries/compose/photos/ui/requirements/MissingPhotosAppRequirementRecovery", "tryToRecoverFrom", 61, "MissingPhotosAppRequirementRecovery.kt")).q("Google Photos sharing service is unavailable");
                doqrVar = this;
                dlsuVar2 = dlsuVar;
                obj = egVar;
                dopm dopmVar222 = doqrVar.c;
                doqqVar2.a = obj;
                doqqVar2.b = null;
                doqqVar2.e = 7;
                objA3 = dopmVar222.a(dlsuVar2, doqqVar2);
            case 1:
                Object obj3 = doqqVar2.b;
                dlsu dlsuVar3 = (dlsu) doqqVar2.a;
                fctl.b(objA3);
                egVar = obj3;
                dlsuVar = dlsuVar3;
                objA = objA3;
                doqrVar = this;
                if (((Boolean) objA).booleanValue()) {
                }
                dlsuVar2 = dlsuVar;
                obj = egVar;
                dopm dopmVar2222 = doqrVar.c;
                doqqVar2.a = obj;
                doqqVar2.b = null;
                doqqVar2.e = 7;
                objA3 = dopmVar2222.a(dlsuVar2, doqqVar2);
                break;
            case 2:
                obj = doqqVar2.b;
                obj2 = doqqVar2.a;
                dlsuVar2 = (dlsu) obj2;
                fctl.b(objA3);
                doqrVar = this;
                dopm dopmVar22222 = doqrVar.c;
                doqqVar2.a = obj;
                doqqVar2.b = null;
                doqqVar2.e = 7;
                objA3 = dopmVar22222.a(dlsuVar2, doqqVar2);
                break;
            case 3:
                Object obj4 = doqqVar2.b;
                dlsu dlsuVar4 = (dlsu) doqqVar2.a;
                fctl.b(objA3);
                egVar = obj4;
                dlsuVar = dlsuVar4;
                objB = objA3;
                if (((Boolean) objB).booleanValue()) {
                }
                doqrVar = this;
                dlsuVar2 = dlsuVar;
                obj = egVar;
                dopm dopmVar222222 = doqrVar.c;
                doqqVar2.a = obj;
                doqqVar2.b = null;
                doqqVar2.e = 7;
                objA3 = dopmVar222222.a(dlsuVar2, doqqVar2);
                break;
            case 4:
                obj = doqqVar2.b;
                obj2 = doqqVar2.a;
                dlsuVar2 = (dlsu) obj2;
                fctl.b(objA3);
                doqrVar = this;
                dopm dopmVar2222222 = doqrVar.c;
                doqqVar2.a = obj;
                doqqVar2.b = null;
                doqqVar2.e = 7;
                objA3 = dopmVar2222222.a(dlsuVar2, doqqVar2);
                break;
            case 5:
                Object obj5 = doqqVar2.b;
                dlsu dlsuVar5 = (dlsu) doqqVar2.a;
                fctl.b(objA3);
                egVar = obj5;
                dlsuVar = dlsuVar5;
                objA2 = objA3;
                if (((Boolean) objA2).booleanValue()) {
                }
                doqrVar = this;
                dlsuVar2 = dlsuVar;
                obj = egVar;
                dopm dopmVar22222222 = doqrVar.c;
                doqqVar2.a = obj;
                doqqVar2.b = null;
                doqqVar2.e = 7;
                objA3 = dopmVar22222222.a(dlsuVar2, doqqVar2);
                break;
            case 6:
                obj = doqqVar2.b;
                obj2 = doqqVar2.a;
                dlsuVar2 = (dlsu) obj2;
                fctl.b(objA3);
                doqrVar = this;
                dopm dopmVar222222222 = doqrVar.c;
                doqqVar2.a = obj;
                doqqVar2.b = null;
                doqqVar2.e = 7;
                objA3 = dopmVar222222222.a(dlsuVar2, doqqVar2);
                break;
            case 7:
                obj = (eg) doqqVar2.a;
                fctl.b(objA3);
                dooy dooyVar2 = (dooy) objA3;
                if (dooyVar2 == null) {
                    return null;
                }
                int iOrdinal2 = dooyVar2.ordinal();
                if (iOrdinal2 == 0) {
                    dphh.b((Activity) obj, R.string.photos_app_installation_required);
                    return dooyVar2;
                }
                if (iOrdinal2 == 1) {
                    dphh.b((Activity) obj, R.string.photos_app_sharing_unavailable_try_again_later);
                    return dooyVar2;
                }
                if (iOrdinal2 == 2) {
                    dphh.b((Activity) obj, R.string.photos_app_sign_in_required);
                    return dooyVar2;
                }
                if (iOrdinal2 != 3) {
                    throw new fctg();
                }
                dphh.b((Activity) obj, R.string.photos_app_onboarding_required);
                return dooyVar2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
