package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cylf implements cykn {
    private static final cqce b = cqce.g("BugleWorkQueue", "WorkQueueDebugMenuProviderImpl");
    public final fdjx a;
    private final cogw c;
    private final cbkq d;
    private final fcsu e;
    private final cazj f;
    private final Context g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cylf(cogw cogwVar, cyfw cyfwVar, cbkq cbkqVar, fcsu fcsuVar, cazj cazjVar, Context context, fdjx fdjxVar) {
        cogwVar.getClass();
        cyfwVar.getClass();
        cbkqVar.getClass();
        fcsuVar.getClass();
        cazjVar.getClass();
        context.getClass();
        fdjxVar.getClass();
        this.c = cogwVar;
        this.d = cbkqVar;
        this.e = fcsuVar;
        this.f = cazjVar;
        this.g = context;
        this.a = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(MenuItem menuItem, final Activity activity, final fdat fdatVar) {
        menuItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: cyks
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem2) {
                menuItem2.getClass();
                auvw.k(this.a.a, null, null, new cykx(fdatVar, cyfw.a(activity, Optional.empty(), Optional.empty()), null), 3);
                return false;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cykn
    public final void a(Menu menu, Activity activity) {
        menu.getClass();
        activity.getClass();
        SubMenu subMenuAddSubMenu = menu.addSubMenu("PWQ");
        subMenuAddSubMenu.getClass();
        MenuItem menuItemAdd = subMenuAddSubMenu.add("PWQ Inspector");
        menuItemAdd.getClass();
        e(menuItemAdd, activity, new cyky(this, null));
        MenuItem menuItemAdd2 = subMenuAddSubMenu.add("Run Janitor Job");
        menuItemAdd2.getClass();
        e(menuItemAdd2, activity, new cykz(this, null));
        MenuItem menuItemAdd3 = subMenuAddSubMenu.add("Check Constraints");
        menuItemAdd3.getClass();
        e(menuItemAdd3, activity, new cyla(this, null));
        MenuItem menuItemAdd4 = subMenuAddSubMenu.add("Dump PWQ Table");
        menuItemAdd4.getClass();
        e(menuItemAdd4, activity, new cylb(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cyfv cyfvVar, fcxy fcxyVar) throws Throwable {
        cylc cylcVar;
        cban cbanVar;
        fcti[] fctiVarArr;
        String str;
        cyfv cyfvVar2;
        int i;
        fcti[] fctiVarArr2;
        String str2;
        int i2;
        fcti[] fctiVarArr3;
        String str3;
        int i3;
        fcti[] fctiVarArr4;
        cban cbanVar2;
        cyfv cyfvVar3;
        String str4;
        cban cbanVar3;
        int i4;
        fcti[] fctiVarArr5;
        String str5;
        int i5;
        fcti[] fctiVarArr6;
        String str6;
        fcti[] fctiVarArr7;
        fcti[] fctiVarArr8;
        final cyfv cyfvVar4;
        if (fcxyVar instanceof cylc) {
            cylcVar = (cylc) fcxyVar;
            int i6 = cylcVar.f;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                cylcVar.f = i6 - Integer.MIN_VALUE;
            } else {
                cylcVar = new cylc(this, fcxyVar);
            }
        }
        Object objA = cylcVar.d;
        fcyl fcylVar = fcyl.a;
        int i7 = 5;
        switch (cylcVar.f) {
            case 0:
                fctl.b(objA);
                cbanVar = (cban) this.e.b();
                fctiVarArr = new fcti[6];
                pzj pzjVarA = new pzh().a();
                cylcVar.g = cyfvVar;
                cylcVar.a = cbanVar;
                cylcVar.h = fctiVarArr;
                cylcVar.b = fctiVarArr;
                str = "UNCONSTRAINED";
                cylcVar.i = "UNCONSTRAINED";
                cylcVar.c = 0;
                cylcVar.f = 1;
                objA = cbanVar.a(pzjVarA, cylcVar);
                if (objA != fcylVar) {
                    cyfvVar2 = cyfvVar;
                    i = 0;
                    fctiVarArr2 = fctiVarArr;
                    fctiVarArr[i] = new fcti(str, objA);
                    pzh pzhVar = new pzh();
                    pzhVar.c = true;
                    pzj pzjVarA2 = pzhVar.a();
                    cylcVar.g = cyfvVar2;
                    cylcVar.a = cbanVar;
                    cylcVar.h = fctiVarArr2;
                    cylcVar.b = fctiVarArr2;
                    str2 = "NOT_LOW_BATTERY";
                    cylcVar.i = "NOT_LOW_BATTERY";
                    cylcVar.c = 1;
                    cylcVar.f = 2;
                    objA = cbanVar.a(pzjVarA2, cylcVar);
                    if (objA != fcylVar) {
                        i2 = 1;
                        fctiVarArr3 = fctiVarArr2;
                        fctiVarArr3[i2] = new fcti(str2, objA);
                        pzh pzhVar2 = new pzh();
                        pzhVar2.a = true;
                        pzj pzjVarA3 = pzhVar2.a();
                        cylcVar.g = cyfvVar2;
                        cylcVar.a = cbanVar;
                        cylcVar.h = fctiVarArr2;
                        cylcVar.b = fctiVarArr2;
                        str3 = "CHARGING";
                        cylcVar.i = "CHARGING";
                        cylcVar.c = 2;
                        cylcVar.f = 3;
                        objA = cbanVar.a(pzjVarA3, cylcVar);
                        if (objA != fcylVar) {
                            i3 = 2;
                            fctiVarArr4 = fctiVarArr2;
                            cbanVar2 = cbanVar;
                            cyfvVar3 = cyfvVar2;
                            fctiVarArr4[i3] = new fcti(str3, objA);
                            pzh pzhVar3 = new pzh();
                            pzhVar3.c(2);
                            pzj pzjVarA4 = pzhVar3.a();
                            cylcVar.g = cyfvVar3;
                            cylcVar.a = cbanVar2;
                            cylcVar.h = fctiVarArr2;
                            cylcVar.b = fctiVarArr2;
                            str4 = "NET_CONNECTED";
                            cylcVar.i = "NET_CONNECTED";
                            cylcVar.c = 3;
                            cylcVar.f = 4;
                            objA = cbanVar2.a(pzjVarA4, cylcVar);
                            if (objA != fcylVar) {
                                cbanVar3 = cbanVar2;
                                i4 = 3;
                                fctiVarArr5 = fctiVarArr2;
                                fctiVarArr5[i4] = new fcti(str4, objA);
                                pzh pzhVar4 = new pzh();
                                pzhVar4.c(3);
                                pzj pzjVarA5 = pzhVar4.a();
                                cylcVar.g = cyfvVar3;
                                cylcVar.a = cbanVar3;
                                cylcVar.h = fctiVarArr2;
                                cylcVar.b = fctiVarArr2;
                                str5 = "NET_UNMETERED";
                                cylcVar.i = "NET_UNMETERED";
                                cylcVar.c = 4;
                                cylcVar.f = 5;
                                objA = cbanVar3.a(pzjVarA5, cylcVar);
                                if (objA != fcylVar) {
                                    i5 = 4;
                                    fctiVarArr6 = fctiVarArr2;
                                    fctiVarArr6[i5] = new fcti(str5, objA);
                                    pzh pzhVar5 = new pzh();
                                    pzhVar5.c(4);
                                    pzj pzjVarA6 = pzhVar5.a();
                                    cylcVar.g = cyfvVar3;
                                    cylcVar.a = fctiVarArr2;
                                    cylcVar.h = fctiVarArr2;
                                    cylcVar.b = "NET_NOT_ROAMING";
                                    cylcVar.i = null;
                                    cylcVar.c = 5;
                                    cylcVar.f = 6;
                                    objA = cbanVar3.a(pzjVarA6, cylcVar);
                                    if (objA != fcylVar) {
                                        str6 = "NET_NOT_ROAMING";
                                        fctiVarArr7 = fctiVarArr2;
                                        fctiVarArr8 = fctiVarArr7;
                                        cyfvVar4 = cyfvVar3;
                                        fctiVarArr7[i7] = new fcti(str6, objA);
                                        final Map mapG = fcwa.g(fctiVarArr8);
                                        ecem.e(new Runnable() { // from class: cyko
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                new AlertDialog.Builder(cyfvVar4.a).setTitle("PWQ Constraint Check Results").setMessage(fcva.aF(mapG.entrySet(), "\n", null, null, null, 62)).create().show();
                                            }
                                        });
                                        return fctx.a;
                                    }
                                }
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                i = cylcVar.c;
                str = cylcVar.i;
                fctiVarArr = (fcti[]) cylcVar.b;
                fctiVarArr2 = cylcVar.h;
                cbanVar = (cban) cylcVar.a;
                cyfvVar2 = cylcVar.g;
                fctl.b(objA);
                fctiVarArr[i] = new fcti(str, objA);
                pzh pzhVar6 = new pzh();
                pzhVar6.c = true;
                pzj pzjVarA22 = pzhVar6.a();
                cylcVar.g = cyfvVar2;
                cylcVar.a = cbanVar;
                cylcVar.h = fctiVarArr2;
                cylcVar.b = fctiVarArr2;
                str2 = "NOT_LOW_BATTERY";
                cylcVar.i = "NOT_LOW_BATTERY";
                cylcVar.c = 1;
                cylcVar.f = 2;
                objA = cbanVar.a(pzjVarA22, cylcVar);
                if (objA != fcylVar) {
                }
                return fcylVar;
            case 2:
                i2 = cylcVar.c;
                str2 = cylcVar.i;
                fctiVarArr3 = (fcti[]) cylcVar.b;
                fctiVarArr2 = cylcVar.h;
                cbanVar = (cban) cylcVar.a;
                cyfvVar2 = cylcVar.g;
                fctl.b(objA);
                fctiVarArr3[i2] = new fcti(str2, objA);
                pzh pzhVar22 = new pzh();
                pzhVar22.a = true;
                pzj pzjVarA32 = pzhVar22.a();
                cylcVar.g = cyfvVar2;
                cylcVar.a = cbanVar;
                cylcVar.h = fctiVarArr2;
                cylcVar.b = fctiVarArr2;
                str3 = "CHARGING";
                cylcVar.i = "CHARGING";
                cylcVar.c = 2;
                cylcVar.f = 3;
                objA = cbanVar.a(pzjVarA32, cylcVar);
                if (objA != fcylVar) {
                }
                return fcylVar;
            case 3:
                i3 = cylcVar.c;
                str3 = cylcVar.i;
                fctiVarArr4 = (fcti[]) cylcVar.b;
                fcti[] fctiVarArr9 = cylcVar.h;
                cban cbanVar4 = (cban) cylcVar.a;
                cyfvVar3 = cylcVar.g;
                fctl.b(objA);
                cbanVar2 = cbanVar4;
                fctiVarArr2 = fctiVarArr9;
                fctiVarArr4[i3] = new fcti(str3, objA);
                pzh pzhVar32 = new pzh();
                pzhVar32.c(2);
                pzj pzjVarA42 = pzhVar32.a();
                cylcVar.g = cyfvVar3;
                cylcVar.a = cbanVar2;
                cylcVar.h = fctiVarArr2;
                cylcVar.b = fctiVarArr2;
                str4 = "NET_CONNECTED";
                cylcVar.i = "NET_CONNECTED";
                cylcVar.c = 3;
                cylcVar.f = 4;
                objA = cbanVar2.a(pzjVarA42, cylcVar);
                if (objA != fcylVar) {
                }
                return fcylVar;
            case 4:
                i4 = cylcVar.c;
                str4 = cylcVar.i;
                fctiVarArr5 = (fcti[]) cylcVar.b;
                fcti[] fctiVarArr10 = cylcVar.h;
                cban cbanVar5 = (cban) cylcVar.a;
                cyfv cyfvVar5 = cylcVar.g;
                fctl.b(objA);
                cyfvVar3 = cyfvVar5;
                fctiVarArr2 = fctiVarArr10;
                cbanVar3 = cbanVar5;
                fctiVarArr5[i4] = new fcti(str4, objA);
                pzh pzhVar42 = new pzh();
                pzhVar42.c(3);
                pzj pzjVarA52 = pzhVar42.a();
                cylcVar.g = cyfvVar3;
                cylcVar.a = cbanVar3;
                cylcVar.h = fctiVarArr2;
                cylcVar.b = fctiVarArr2;
                str5 = "NET_UNMETERED";
                cylcVar.i = "NET_UNMETERED";
                cylcVar.c = 4;
                cylcVar.f = 5;
                objA = cbanVar3.a(pzjVarA52, cylcVar);
                if (objA != fcylVar) {
                }
                return fcylVar;
            case 5:
                i5 = cylcVar.c;
                str5 = cylcVar.i;
                fctiVarArr6 = (fcti[]) cylcVar.b;
                fcti[] fctiVarArr11 = cylcVar.h;
                cbanVar3 = (cban) cylcVar.a;
                cyfv cyfvVar6 = cylcVar.g;
                fctl.b(objA);
                fctiVarArr2 = fctiVarArr11;
                cyfvVar3 = cyfvVar6;
                fctiVarArr6[i5] = new fcti(str5, objA);
                pzh pzhVar52 = new pzh();
                pzhVar52.c(4);
                pzj pzjVarA62 = pzhVar52.a();
                cylcVar.g = cyfvVar3;
                cylcVar.a = fctiVarArr2;
                cylcVar.h = fctiVarArr2;
                cylcVar.b = "NET_NOT_ROAMING";
                cylcVar.i = null;
                cylcVar.c = 5;
                cylcVar.f = 6;
                objA = cbanVar3.a(pzjVarA62, cylcVar);
                if (objA != fcylVar) {
                }
                return fcylVar;
            case 6:
                i7 = cylcVar.c;
                str6 = (String) cylcVar.b;
                fctiVarArr7 = cylcVar.h;
                fctiVarArr8 = (fcti[]) cylcVar.a;
                cyfvVar4 = cylcVar.g;
                fctl.b(objA);
                fctiVarArr7[i7] = new fcti(str6, objA);
                final Map mapG2 = fcwa.g(fctiVarArr8);
                ecem.e(new Runnable() { // from class: cyko
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        new AlertDialog.Builder(cyfvVar4.a).setTitle("PWQ Constraint Check Results").setMessage(fcva.aF(mapG2.entrySet(), "\n", null, null, null, 62)).create().show();
                    }
                });
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(final cyfv cyfvVar, fcxy fcxyVar) throws Throwable {
        cyld cyldVar;
        if (fcxyVar instanceof cyld) {
            cyldVar = (cyld) fcxyVar;
            int i = cyldVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cyldVar.c = i - Integer.MIN_VALUE;
            } else {
                cyldVar = new cyld(this, fcxyVar);
            }
        }
        Object objC = cyldVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cyldVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            cbkq cbkqVar = this.d;
            eiju eijuVarC = auvw.c(cbkqVar.h, fcyi.a, fdjz.a, new cbjz(cbkqVar, null));
            cyldVar.d = cyfvVar;
            cyldVar.c = 1;
            objC = fdxs.c(eijuVarC, cyldVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cyfvVar = cyldVar.d;
            fctl.b(objC);
        }
        cbjw cbjwVar = (cbjw) objC;
        cqbd cqbdVarC = b.c();
        cqbdVarC.I("Completed Janitor Job");
        cqbdVarC.A("result", cbjwVar);
        cqbdVarC.r();
        final String strAF = fcva.aF(cbjwVar.a.entrySet(), "\n", null, null, new fdap() { // from class: cykv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                cbjx cbjxVar = (cbjx) entry.getValue();
                Set set = cbjxVar.a;
                String strAF2 = set.isEmpty() ? "   No Queues Found" : fcva.aF(set, "\n", null, null, new fdap() { // from class: cyku
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        String str2 = (String) obj2;
                        str2.getClass();
                        return " - ".concat(str2);
                    }
                }, 30);
                return str + ": (took " + cbjxVar.b.toMillis() + "ms)\n" + strAF2;
            }
        }, 30);
        final String str = "Rescheduling took " + cbjwVar.b.toMillis() + "ms";
        ecem.e(new Runnable() { // from class: cykw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                new AlertDialog.Builder(cyfvVar.a).setTitle("PWQ Janitor Job results").setMessage(strAF + "\n" + str).create().show();
            }
        });
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(final cyfv cyfvVar, fcxy fcxyVar) throws Throwable {
        cyle cyleVar;
        Throwable th;
        final fdci fdciVar;
        if (fcxyVar instanceof cyle) {
            cyleVar = (cyle) fcxyVar;
            int i = cyleVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cyleVar.c = i - Integer.MIN_VALUE;
            } else {
                cyleVar = new cyle(this, fcxyVar);
            }
        }
        Object obj = cyleVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cyleVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            final fdci fdciVar2 = new fdci();
            ecem.e(new Runnable() { // from class: cykp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    AlertDialog alertDialogCreate = new AlertDialog.Builder(cyfvVar.a).setTitle("Working").setMessage("please wait...").create();
                    alertDialogCreate.show();
                    fdciVar2.a = alertDialogCreate;
                }
            });
            try {
                eiju eijuVarI = this.f.i(new cykm(this.c, this.g, cyfvVar, new Consumer() { // from class: cykq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj2) {
                        final String str = (String) obj2;
                        str.getClass();
                        final fdci fdciVar3 = fdciVar2;
                        ecem.e(new Runnable() { // from class: cykt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                AlertDialog alertDialog = (AlertDialog) fdciVar3.a;
                                if (alertDialog != null) {
                                    alertDialog.setMessage("please wait... ".concat(str));
                                }
                            }
                        });
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                }), EnumSet.allOf(cazh.class));
                cyleVar.d = fdciVar2;
                cyleVar.c = 1;
                Object objC = fdxs.c(eijuVarI, cyleVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                obj = objC;
                fdciVar = fdciVar2;
            } catch (Throwable th2) {
                th = th2;
                fdciVar = fdciVar2;
                ecem.e(new Runnable() { // from class: cykr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        fdci fdciVar3 = fdciVar;
                        Object obj2 = fdciVar3.a;
                        obj2.getClass();
                        ((AlertDialog) obj2).dismiss();
                        fdciVar3.a = null;
                    }
                });
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdciVar = cyleVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                ecem.e(new Runnable() { // from class: cykr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        fdci fdciVar3 = fdciVar;
                        Object obj2 = fdciVar3.a;
                        obj2.getClass();
                        ((AlertDialog) obj2).dismiss();
                        fdciVar3.a = null;
                    }
                });
                throw th;
            }
        }
        ecem.e(new Runnable() { // from class: cykr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                fdci fdciVar3 = fdciVar;
                Object obj2 = fdciVar3.a;
                obj2.getClass();
                ((AlertDialog) obj2).dismiss();
                fdciVar3.a = null;
            }
        });
        return fctx.a;
    }
}
