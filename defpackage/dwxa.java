package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dwxa {
    public final dwwy a;
    final /* synthetic */ dwxc c;
    public boolean b = false;
    private final dwwx d = new dwwx() { // from class: dwwz
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.dwwx
        public final void a(Object obj) {
            dwxa dwxaVar = this.a;
            synchronized (dwxaVar.c) {
                synchronized (dwxaVar) {
                    if (!dwxaVar.b) {
                        dwxaVar.b = true;
                        dwxc dwxcVar = dwxaVar.c;
                        dwxcVar.b--;
                    }
                    dwxc dwxcVar2 = dwxaVar.c;
                    Map map = dwxcVar2.a;
                    map.put(dwxaVar.a, obj);
                    if (dwxcVar2.b == 0) {
                        dwxcVar2.c(new dwxb(map));
                    }
                }
            }
        }
    };

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwxa(dwxc dwxcVar, dwwy dwwyVar) {
        this.c = dwxcVar;
        this.a = dwwyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void a() {
        this.b = false;
        this.a.j(this.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void b() {
        this.a.l(this.d);
        this.b = false;
    }
}
