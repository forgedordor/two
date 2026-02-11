package defpackage;

import android.app.Notification;
import android.os.Build;
import com.google.android.apps.messaging.shared.datamodel.workqueue.foregroundservice.BugleDataSyncForegroundService;
import j$.util.Optional;
import java.io.Closeable;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbmh {
    private static final cqce b = cqce.g("BugleWorkQueue", "WorkQueueWorkerRunner");
    public final cbod a;
    private final cogw c;
    private final cbmx d;
    private final caxe e;
    private final fdjx f;
    private final feav g;
    private final feav h;
    private final Map i;
    private final Map j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbmh(cogw cogwVar, cbod cbodVar, cbmx cbmxVar, caxe caxeVar, fdjx fdjxVar) {
        cogwVar.getClass();
        cbmxVar.getClass();
        caxeVar.getClass();
        fdjxVar.getClass();
        this.c = cogwVar;
        this.a = cbodVar;
        this.d = cbmxVar;
        this.e = caxeVar;
        this.f = fdjxVar;
        this.g = new feaz();
        this.h = new feaz();
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(eiju eijuVar, caya cayaVar) {
        caxl caxlVar = (caxl) cayaVar;
        Notification notification = caxlVar.g;
        if (notification == null) {
            throw new IllegalStateException("ForegroundServiceNotification cannot be null.");
        }
        Optional optional = caxlVar.k;
        if (optional == null || optional.isEmpty()) {
            throw new IllegalStateException("Foreground service type cannot be null or empty.");
        }
        int iIntValue = ((Number) optional.get()).intValue();
        Class<BugleDataSyncForegroundService> cls = null;
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2048) {
                    throw new IllegalStateException(a.g(iIntValue, "Unexpected foreground service type: "));
                }
            } else if (Build.VERSION.SDK_INT >= 29) {
                cls = BugleDataSyncForegroundService.class;
            }
        }
        if (cls == null) {
            this.e.e(eijuVar, notification, 13);
        } else {
            this.e.g(eijuVar, notification, cls, ((Number) optional.get()).intValue());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(fdkf fdkfVar, caya cayaVar) {
        caze cazeVar = ((caxl) cayaVar).b;
        eiju eijuVarA = auvw.a(fdkfVar);
        if (cazeVar != null) {
            int iOrdinal = cazeVar.ordinal();
            if (iOrdinal == 0) {
                Objects.toString(cazeVar);
                throw new IllegalStateException("Unexpected value: ".concat(cazeVar.toString()));
            }
            if (iOrdinal == 1 || iOrdinal == 2) {
                try {
                    caxe caxeVar = this.e;
                    caxeVar.c(eijuVarA);
                    caxeVar.a(eijuVarA);
                    return;
                } catch (IllegalStateException unused) {
                    b.p("unable to attach service - probably in background already");
                    if (cazeVar == caze.BACKGROUND_SERVICE_FALLBACK_TO_FOREGROUND_SERVICE) {
                        g(eijuVarA, cayaVar);
                        return;
                    }
                    return;
                }
            }
            if (iOrdinal == 3) {
                this.e.c(eijuVarA);
                g(eijuVarA, cayaVar);
                return;
            }
        }
        b.p("Unspecified KeepAliveStrategy.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5 A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:31:0x0086, B:33:0x0091, B:35:0x0097, B:36:0x00a5, B:38:0x00af), top: B:60:0x0086, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00af A[Catch: all -> 0x00d9, TRY_LEAVE, TryCatch #1 {all -> 0x00d9, blocks: (B:31:0x0086, B:33:0x0091, B:35:0x0097, B:36:0x00a5, B:38:0x00af), top: B:60:0x0086, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c3 A[Catch: all -> 0x00de, TRY_LEAVE, TryCatch #3 {all -> 0x00de, blocks: (B:41:0x00be, B:43:0x00c3, B:51:0x00da, B:52:0x00dd, B:28:0x006e, B:31:0x0086, B:33:0x0091, B:35:0x0097, B:36:0x00a5, B:38:0x00af), top: B:63:0x006e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fcxy fcxyVar) {
        cblv cblvVar;
        feav feavVar;
        String str2;
        feav feavVar2;
        Throwable th;
        feav feavVar3;
        EnumSet enumSet;
        fctx fctxVar;
        fdkf fdkfVar;
        if (fcxyVar instanceof cblv) {
            cblvVar = (cblv) fcxyVar;
            int i = cblvVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cblvVar.d = i - Integer.MIN_VALUE;
            } else {
                cblvVar = new cblv(this, fcxyVar);
            }
        }
        Object obj = cblvVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cblvVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                feavVar = this.g;
                cblvVar.a = str;
                cblvVar.e = (feaz) feavVar;
                cblvVar.d = 1;
                if (feavVar.b(cblvVar) != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    feavVar3 = (feav) cblvVar.a;
                    try {
                        fctl.b(obj);
                        fctxVar = fctx.a;
                        feavVar = feavVar3;
                        return fctxVar;
                    } catch (Throwable th2) {
                        th = th2;
                        feavVar3.d();
                        throw th;
                    }
                }
                feavVar2 = cblvVar.f;
                feaz feazVar = cblvVar.e;
                str2 = (String) cblvVar.a;
                try {
                    fctl.b(obj);
                    feavVar = feazVar;
                    try {
                        enumSet = (EnumSet) this.j.get(str2);
                        fctxVar = null;
                        if (enumSet != null || enumSet.isEmpty()) {
                            fdkfVar = (fdkf) this.i.remove(str2);
                            if (fdkfVar == null) {
                                b.p(a.a(str2, "Cancelling worker in queue ", " because all runners have been detached"));
                            }
                            if (fdkfVar != null) {
                                cblvVar.a = feavVar;
                                cblvVar.e = null;
                                cblvVar.f = null;
                                cblvVar.d = 3;
                                if (fdlw.a(fdkfVar, cblvVar) != fcylVar) {
                                    feavVar3 = feavVar;
                                    fctxVar = fctx.a;
                                    feavVar = feavVar3;
                                }
                                return fcylVar;
                            }
                            return fctxVar;
                        }
                        b.q(a.a(str2, "Continuing worker execution in ", " because it still has at least one attached runner"));
                        fdkfVar = null;
                        if (fdkfVar != null) {
                        }
                        return fctxVar;
                    } finally {
                        feavVar2.d();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    feavVar3 = feazVar;
                    feavVar3.d();
                    throw th;
                }
            }
            feaz feazVar2 = cblvVar.e;
            String str3 = (String) cblvVar.a;
            fctl.b(obj);
            feavVar = feazVar2;
            str = str3;
            feav feavVar4 = this.h;
            cblvVar.a = str;
            cblvVar.e = (feaz) feavVar;
            cblvVar.f = (feaz) feavVar4;
            cblvVar.d = 2;
            if (feavVar4.b(cblvVar) != fcylVar) {
                str2 = str;
                feavVar2 = feavVar4;
                enumSet = (EnumSet) this.j.get(str2);
                fctxVar = null;
                if (enumSet != null) {
                    fdkfVar = (fdkf) this.i.remove(str2);
                    if (fdkfVar == null) {
                        fdkfVar = null;
                    }
                    if (fdkfVar != null) {
                    }
                }
                return fctxVar;
            }
            return fcylVar;
        } catch (Throwable th4) {
            feav feavVar5 = feavVar;
            th = th4;
            feavVar3 = feavVar5;
            feavVar3.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, fcxy fcxyVar) throws Throwable {
        cblw cblwVar;
        feav feavVar;
        if (fcxyVar instanceof cblw) {
            cblwVar = (cblw) fcxyVar;
            int i = cblwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cblwVar.c = i - Integer.MIN_VALUE;
            } else {
                cblwVar = new cblw(this, fcxyVar);
            }
        }
        Object obj = cblwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cblwVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            feavVar = this.h;
            cblwVar.d = str;
            cblwVar.e = (feaz) feavVar;
            cblwVar.c = 1;
            if (feavVar.b(cblwVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feaz feazVar = cblwVar.e;
            String str2 = cblwVar.d;
            fctl.b(obj);
            feavVar = feazVar;
            str = str2;
        }
        try {
            this.j.remove(str);
            fdkf fdkfVar = (fdkf) this.i.remove(str);
            if (fdkfVar == null || !fdkfVar.v()) {
                throw new IllegalStateException(a.h(fdkfVar, "Invalid state: ", " is not active when being completed"));
            }
            b.p(a.x(str, " work has completed."));
            return fctx.a;
        } finally {
            feavVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, cblu cbluVar, fcxy fcxyVar) throws Throwable {
        cblx cblxVar;
        feav feavVar;
        if (fcxyVar instanceof cblx) {
            cblxVar = (cblx) fcxyVar;
            int i = cblxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cblxVar.c = i - Integer.MIN_VALUE;
            } else {
                cblxVar = new cblx(this, fcxyVar);
            }
        }
        Object obj = cblxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cblxVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            feavVar = this.h;
            cblxVar.d = str;
            cblxVar.e = cbluVar;
            cblxVar.f = (feaz) feavVar;
            cblxVar.c = 1;
            if (feavVar.b(cblxVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feaz feazVar = cblxVar.f;
            cbluVar = cblxVar.e;
            String str2 = cblxVar.d;
            fctl.b(obj);
            feavVar = feazVar;
            str = str2;
        }
        try {
            EnumSet enumSet = (EnumSet) this.j.get(str);
            if (enumSet != null) {
                enumSet.remove(cbluVar);
            }
            return fctx.a;
        } finally {
            feavVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v12, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009e A[Catch: all -> 0x0137, TryCatch #0 {all -> 0x0137, blocks: (B:25:0x0096, B:27:0x009e, B:28:0x00aa, B:30:0x00b2, B:32:0x00ba, B:35:0x00d9, B:40:0x0121, B:36:0x00eb, B:39:0x0115, B:44:0x0131, B:45:0x0136), top: B:54:0x0096, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b2 A[Catch: all -> 0x0137, TryCatch #0 {all -> 0x0137, blocks: (B:25:0x0096, B:27:0x009e, B:28:0x00aa, B:30:0x00b2, B:32:0x00ba, B:35:0x00d9, B:40:0x0121, B:36:0x00eb, B:39:0x0115, B:44:0x0131, B:45:0x0136), top: B:54:0x0096, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0131 A[Catch: all -> 0x0137, TRY_ENTER, TryCatch #0 {all -> 0x0137, blocks: (B:25:0x0096, B:27:0x009e, B:28:0x00aa, B:30:0x00b2, B:32:0x00ba, B:35:0x00d9, B:40:0x0121, B:36:0x00eb, B:39:0x0115, B:44:0x0131, B:45:0x0136), top: B:54:0x0096, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, cblu cbluVar, Runnable runnable, caya cayaVar, fcxy fcxyVar) throws Throwable {
        cbly cblyVar;
        feav feavVar;
        Runnable runnable2;
        feav feavVar2;
        Runnable runnable3;
        caya cayaVar2;
        String str2;
        cblu cbluVar2;
        feav feavVar3;
        Object objNoneOf;
        if (fcxyVar instanceof cbly) {
            cblyVar = (cbly) fcxyVar;
            int i = cblyVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cblyVar.d = i - Integer.MIN_VALUE;
            } else {
                cblyVar = new cbly(this, fcxyVar);
            }
        }
        Object obj = cblyVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cblyVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                feavVar = this.g;
                cblyVar.e = str;
                cblyVar.f = cbluVar;
                cblyVar.a = runnable;
                cblyVar.g = (caxl) cayaVar;
                cblyVar.h = (feaz) feavVar;
                cblyVar.d = 1;
                runnable2 = runnable;
                if (feavVar.b(cblyVar) != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                feavVar3 = cblyVar.i;
                feavVar2 = cblyVar.h;
                cayaVar2 = cblyVar.g;
                Object obj2 = cblyVar.a;
                cbluVar2 = cblyVar.f;
                str2 = cblyVar.e;
                try {
                    fctl.b(obj);
                    runnable3 = obj2;
                    try {
                        Map map = this.j;
                        objNoneOf = map.get(str2);
                        if (objNoneOf == null) {
                            objNoneOf = EnumSet.noneOf(cblu.class);
                            objNoneOf.getClass();
                            map.put(str2, objNoneOf);
                        }
                        if (((EnumSet) objNoneOf).add(cbluVar2)) {
                            throw new cblt(str2, cbluVar2);
                        }
                        Map map2 = this.i;
                        if (map2.containsKey(str2)) {
                            cqce cqceVar = b;
                            cqceVar.p("Attaching " + cbluVar2 + " to existing worker for queue " + str2);
                            if (cbluVar2 == cblu.b && cayaVar2 != null) {
                                cqceVar.p("Adding KeepAlive to an already-running worker");
                                Object obj3 = map2.get(str2);
                                obj3.getClass();
                                h((fdkf) obj3, cayaVar2);
                            }
                        } else {
                            b.q(a.m(cbluVar2, str2, "Starting a new worker for queue ", " from "));
                            map2.put(str2, fdin.b(this.f, eicg.a(fcyi.a), fdjz.a, new cblz(null, this, str2, runnable3)));
                            if (cbluVar2 == cblu.b && cayaVar2 != null) {
                                Object obj4 = map2.get(str2);
                                obj4.getClass();
                                h((fdkf) obj4, cayaVar2);
                            }
                        }
                        Object obj5 = map2.get(str2);
                        obj5.getClass();
                        fdkf fdkfVar = (fdkf) obj5;
                        feavVar3.d();
                        return fdkfVar;
                    } finally {
                        feavVar3.d();
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            }
            feaz feazVar = cblyVar.h;
            cayaVar = cblyVar.g;
            Object obj6 = cblyVar.a;
            cbluVar = cblyVar.f;
            String str3 = cblyVar.e;
            fctl.b(obj);
            feavVar = feazVar;
            str = str3;
            runnable2 = obj6;
            feav feavVar4 = this.h;
            cblyVar.e = str;
            cblyVar.f = cbluVar;
            cblyVar.a = runnable2;
            cblyVar.g = (caxl) cayaVar;
            cblyVar.h = (feaz) feavVar;
            cblyVar.i = (feaz) feavVar4;
            cblyVar.d = 2;
            if (feavVar4.b(cblyVar) != fcylVar) {
                caya cayaVar3 = cayaVar;
                runnable3 = runnable2;
                cayaVar2 = cayaVar3;
                str2 = str;
                cbluVar2 = cbluVar;
                feavVar2 = feavVar;
                feavVar3 = feavVar4;
                Map map3 = this.j;
                objNoneOf = map3.get(str2);
                if (objNoneOf == null) {
                }
                if (((EnumSet) objNoneOf).add(cbluVar2)) {
                }
            }
            return fcylVar;
        } catch (Throwable th2) {
            th = th2;
            feavVar2 = feavVar;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x0022 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: cblu */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: java.lang.String */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
    
        if (r0 != r7) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, cblu cbluVar, Runnable runnable, caya cayaVar, fcxy fcxyVar) throws Throwable {
        cbmb cbmbVar;
        String str2;
        cblu cbluVar2;
        if (fcxyVar instanceof cbmb) {
            cbmbVar = (cbmb) fcxyVar;
            int i = cbmbVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbmbVar.d = i - Integer.MIN_VALUE;
            } else {
                cbmbVar = new cbmb(this, fcxyVar);
            }
        }
        cbmb cbmbVar2 = cbmbVar;
        Object objD = cbmbVar2.b;
        Object obj = fcyl.a;
        cblu cbluVar3 = cbmbVar2.d;
        String str3 = 1;
        try {
        } catch (CancellationException e) {
            b.p("Runner " + cbluVar3 + " cancelled for " + str3);
            fcyh fcyhVarA = eicg.a(fdmk.a);
            cbma cbmaVar = new cbma(null, this, str3, cbluVar3);
            cbmbVar2.a = e;
            cbmbVar2.e = null;
            cbmbVar2.d = 3;
            if (fdin.a(fcyhVarA, cbmaVar, cbmbVar2) != obj) {
                throw e;
            }
        }
        if (cbluVar3 == 0) {
            fctl.b(objD);
            cbmbVar2.a = str;
            cbmbVar2.e = cbluVar;
            cbmbVar2.d = 1;
            objD = d(str, cbluVar, runnable, cayaVar, cbmbVar2);
            if (objD != obj) {
                str2 = str;
                cbluVar2 = cbluVar;
            }
            return obj;
        }
        if (cbluVar3 != 1) {
            if (cbluVar3 != 2) {
                if (cbluVar3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                CancellationException cancellationException = (CancellationException) cbmbVar2.a;
                fctl.b(objD);
                throw cancellationException;
            }
            cblu cbluVar4 = cbmbVar2.e;
            String str4 = (String) cbmbVar2.a;
            fctl.b(objD);
            cbluVar3 = cbluVar4;
            str3 = str4;
            return (qap) objD;
        }
        cblu cbluVar5 = cbmbVar2.e;
        String str5 = (String) cbmbVar2.a;
        fctl.b(objD);
        cbluVar2 = cbluVar5;
        str2 = str5;
        fdkf fdkfVar = (fdkf) objD;
        cbmbVar2.a = str2;
        cbmbVar2.e = cbluVar2;
        cbmbVar2.d = 2;
        objD = fdkfVar.c(cbmbVar2);
        cbluVar3 = cbluVar2;
        str3 = str2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, Runnable runnable, fcxy fcxyVar) {
        cbmc cbmcVar;
        Throwable th;
        ?? r3;
        eieu eieuVarA;
        String str2;
        fcyh fcyhVarA;
        cbmf cbmfVar;
        cbnl cbnlVar;
        fcyh fcyhVarA2;
        cbme cbmeVar;
        Closeable closeable;
        fcyh fcyhVarA3;
        cbmg cbmgVar;
        qap qapVar;
        String str3 = str;
        if (fcxyVar instanceof cbmc) {
            cbmcVar = (cbmc) fcxyVar;
            int i = cbmcVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbmcVar.e = i - Integer.MIN_VALUE;
            } else {
                cbmcVar = new cbmc(this, fcxyVar);
            }
        }
        cbmc cbmcVar2 = cbmcVar;
        Object objB = cbmcVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cbmcVar2.e;
        try {
            try {
                if (i2 == 0) {
                    fctl.b(objB);
                    eieuVarA = eiiy.a("WorkQueueWorkerRunner::startWorker");
                    try {
                        cbmx cbmxVar = this.d;
                        long epochMilli = this.c.f().toEpochMilli();
                        cbmd cbmdVar = new cbmd(this, str3, runnable, null);
                        cbmcVar2.a = str3;
                        cbmcVar2.b = eieuVarA;
                        cbmcVar2.e = 1;
                        objB = cbmxVar.b(str3, epochMilli, cbmdVar, cbmcVar2);
                    } catch (Throwable th2) {
                        th = th2;
                        str2 = str;
                        Throwable th3 = th;
                        fcyhVarA = eicg.a(fdmk.a);
                        cbmfVar = new cbmf(null, this, str2);
                        cbmcVar2.a = eieuVarA;
                        cbmcVar2.b = th3;
                        cbmcVar2.e = 3;
                        if (fdin.a(fcyhVarA, cbmfVar, cbmcVar2) != fcylVar) {
                        }
                        return fcylVar;
                    }
                    if (objB != fcylVar) {
                        str2 = str;
                        cbnlVar = (cbnl) objB;
                        fcyhVarA2 = eicg.a(fdmk.a);
                        cbmeVar = new cbme(null, this, str2);
                        cbmcVar2.a = eieuVarA;
                        cbmcVar2.b = cbnlVar;
                        cbmcVar2.e = 2;
                        if (fdin.a(fcyhVarA2, cbmeVar, cbmcVar2) != fcylVar) {
                        }
                    }
                } else if (i2 == 1) {
                    ?? r2 = (Closeable) cbmcVar2.b;
                    str2 = (String) cbmcVar2.a;
                    try {
                        fctl.b(objB);
                        eieuVarA = r2;
                    } catch (Throwable th4) {
                        th = th4;
                        eieuVarA = r2;
                        Throwable th32 = th;
                        fcyhVarA = eicg.a(fdmk.a);
                        cbmfVar = new cbmf(null, this, str2);
                        cbmcVar2.a = eieuVarA;
                        cbmcVar2.b = th32;
                        cbmcVar2.e = 3;
                        if (fdin.a(fcyhVarA, cbmfVar, cbmcVar2) != fcylVar) {
                            throw th32;
                        }
                        return fcylVar;
                    }
                    try {
                        cbnlVar = (cbnl) objB;
                        fcyhVarA2 = eicg.a(fdmk.a);
                        cbmeVar = new cbme(null, this, str2);
                        cbmcVar2.a = eieuVarA;
                        cbmcVar2.b = cbnlVar;
                        cbmcVar2.e = 2;
                        if (fdin.a(fcyhVarA2, cbmeVar, cbmcVar2) != fcylVar) {
                            closeable = eieuVarA;
                            qap qapVar2 = cbnlVar.a;
                            fdkf fdkfVar = cbnlVar.b;
                            fcyhVarA3 = eicg.a(fdmk.a);
                            cbmgVar = new cbmg(null, fdkfVar);
                            cbmcVar2.a = closeable;
                            cbmcVar2.b = qapVar2;
                            cbmcVar2.e = 4;
                            if (fdin.a(fcyhVarA3, cbmgVar, cbmcVar2) != fcylVar) {
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        Throwable th322 = th;
                        fcyhVarA = eicg.a(fdmk.a);
                        cbmfVar = new cbmf(null, this, str2);
                        cbmcVar2.a = eieuVarA;
                        cbmcVar2.b = th322;
                        cbmcVar2.e = 3;
                        if (fdin.a(fcyhVarA, cbmfVar, cbmcVar2) != fcylVar) {
                        }
                        return fcylVar;
                    }
                } else {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            Throwable th6 = (Throwable) cbmcVar2.b;
                            fctl.b(objB);
                            throw th6;
                        }
                        if (i2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        qapVar = (qap) cbmcVar2.b;
                        closeable = (Closeable) cbmcVar2.a;
                        fctl.b(objB);
                        fczl.a(closeable, null);
                        return qapVar;
                    }
                    cbnlVar = (cbnl) cbmcVar2.b;
                    closeable = (Closeable) cbmcVar2.a;
                    fctl.b(objB);
                    qap qapVar22 = cbnlVar.a;
                    fdkf fdkfVar2 = cbnlVar.b;
                    fcyhVarA3 = eicg.a(fdmk.a);
                    cbmgVar = new cbmg(null, fdkfVar2);
                    cbmcVar2.a = closeable;
                    cbmcVar2.b = qapVar22;
                    cbmcVar2.e = 4;
                    if (fdin.a(fcyhVarA3, cbmgVar, cbmcVar2) != fcylVar) {
                        qapVar = qapVar22;
                        fczl.a(closeable, null);
                        return qapVar;
                    }
                }
                return fcylVar;
            } catch (Throwable th7) {
                th = th7;
                r3 = str3;
                try {
                    throw th;
                } catch (Throwable th8) {
                    fczl.a(r3, th);
                    throw th8;
                }
            }
        } catch (Throwable th9) {
            th = th9;
            r3 = eieuVarA;
            throw th;
        }
    }
}
