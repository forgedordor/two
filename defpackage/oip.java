package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class oip implements lvj, lxq, luv, pjb {
    public ojx a;
    public final Bundle b;
    public lvb c;
    public final String d;
    public final Bundle e;
    public final oml f;
    public final oje g;
    private final omn h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public oip(oip oipVar, Bundle bundle) {
        this(oipVar.h, oipVar.a, bundle, oipVar.c, oipVar.g, oipVar.d, oipVar.e);
        oipVar.getClass();
        oml omlVar = this.f;
        lvb lvbVar = oipVar.c;
        lvbVar.getClass();
        omlVar.b = lvbVar;
        omlVar.b(oipVar.b());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvj
    public final lvc P() {
        return this.f.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.luv
    public final lxk R() {
        return this.f.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lxq
    public final lxp S() {
        oml omlVar = this.f;
        if (!omlVar.e) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
        }
        if (omlVar.f.c == lvb.a) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.");
        }
        oje ojeVar = omlVar.j;
        if (ojeVar == null) {
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.");
        }
        String str = omlVar.c;
        Map map = ojeVar.a;
        lxp lxpVar = (lxp) map.get(str);
        if (lxpVar != null) {
            return lxpVar;
        }
        lxp lxpVar2 = new lxp();
        map.put(str, lxpVar2);
        return lxpVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    @Override // defpackage.luv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lyp T() {
        Application application;
        lys lysVar = new lys((byte[]) null);
        oml omlVar = this.f;
        lyo lyoVar = lwu.a;
        oip oipVar = omlVar.a;
        lysVar.b(lyoVar, oipVar);
        lysVar.b(lwu.b, oipVar);
        Bundle bundleA = omlVar.a();
        if (bundleA != null) {
            lysVar.b(lwu.c, bundleA);
        }
        omn omnVar = this.h;
        if (omnVar != null) {
            Context applicationContext = omnVar.a.getApplicationContext();
            application = applicationContext instanceof Application ? (Application) applicationContext : null;
        }
        Application application2 = true == (application instanceof Application) ? application : null;
        if (application2 != null) {
            lysVar.b(lxh.b, application2);
        }
        return lysVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pjb
    public final pix U() {
        return this.f.d.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Bundle a() {
        return this.f.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final lvb b() {
        return this.f.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(lvb lvbVar) {
        lvbVar.getClass();
        this.f.b(lvbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        Set<String> setKeySet;
        if (obj != null && (obj instanceof oip)) {
            oip oipVar = (oip) obj;
            if (fdbq.f(this.d, oipVar.d) && fdbq.f(this.a, oipVar.a) && fdbq.f(P(), oipVar.P()) && fdbq.f(U(), oipVar.U())) {
                Bundle bundle = this.b;
                if (fdbq.f(bundle, oipVar.b)) {
                    return true;
                }
                if (bundle == null || (setKeySet = bundle.keySet()) == null) {
                    return false;
                }
                if (setKeySet.isEmpty()) {
                    return true;
                }
                for (String str : setKeySet) {
                    Object obj2 = bundle.get(str);
                    Bundle bundle2 = oipVar.b;
                    if (!fdbq.f(obj2, bundle2 != null ? bundle2.get(str) : null)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Set<String> setKeySet;
        int iHashCode = (this.d.hashCode() * 31) + this.a.hashCode();
        Bundle bundle = this.b;
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                int i = iHashCode * 31;
                Object obj = bundle.get((String) it.next());
                iHashCode = i + (obj != null ? obj.hashCode() : 0);
            }
        }
        return (((iHashCode * 31) + P().hashCode()) * 31) + U().hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.f.toString();
    }

    public oip(omn omnVar, ojx ojxVar, Bundle bundle, lvb lvbVar, oje ojeVar, String str, Bundle bundle2) {
        this.h = omnVar;
        this.a = ojxVar;
        this.b = bundle;
        this.c = lvbVar;
        this.g = ojeVar;
        this.d = str;
        this.e = bundle2;
        this.f = new oml(this);
        fctd.a(new fdae() { // from class: oin
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                oml omlVar = this.a.f;
                if (!omlVar.e) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).");
                }
                if (omlVar.f.c == lvb.a) {
                    throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.");
                }
                lxo lxoVarB = lxi.b(omlVar.a, (lxk) omlVar.i.a(), 4);
                int i = fdcj.a;
                return ((omk) lxoVarB.b(new fdbi(omk.class))).a;
            }
        });
    }
}
