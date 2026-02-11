package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwxc extends dwwy {
    public int b;
    private final Set c = new HashSet();
    public final Map a = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwxc(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            dwwy dwwyVar = (dwwy) it.next();
            this.c.add(new dwxa(this, dwwyVar));
            this.a.put(dwwyVar, null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final synchronized void d() {
        Set set = this.c;
        this.b = set.size();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((dwxa) it.next()).a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final synchronized void m() {
        this.b = -1;
        f();
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((dwxa) it.next()).b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwwy
    protected final synchronized void a() {
        d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwwy
    protected final synchronized void b() {
        m();
    }

    public dwxc(dwwy... dwwyVarArr) {
        for (int i = 0; i < 2; i++) {
            dwwy dwwyVar = dwwyVarArr[i];
            this.c.add(new dwxa(this, dwwyVar));
            this.a.put(dwwyVar, null);
        }
    }
}
