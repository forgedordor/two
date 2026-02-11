package defpackage;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.BasePendingResult;
import defpackage.dcfa;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: PG */
/* loaded from: classes3.dex */
public class dcfm<O extends dcfa> {
    private final dciv a;
    public final Context c;
    public final String d;
    public final dcns e;
    public final dcfe f;
    public final dcfa g;
    public final dcgl h;
    public final Looper i;
    public final int j;
    public final dcfq k;
    public final dchp l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dcfm(Context context, Activity activity, dcfe dcfeVar, dcfa dcfaVar, dcfl dcflVar) {
        dchu dchuVar;
        dclh.n(context, "Null context is not permitted.");
        dclh.n(dcfeVar, "Api must not be null.");
        dclh.n(dcflVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        dclh.n(applicationContext, "The provided context did not have an application context.");
        this.c = applicationContext;
        dcns dcnsVar = null;
        String attributionTag = (Build.VERSION.SDK_INT < 30 || context == null || Build.VERSION.SDK_INT < 30) ? null : context.getAttributionTag();
        this.d = attributionTag;
        if (Build.VERSION.SDK_INT >= 31 && context != null) {
            dcnsVar = new dcns(context.getAttributionSource());
        }
        this.e = dcnsVar;
        this.f = dcfeVar;
        this.g = dcfaVar;
        this.i = dcflVar.c;
        dcgl dcglVar = new dcgl(dcfeVar, dcfaVar, attributionTag);
        this.h = dcglVar;
        this.k = new dchq(this);
        dchp dchpVarC = dchp.c(applicationContext);
        this.l = dchpVarC;
        this.j = dchpVarC.j.getAndIncrement();
        this.a = dcflVar.b;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            if (activity instanceof eg) {
                eg egVar = (eg) activity;
                WeakHashMap weakHashMap = dcix.a;
                fr frVarA = egVar.a();
                WeakReference weakReference = (WeakReference) dcix.a.get(egVar);
                if (weakReference != null) {
                    dchu dchuVar2 = (dcix) weakReference.get();
                    dchuVar = dchuVar2;
                    if (dchuVar2 == null) {
                        try {
                            dcix dcixVar = (dcix) frVarA.h("SLifecycleFragmentImpl");
                            if (dcixVar != null) {
                                boolean z = dcixVar.s;
                                dcix dcixVar2 = dcixVar;
                                if (z) {
                                    dcix dcixVar3 = new dcix();
                                    cg cgVar = new cg(frVarA);
                                    cgVar.u(dcixVar3, "SLifecycleFragmentImpl");
                                    cgVar.k();
                                    dcixVar2 = dcixVar3;
                                }
                                dcix.a.put(egVar, new WeakReference(dcixVar2));
                                dchuVar = dcixVar2;
                            }
                        } catch (ClassCastException e) {
                            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e);
                        }
                    }
                }
            } else {
                WeakReference weakReference2 = (WeakReference) dchv.a.get(activity);
                if (weakReference2 != null) {
                    dchu dchuVar3 = (dchv) weakReference2.get();
                    dchuVar = dchuVar3;
                    if (dchuVar3 == null) {
                        try {
                            dchv dchvVar = (dchv) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                            if (dchvVar == null || dchvVar.isRemoving()) {
                                dchvVar = new dchv();
                                activity.getFragmentManager().beginTransaction().add(dchvVar, "LifecycleFragmentImpl").commitAllowingStateLoss();
                            }
                            dchu dchuVar4 = dchvVar;
                            dchv.a.put(activity, new WeakReference(dchuVar4));
                            dchuVar = dchuVar4;
                        } catch (ClassCastException e2) {
                            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e2);
                        }
                    }
                }
            }
            dchc dchcVar = (dchc) dchuVar.c(dchc.class);
            dchcVar = dchcVar == null ? new dchc(dchuVar, dchpVarC) : dchcVar;
            dchcVar.e.add(dcglVar);
            dchpVarC.g(dchcVar);
        }
        Handler handler = dchpVarC.o;
        handler.sendMessage(handler.obtainMessage(7, this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final defn a(int i, dcja dcjaVar) {
        defr defrVar = new defr();
        int i2 = dcjaVar.d;
        dchp dchpVar = this.l;
        dchpVar.d(defrVar, i2, this);
        dcgh dcghVar = new dcgh(i, dcjaVar, defrVar, this.a);
        Handler handler = dchpVar.o;
        handler.sendMessage(handler.obtainMessage(4, new dcij(dcghVar, dchpVar.k.get(), this)));
        return defrVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dcib g(Object obj, String str) {
        return dcic.b(obj, this.i, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dckc h() {
        GoogleSignInAccount googleSignInAccountA;
        GoogleSignInAccount googleSignInAccountA2;
        dckc dckcVar = new dckc();
        dcfa dcfaVar = this.g;
        boolean z = dcfaVar instanceof dcey;
        Account accountA = null;
        if (z && (googleSignInAccountA2 = ((dcey) dcfaVar).a()) != null) {
            String str = googleSignInAccountA2.c;
            if (str != null) {
                accountA = new Account(str, "com.google");
            }
        } else if (dcfaVar instanceof dcex) {
            accountA = ((dcex) dcfaVar).a();
        }
        dckcVar.a = accountA;
        Set setA = (!z || (googleSignInAccountA = ((dcey) dcfaVar).a()) == null) ? Collections.EMPTY_SET : googleSignInAccountA.a();
        if (dckcVar.b == null) {
            dckcVar.b = new css();
        }
        dckcVar.b.addAll(setA);
        Context context = this.c;
        dckcVar.d = context.getClass().getName();
        dckcVar.c = context.getPackageName();
        return dckcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final defn i(dcja dcjaVar) {
        return a(2, dcjaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final defn j(dcja dcjaVar) {
        return a(0, dcjaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final defn k(dciq dciqVar) {
        dcik dcikVar = dciqVar.a;
        dclh.n(dcikVar.a(), "Listener has already been released.");
        defr defrVar = new defr();
        int i = dcikVar.d;
        dchp dchpVar = this.l;
        dchpVar.d(defrVar, i, this);
        dcgg dcggVar = new dcgg(new dcil(dcikVar, dciqVar.b, dciqVar.c), defrVar);
        Handler handler = dchpVar.o;
        handler.sendMessage(handler.obtainMessage(8, new dcij(dcggVar, dchpVar.k.get(), this)));
        return defrVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final defn l(dchz dchzVar, int i) {
        defr defrVar = new defr();
        dchp dchpVar = this.l;
        dchpVar.d(defrVar, i, this);
        dcgi dcgiVar = new dcgi(dchzVar, defrVar);
        Handler handler = dchpVar.o;
        handler.sendMessage(handler.obtainMessage(13, new dcij(dcgiVar, dchpVar.k.get(), this)));
        return defrVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final defn m(dcja dcjaVar) {
        return a(1, dcjaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(int i, dcgp dcgpVar) {
        boolean z = true;
        if (!dcgpVar.g && !((Boolean) BasePendingResult.b.get()).booleanValue()) {
            z = false;
        }
        dcgpVar.g = z;
        dchp dchpVar = this.l;
        dcij dcijVar = new dcij(new dcgf(i, dcgpVar), dchpVar.k.get(), this);
        Handler handler = dchpVar.o;
        handler.sendMessage(handler.obtainMessage(4, dcijVar));
    }

    public dcfm(Context context, dcfe dcfeVar, dcfa dcfaVar, dcfl dcflVar) {
        this(context, null, dcfeVar, dcfaVar, dcflVar);
    }
}
