package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Process;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egqc extends lxd implements egqf {
    public final Executor a;
    public final Set c;
    private final Context f;
    public final egpn b = new egpn("FuturesMixinRF");
    public boolean e = false;
    public final int d = Process.myPid();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public egqc(lwn lwnVar, Context context, Executor executor) {
        ejwi ejwiVarJ;
        int iIntValue;
        Throwable illegalStateException;
        ActivityManager activityManager;
        this.a = executor;
        this.f = context;
        Bundle bundle = (Bundle) lwnVar.b("future_saved_state");
        if (bundle != null) {
            int i = bundle.getInt("last_process_id");
            if (Build.VERSION.SDK_INT < 30 || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
                ejwiVarJ = ejud.a;
                Parcelable[] parcelableArray = bundle.getParcelableArray("future_wrappers");
                this.c = new HashSet(parcelableArray.length);
                for (Parcelable parcelable : parcelableArray) {
                    egqg egqgVar = (egqg) parcelable;
                    if (egqgVar.c.g() && (iIntValue = ((Integer) egqgVar.c.c()).intValue()) != 1) {
                        if (iIntValue == 2) {
                            StringBuilder sb = new StringBuilder("ParcelableFuture was Parceled by a lifecycle change before it completed.");
                            if (ejwiVarJ.g()) {
                                sb.append(" process exit reason code: ");
                                sb.append(ejwiVarJ.c());
                            }
                            illegalStateException = new egqh(sb.toString(), ejwiVarJ);
                        } else {
                            illegalStateException = new IllegalStateException(a.g(iIntValue, "ParcelableFuture read in unexpected value for hasResult: "));
                        }
                        egqgVar.b(illegalStateException);
                    }
                    this.c.add(egqgVar);
                }
            } else {
                List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), i, 1);
                if (!historicalProcessExitReasons.isEmpty()) {
                    ejwiVarJ = ejwi.j(Integer.valueOf(aee$$ExternalSyntheticApiModelOutline0.m(historicalProcessExitReasons.get(0)).getReason()));
                }
                Parcelable[] parcelableArray2 = bundle.getParcelableArray("future_wrappers");
                this.c = new HashSet(parcelableArray2.length);
                while (i < r5) {
                }
            }
        } else {
            this.c = new HashSet(1);
        }
        this.b.e(bundle);
        lwnVar.e("future_saved_state", new piw() { // from class: egqa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.piw
            public final Bundle a() {
                Bundle bundle2 = new Bundle();
                egqc egqcVar = this.a;
                Set set = egqcVar.c;
                bundle2.putParcelableArray("future_wrappers", (Parcelable[]) set.toArray(new egqg[set.size()]));
                bundle2.putInt("last_process_id", egqcVar.d);
                egqcVar.b.f(bundle2);
                return bundle2;
            }
        });
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(egps egpsVar, egqg egqgVar) {
        eieu eieuVarJ = eiiy.j("onPending FuturesMixin", eiey.a);
        try {
            egov egovVarA = egow.a();
            try {
                egpsVar.b(egqgVar.d);
                egovVarA.close();
                eieuVarJ.close();
            } finally {
            }
        } catch (Throwable th) {
            try {
                eieuVarJ.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void b(ListenableFuture listenableFuture, Object obj, egps egpsVar) {
        ecem.c();
        eiiy.e();
        egqg egqgVar = new egqg(this.b.a(egpsVar), obj, listenableFuture);
        this.c.add(egqgVar);
        if (this.e) {
            egqgVar.c(this);
            if (listenableFuture.isDone()) {
                return;
            }
            a(egpsVar, egqgVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(egps egpsVar) {
        this.b.d(egpsVar);
    }
}
