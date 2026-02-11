package defpackage;

import android.R;
import android.content.Context;
import android.text.format.DateUtils;
import j$.util.Optional;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wmp {
    public final Context a;
    public final fdjx b;
    public final fcsu c;
    public final ahax d;
    public final Optional e;
    private final fdjx f;
    private final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wmp(Context context, fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar, fcsu fcsuVar2, ahax ahaxVar, Optional optional) {
        context.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        ahaxVar.getClass();
        this.a = context;
        this.f = fdjxVar;
        this.b = fdjxVar2;
        this.c = fcsuVar;
        this.g = fcsuVar2;
        this.d = ahaxVar;
        this.e = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void m(final wmp wmpVar, final String str, String str2, fdae fdaeVar, fdae fdaeVar2, int i) {
        if ((i & 4) != 0) {
            fdaeVar = new fdae() { // from class: wlp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    return fctx.a;
                }
            };
        }
        final fdae fdaeVar3 = fdaeVar;
        if ((i & 8) != 0) {
            fdaeVar2 = new fdae() { // from class: wlq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    return fctx.a;
                }
            };
        }
        final fdae fdaeVar4 = fdaeVar2;
        if ((i & 2) != 0) {
            str2 = null;
        }
        final String str3 = str2;
        wmpVar.d.d(true, new fdap() { // from class: wll
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ((ahat) obj).getClass();
                fdaeVar3.invoke();
                dktq dktqVar = new dktq(wmp.n(wmpVar, R.string.ok), new fdae() { // from class: wlo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return fctx.a;
                    }
                });
                fdae fdaeVar5 = fdaeVar4;
                return new djmj(str, null, null, str3, false, false, dktqVar, null, fdaeVar5, 182);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String n(wmp wmpVar, int i) {
        return wmpVar.d(i, new Object[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0029 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7, types: [fdlr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        wlu wluVar;
        ?? r0;
        Throwable th;
        fdkf fdkfVar;
        if (fcxyVar instanceof wlu) {
            wluVar = (wlu) fcxyVar;
            int i = wluVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wluVar.d = i - Integer.MIN_VALUE;
            } else {
                wluVar = new wlu(this, fcxyVar);
            }
        }
        Object obj = wluVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = wluVar.d;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0 = wluVar.a;
            try {
                fctl.b(obj);
                fdkfVar = r0;
                if (fdkfVar != null) {
                    fdkfVar.t(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (r0 != 0) {
                    r0.t(null);
                }
                throw th;
            }
        }
        fctl.b(obj);
        fdkf fdkfVarB = null;
        try {
            fdjx fdjxVar = this.f;
            fcyi fcyiVar = fcyi.a;
            fdkfVarB = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new wlt(null, this));
            wluVar.a = fdkfVarB;
            wluVar.d = 1;
            Object objC = fdkfVarB.c(wluVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            fdkfVar = fdkfVarB;
            obj = objC;
            if (fdkfVar != null) {
            }
            return obj;
        } catch (Throwable th3) {
            r0 = fdkfVarB;
            th = th3;
            if (r0 != 0) {
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0029 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7, types: [fdlr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        wmb wmbVar;
        ?? r0;
        Throwable th;
        fdkf fdkfVar;
        if (fcxyVar instanceof wmb) {
            wmbVar = (wmb) fcxyVar;
            int i = wmbVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wmbVar.d = i - Integer.MIN_VALUE;
            } else {
                wmbVar = new wmb(this, fcxyVar);
            }
        }
        Object obj = wmbVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = wmbVar.d;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0 = wmbVar.a;
            try {
                fctl.b(obj);
                fdkfVar = r0;
                if (fdkfVar != null) {
                    fdkfVar.t(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (r0 != 0) {
                    r0.t(null);
                }
                throw th;
            }
        }
        fctl.b(obj);
        fdkf fdkfVarB = null;
        try {
            fdjx fdjxVar = this.f;
            fcyi fcyiVar = fcyi.a;
            fdkfVarB = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new wma(null, this));
            wmbVar.a = fdkfVarB;
            wmbVar.d = 1;
            Object objC = fdkfVarB.c(wmbVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            fdkfVar = fdkfVarB;
            obj = objC;
            if (fdkfVar != null) {
            }
            return obj;
        } catch (Throwable th3) {
            r0 = fdkfVarB;
            th = th3;
            if (r0 != 0) {
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x002c */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8, types: [fdlr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        wmi wmiVar;
        ajlj ajljVarC;
        ajlj ajljVar;
        ?? r0;
        fdkf fdkfVarB;
        fdkf fdkfVar;
        if (fcxyVar instanceof wmi) {
            wmiVar = (wmi) fcxyVar;
            int i = wmiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wmiVar.d = i - Integer.MIN_VALUE;
            } else {
                wmiVar = new wmi(this, fcxyVar);
            }
        }
        Object objA = wmiVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = wmiVar.d;
        boolean z = true;
        try {
            try {
                if (i2 == 0) {
                    fctl.b(objA);
                    this.e.isPresent();
                    Object objB = this.g.b();
                    objB.getClass();
                    wmiVar.d = 1;
                    objA = fdtc.a((fdpl) objB, wmiVar);
                    if (objA != fcylVar) {
                    }
                    return fcylVar;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r0 = wmiVar.a;
                    try {
                        fctl.b(objA);
                        fdkfVar = r0;
                        if (fdkfVar != null) {
                            fdkfVar.t(null);
                        }
                        return objA;
                    } catch (Throwable th) {
                        th = th;
                        if (r0 != 0) {
                        }
                        throw th;
                    }
                }
                fctl.b(objA);
                wmiVar.a = fdkfVarB;
                wmiVar.d = 2;
                Object objC = fdkfVarB.c(wmiVar);
                if (objC != fcylVar) {
                    fdkfVar = fdkfVarB;
                    objA = objC;
                    if (fdkfVar != null) {
                    }
                    return objA;
                }
                return fcylVar;
            } catch (Throwable th2) {
                r0 = fdkfVarB;
                th = th2;
                if (r0 != 0) {
                    r0.t(null);
                }
                throw th;
            }
            fdjx fdjxVar = this.f;
            fcyi fcyiVar = fcyi.a;
            fdjz fdjzVar = fdjz.a;
            fcyh fcyhVarA = eicg.a(fcyiVar);
            if (ajljVarC != ajljVar) {
                z = false;
            }
            fdkfVarB = fdin.b(fdjxVar, fcyhVarA, fdjzVar, new wmh(null, this, z));
        } catch (Throwable th3) {
            th = th3;
            r0 = 0;
        }
        ajljVarC = ((ajlk) objA).c();
        ajljVar = ajlj.GROUP;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String d(int i, Object... objArr) {
        String string = this.a.getString(i, Arrays.copyOf(objArr, objArr.length));
        string.getClass();
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        m(this, n(this, com.google.android.apps.messaging.R.string.media_attachments_not_supported_notice_text), null, null, null, 14);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() {
        m(this, n(this, com.google.android.apps.messaging.R.string.add_multiple_attachments_too_large_notice_text), null, null, null, 14);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        m(this, n(this, com.google.android.apps.messaging.R.string.error_text_scheduled_send_with_draft_edit), null, null, null, 14);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        m(this, n(this, com.google.android.apps.messaging.R.string.datetime_picker_invalid_time_error_toast), null, null, null, 14);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i() {
        m(this, n(this, com.google.android.apps.messaging.R.string.error_text_scheduled_send_with_draft_reply), null, null, null, 14);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        m(this, n(this, com.google.android.apps.messaging.R.string.sending_disabled_notice_text), null, null, null, 14);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k() {
        m(this, n(this, com.google.android.apps.messaging.R.string.sending_failed_notice_text), null, null, null, 14);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(wlk wlkVar) {
        m(this, d(com.google.android.apps.messaging.R.string.video_duration_too_long_dialog_text, DateUtils.formatElapsedTime(wlkVar.f.getSeconds())), null, new fdae() { // from class: wlr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                wmp wmpVar = this.a;
                auvw.k(wmpVar.b, null, null, new wmn(wmpVar, null), 3);
                return fctx.a;
            }
        }, new fdae() { // from class: wls
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                wmp wmpVar = this.a;
                auvw.k(wmpVar.b, null, null, new wmo(wmpVar, null), 3);
                return fctx.a;
            }
        }, 2);
    }
}
