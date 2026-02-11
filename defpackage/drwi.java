package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drwi implements SharedPreferences.Editor {
    private final Context a;
    private final String b;
    private final ArrayList c = new ArrayList();
    private boolean d = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drwi(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void a() {
        this.c.clear();
        this.d = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        eork.m(new Callable() { // from class: drwh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.valueOf(this.a.commit());
            }
        }, drle.a().e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void b(String str, boolean z) {
        drwn drwnVar = (drwn) drwp.a.createBuilder();
        drwnVar.copyOnWrite();
        drwp drwpVar = (drwp) drwnVar.instance;
        str.getClass();
        drwpVar.b |= 1;
        drwpVar.e = str;
        drwnVar.copyOnWrite();
        drwp drwpVar2 = (drwp) drwnVar.instance;
        drwpVar2.c = 2;
        drwpVar2.d = Boolean.valueOf(z);
        this.c.add((drwp) drwnVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void c(String str, float f) {
        drwn drwnVar = (drwn) drwp.a.createBuilder();
        drwnVar.copyOnWrite();
        drwp drwpVar = (drwp) drwnVar.instance;
        str.getClass();
        drwpVar.b |= 1;
        drwpVar.e = str;
        drwnVar.copyOnWrite();
        drwp drwpVar2 = (drwp) drwnVar.instance;
        drwpVar2.c = 5;
        drwpVar2.d = Float.valueOf(f);
        this.c.add((drwp) drwnVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.SharedPreferences.Editor
    public final /* bridge */ /* synthetic */ SharedPreferences.Editor clear() {
        a();
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: MessageType */
    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: MessageType */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0088  */
    @Override // android.content.SharedPreferences.Editor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean commit() {
        boolean z;
        ekgb ekgbVarN;
        boolean z2;
        synchronized (this) {
            z = this.d;
            ArrayList arrayList = this.c;
            ekgbVarN = ekgb.n(arrayList);
            this.d = false;
            arrayList.clear();
        }
        if (z) {
            Context context = this.a;
            String str = this.b;
            dryi dryiVar = (dryi) dryj.a.createBuilder();
            long millis = drjv.a.d().toMillis();
            dryiVar.copyOnWrite();
            dryj dryjVar = (dryj) dryiVar.instance;
            dryjVar.b |= 1;
            dryjVar.c = millis;
            evsl evslVar = dryv.b;
            dryo dryoVar = (dryo) dryv.a.createBuilder();
            dryt drytVar = (dryt) dryu.a.createBuilder();
            drwe drweVar = drwe.a;
            drytVar.copyOnWrite();
            dryu dryuVar = (dryu) drytVar.instance;
            drweVar.getClass();
            dryuVar.c = drweVar;
            dryuVar.b |= 1;
            dryu dryuVar2 = (dryu) drytVar.build();
            dryoVar.copyOnWrite();
            dryv dryvVar = (dryv) dryoVar.instance;
            dryuVar2.getClass();
            dryvVar.d = dryuVar2;
            dryvVar.c = 1;
            dryiVar.e(evslVar, (dryv) dryoVar.build());
            z2 = drwj.a(context, str, (dryj) dryiVar.build()) != null;
        }
        if (ekgbVarN.isEmpty()) {
            return z2;
        }
        if (z2) {
            Context context2 = this.a;
            String str2 = this.b;
            dryi dryiVar2 = (dryi) dryj.a.createBuilder();
            long millis2 = drjv.a.d().toMillis();
            dryiVar2.copyOnWrite();
            dryj dryjVar2 = (dryj) dryiVar2.instance;
            dryjVar2.b |= 1;
            dryjVar2.c = millis2;
            evsl evslVar2 = dryv.b;
            dryo dryoVar2 = (dryo) dryv.a.createBuilder();
            dryr dryrVar = (dryr) drys.a.createBuilder();
            dryrVar.copyOnWrite();
            drys drysVar = (drys) dryrVar.instance;
            evtg evtgVar = drysVar.b;
            if (!evtgVar.c()) {
                drysVar.b = evsn.mutableCopy(evtgVar);
            }
            evpz.addAll(ekgbVarN, drysVar.b);
            dryoVar2.copyOnWrite();
            dryv dryvVar2 = (dryv) dryoVar2.instance;
            drys drysVar2 = (drys) dryrVar.build();
            drysVar2.getClass();
            dryvVar2.d = drysVar2;
            dryvVar2.c = 3;
            dryiVar2.e(evslVar2, (dryv) dryoVar2.build());
            if (drwj.a(context2, str2, (dryj) dryiVar2.build()) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void d(String str, int i) {
        drwn drwnVar = (drwn) drwp.a.createBuilder();
        drwnVar.copyOnWrite();
        drwp drwpVar = (drwp) drwnVar.instance;
        str.getClass();
        drwpVar.b |= 1;
        drwpVar.e = str;
        drwnVar.copyOnWrite();
        drwp drwpVar2 = (drwp) drwnVar.instance;
        drwpVar2.c = 3;
        drwpVar2.d = Integer.valueOf(i);
        this.c.add((drwp) drwnVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void e(String str, long j) {
        drwn drwnVar = (drwn) drwp.a.createBuilder();
        drwnVar.copyOnWrite();
        drwp drwpVar = (drwp) drwnVar.instance;
        str.getClass();
        drwpVar.b |= 1;
        drwpVar.e = str;
        drwnVar.copyOnWrite();
        drwp drwpVar2 = (drwp) drwnVar.instance;
        drwpVar2.c = 4;
        drwpVar2.d = Long.valueOf(j);
        this.c.add((drwp) drwnVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void f(String str) {
        drwn drwnVar = (drwn) drwp.a.createBuilder();
        drwnVar.copyOnWrite();
        drwp drwpVar = (drwp) drwnVar.instance;
        str.getClass();
        drwpVar.b |= 1;
        drwpVar.e = str;
        this.c.add((drwp) drwnVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void g(String str, String str2) {
        if (str2 == null) {
            f(str);
            return;
        }
        ArrayList arrayList = this.c;
        drwn drwnVar = (drwn) drwp.a.createBuilder();
        drwnVar.copyOnWrite();
        drwp drwpVar = (drwp) drwnVar.instance;
        str.getClass();
        drwpVar.b |= 1;
        drwpVar.e = str;
        drwnVar.copyOnWrite();
        drwp drwpVar2 = (drwp) drwnVar.instance;
        drwpVar2.c = 6;
        drwpVar2.d = str2;
        arrayList.add((drwp) drwnVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void h(String str, Set set) {
        if (set == null) {
            f(str);
            return;
        }
        ArrayList arrayList = this.c;
        drwn drwnVar = (drwn) drwp.a.createBuilder();
        drwnVar.copyOnWrite();
        drwp drwpVar = (drwp) drwnVar.instance;
        str.getClass();
        drwpVar.b |= 1;
        drwpVar.e = str;
        drxc drxcVar = (drxc) drxd.a.createBuilder();
        drxcVar.copyOnWrite();
        drxd drxdVar = (drxd) drxcVar.instance;
        evtg evtgVar = drxdVar.b;
        if (!evtgVar.c()) {
            drxdVar.b = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(set, drxdVar.b);
        drwnVar.copyOnWrite();
        drwp drwpVar2 = (drwp) drwnVar.instance;
        drxd drxdVar2 = (drxd) drxcVar.build();
        drxdVar2.getClass();
        drwpVar2.d = drxdVar2;
        drwpVar2.c = 7;
        arrayList.add((drwp) drwnVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.SharedPreferences.Editor
    public final /* bridge */ /* synthetic */ SharedPreferences.Editor putBoolean(String str, boolean z) {
        b(str, z);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.SharedPreferences.Editor
    public final /* bridge */ /* synthetic */ SharedPreferences.Editor putFloat(String str, float f) {
        c(str, f);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.SharedPreferences.Editor
    public final /* bridge */ /* synthetic */ SharedPreferences.Editor putInt(String str, int i) {
        d(str, i);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.SharedPreferences.Editor
    public final /* bridge */ /* synthetic */ SharedPreferences.Editor putLong(String str, long j) {
        e(str, j);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.SharedPreferences.Editor
    public final /* bridge */ /* synthetic */ SharedPreferences.Editor putString(String str, String str2) {
        g(str, str2);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.SharedPreferences.Editor
    public final /* bridge */ /* synthetic */ SharedPreferences.Editor putStringSet(String str, Set set) {
        h(str, set);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.SharedPreferences.Editor
    public final /* bridge */ /* synthetic */ SharedPreferences.Editor remove(String str) {
        f(str);
        return this;
    }
}
