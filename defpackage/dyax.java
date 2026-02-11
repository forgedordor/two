package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dyax implements dyau {
    private static final String e = "dyax";
    public boolean c;
    public dyte d;
    private final dxxk i;
    private ekgb j;
    private dxxu k;
    private final CopyOnWriteArrayList f = new CopyOnWriteArrayList();
    private final Object g = new Object();
    private final Map h = new HashMap();
    public boolean a = true;
    public ejwi b = ejud.a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyax(dxxk dxxkVar) {
        int i = ekgb.d;
        this.j = ekoe.a;
        this.i = dxxkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Object j(dxxu dxxuVar) {
        if (dxxuVar != null) {
            return dxxuVar.c();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void k(String str) {
        String str2 = e;
        if (Log.isLoggable(str2, 3)) {
            Log.d(str2, str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l() {
        if (this.c) {
            return;
        }
        this.c = true;
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((dyay) it.next()).a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m(int i) {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            dyay dyayVar = (dyay) it.next();
            Object objJ = j(this.k);
            dyayVar.b(objJ);
            dyayVar.d(objJ, i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyau
    public final Object a() {
        return j(this.k);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyau
    public final void c(dyay dyayVar) {
        this.f.add(dyayVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyau
    public final void d(dyay dyayVar) {
        this.f.remove(dyayVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dyau
    public final boolean e() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: b()Ljava/util/List; */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dyau
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final ekgb b() {
        ekgb ekgbVarG;
        ekfw ekfwVar = new ekfw();
        synchronized (this.g) {
            ekqh it = this.j.iterator();
            while (it.hasNext()) {
                ekfwVar.h(((dxxu) it.next()).c());
            }
            ekgbVarG = ekfwVar.g();
        }
        return ekgbVarG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v5, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(ekgb ekgbVar) {
        boolean zH;
        int i;
        dxxu dxxuVar;
        Object objL;
        dxxu dxxuVar2;
        k(String.format(Locale.US, "setAvailableAccounts() %d -> %d.", Integer.valueOf(((ekoe) b()).c), Integer.valueOf(ekgbVar.size())));
        ekfw ekfwVar = new ekfw();
        Iterator<E> it = ekgbVar.iterator();
        while (it.hasNext()) {
            ekfwVar.h(dxxu.b(it.next(), this.i));
        }
        ekgb ekgbVarG = ekfwVar.g();
        synchronized (this.g) {
            zH = ekjz.h(this.j, ekgbVarG);
        }
        if (zH) {
            k("availableAccounts hasn't changed, returning.");
            l();
            return;
        }
        HashMap map = new HashMap();
        int i2 = ((ekoe) ekgbVarG).c;
        for (int i3 = 0; i3 < i2; i3++) {
            dxxu dxxuVar3 = (dxxu) ekgbVarG.get(i3);
            map.put(this.i.b(dxxuVar3.c()), dxxuVar3);
        }
        dxxu dxxuVar4 = this.k;
        int i4 = 4;
        if (dxxuVar4 != null) {
            dxxu dxxuVar5 = (dxxu) map.get(this.i.b(dxxuVar4.c()));
            this.k = dxxuVar5;
            i = dxxuVar5 == null ? 4 : !dxxuVar5.equals(dxxuVar4) ? 5 : 0;
        }
        synchronized (this.g) {
            b();
            dxxuVar = null;
            if (this.a) {
                Map map2 = this.h;
                dyaw dyawVar = dyaw.a;
                if (dyawVar.b || ((Boolean) dyawVar.c.b(new ejvr() { // from class: dyav
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        return Boolean.valueOf(SystemClock.elapsedRealtime() - ((Long) obj).longValue() < 5000);
                    }
                }).e(false)).booleanValue()) {
                    if (map.size() == map2.size() + 1) {
                        HashMap map3 = new HashMap(map);
                        map3.keySet().removeAll(map2.keySet());
                        if (map3.size() == 1) {
                            objL = ekis.l(map3.values());
                            dxxuVar2 = (dxxu) objL;
                            if (dxxuVar2 != null || !this.b.g() || !((dybe) this.b.c()).a.a(dxxuVar2.c())) {
                                dxxuVar = dxxuVar2;
                            }
                        }
                    }
                }
                objL = null;
                dxxuVar2 = (dxxu) objL;
                if (dxxuVar2 != null) {
                    dxxuVar = dxxuVar2;
                }
            }
            this.j = ekgbVarG;
            Map map4 = this.h;
            map4.clear();
            map4.putAll(map);
        }
        if (!this.a || dxxuVar == null) {
            i4 = i;
        } else {
            this.k = dxxuVar;
            dyte dyteVar = this.d;
            if (dyteVar != null) {
                final Object objC = dxxuVar.c();
                if (ekgbVar.size() == 1) {
                    final dytu dytuVar = dyteVar.a;
                    final dyud dyudVar = dyteVar.b;
                    dyrf.a(new Runnable() { // from class: dysu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            dytuVar.g(dyudVar, objC);
                        }
                    });
                }
            }
            dyaw dyawVar2 = dyaw.a;
            dyawVar2.c = ejud.a;
            dyawVar2.b = false;
        }
        l();
        CopyOnWriteArrayList copyOnWriteArrayList = this.f;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            dyay dyayVar = (dyay) it2.next();
            dyayVar.c(b());
            if (i4 != 0) {
                dyayVar.b(a());
                dyayVar.d(a(), i4);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void h(Object obj) {
        i(obj, 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(Object obj, int i) {
        dxxu dxxuVar;
        if (obj == null) {
            if (this.k != null) {
                this.k = null;
                m(i);
                return;
            }
            return;
        }
        dxxu dxxuVar2 = this.k;
        dxxk dxxkVar = this.i;
        Object obj2 = this.g;
        String strB = dxxkVar.b(obj);
        synchronized (obj2) {
            dxxuVar = (dxxu) this.h.get(strB);
        }
        ejwl.b(dxxuVar != null, "Selected account must be an available account");
        this.k = dxxuVar;
        if (dxxuVar.equals(dxxuVar2)) {
            return;
        }
        m(i);
    }
}
