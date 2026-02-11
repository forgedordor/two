package defpackage;

import android.text.TextWatcher;
import android.view.View;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpbn implements dngc {
    private final eigp a;
    private final egvh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpbn(eigp eigpVar, egvh egvhVar) {
        eigpVar.getClass();
        this.a = eigpVar;
        this.b = egvhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dngc
    public final View.OnClickListener a(String str, View.OnClickListener onClickListener) {
        return new eifs(this.a, "", "", 0, str, onClickListener);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dngc
    public final View.OnLongClickListener b(String str, View.OnLongClickListener onLongClickListener) {
        return new eign(this.a, "", "", 0, str, onLongClickListener);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:28:0x001f */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // defpackage.dngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        dpbl dpblVar;
        if (fcxyVar instanceof dpbl) {
            dpblVar = (dpbl) fcxyVar;
            int i = dpblVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dpblVar.c = i - Integer.MIN_VALUE;
            } else {
                dpblVar = new dpbl(this, fcxyVar);
            }
        }
        Object objInvoke = dpblVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dpblVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objInvoke);
                eieu eieuVarH = eiiy.h(str);
                dpblVar.d = eieuVarH;
                dpblVar.c = 1;
                objInvoke = fdapVar.invoke(dpblVar);
                str = eieuVarH;
                if (objInvoke == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieu eieuVar = dpblVar.d;
                fctl.b(objInvoke);
                str = eieuVar;
            }
            fczl.a(str, null);
            return objInvoke;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.dngc
    public final Object d(String str, fdae fdaeVar) throws IOException {
        eieu eieuVarH = eiiy.h(str);
        try {
            Object objInvoke = fdaeVar.invoke();
            fczl.a(eieuVarH, null);
            return objInvoke;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:28:0x001f */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // defpackage.dngc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        dpbm dpbmVar;
        if (fcxyVar instanceof dpbm) {
            dpbmVar = (dpbm) fcxyVar;
            int i = dpbmVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dpbmVar.d = i - Integer.MIN_VALUE;
            } else {
                dpbmVar = new dpbm(this, fcxyVar);
            }
        }
        Object objInvoke = dpbmVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dpbmVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objInvoke);
                eieh eiehVarA = this.a.a(str);
                dpbmVar.a = eiehVarA;
                dpbmVar.d = 1;
                objInvoke = fdapVar.invoke(dpbmVar);
                str = eiehVarA;
                if (objInvoke == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = dpbmVar.a;
                fctl.b(objInvoke);
                str = obj;
            }
            fczl.a(str, null);
            return objInvoke;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.dngc
    public final Object f(String str, fdae fdaeVar) throws IOException {
        eieh eiehVarA = this.a.a(str);
        try {
            Object objInvoke = fdaeVar.invoke();
            fczl.a(eiehVarA, null);
            return objInvoke;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dngc
    public final fcyh g(ScheduledExecutorService scheduledExecutorService) {
        return this.b.a(scheduledExecutorService);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dngc
    public final TextWatcher h(TextWatcher textWatcher) {
        return new eigi(this.a, textWatcher, "", "", 0, "EditTextDraftTextController#textWatcher");
    }
}
