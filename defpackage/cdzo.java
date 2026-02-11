package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdzo extends fgkj {
    private final Stack c = new Stack();
    public final List a = new ArrayList();
    public final StringBuilder b = new StringBuilder();
    private int d = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void y(fgle fgleVar) {
        Stack stack = this.c;
        if (stack.isEmpty()) {
            return;
        }
        fgle fgleVarA = ((cdzm) stack.peek()).a();
        if (fgleVarA == null || fdbq.f(fgleVarA, fgleVar)) {
            cdzm cdzmVar = (cdzm) stack.pop();
            y(cdzmVar.b());
            if (cdzmVar instanceof cdzk) {
                cdzk cdzkVar = (cdzk) cdzmVar;
                this.a.add(new diio(cdzkVar.b, cdzkVar.a, this.b.length(), null, 56));
                return;
            }
            if (!(cdzmVar instanceof cdzl)) {
                if ((cdzmVar instanceof cdzj) && (fgleVar instanceof fglo)) {
                    this.a.add(new diim(((cdzj) cdzmVar).a, ((fglo) fgleVar).a, this.b.length(), null, 24));
                    return;
                }
                return;
            }
            List list = this.a;
            cdzl cdzlVar = (cdzl) cdzmVar;
            dijs dijsVar = cdzlVar.b;
            int i = cdzlVar.a;
            list.add(new diin(dijsVar, i, fgleVarA == null ? i : this.b.length(), (fdap) null, 24));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgkj, defpackage.fglq
    public final void a(fgkm fgkmVar) {
        StringBuilder sb = this.b;
        if (sb.length() > 0) {
            sb.append("\n");
        }
        x(fgkmVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgkj, defpackage.fglq
    public final void b(fgkn fgknVar) {
        dijs dijsVar = dijs.g;
        StringBuilder sb = this.b;
        this.a.add(new diin(dijsVar, sb.length(), sb.length() + fgknVar.a.length(), (fdap) null, 24));
        sb.append(fgknVar.a);
        x(fgknVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgkj, defpackage.fglq
    public final void c(fgkp fgkpVar) {
        if (fgkpVar instanceof fghq) {
            this.c.push(new cdzl(this.b.length(), dijs.f, fgkpVar, ((fghq) fgkpVar).g));
        }
        if (((Boolean) ((cczi) crbf.aD.get()).e()).booleanValue()) {
            if (fgkpVar instanceof fghw) {
                this.c.push(new cdzl(this.b.length(), dijs.n, fgkpVar, ((fghw) fgkpVar).g));
            } else if (fgkpVar instanceof fghu) {
                this.c.push(new cdzl(this.b.length(), dijs.o, fgkpVar, ((fghu) fgkpVar).g));
            } else if (fgkpVar instanceof fghx) {
                this.c.push(new cdzl(this.b.length(), dijs.p, fgkpVar, ((fghx) fgkpVar).g));
            } else if (fgkpVar instanceof fghv) {
                Stack stack = this.c;
                StringBuilder sb = this.b;
                stack.push(new cdzl(sb.length(), dijs.q, fgkpVar, ((fghv) fgkpVar).g));
                sb.append("\u200b");
            }
        }
        x(fgkpVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgkj, defpackage.fglq
    public final void d(fgks fgksVar) {
        this.c.push(new cdzl(this.b.length(), dijs.e, fgksVar, fgksVar.g));
        x(fgksVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgkj, defpackage.fglq
    public final void e(fgkt fgktVar) {
        StringBuilder sb = this.b;
        sb.append("\n");
        this.a.add(new diil(sb.length(), sb.length() + fgktVar.d.length()));
        sb.append(fgktVar.d);
        x(fgktVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgkj, defpackage.fglq
    public final void f(fgku fgkuVar) {
        this.b.append("\n\n");
        x(fgkuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgkj, defpackage.fglq
    public final void g(fgkv fgkvVar) {
        StringBuilder sb = this.b;
        if (sb.length() > 0) {
            sb.append("\n\n");
        }
        this.c.push(new cdzl(sb.length(), dijs.k, fgkvVar, fgkvVar.g));
        x(fgkvVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgkj, defpackage.fglq
    public final void h(fgky fgkyVar) {
        if (fgkyVar.g == null) {
            List list = this.a;
            String str = fgkyVar.a;
            str.getClass();
            StringBuilder sb = this.b;
            list.add(new diim(str, null, sb.length(), null, 24));
            if (cdzp.a(fgkyVar)) {
                sb.append("\u200b");
                return;
            }
            return;
        }
        Stack stack = this.c;
        StringBuilder sb2 = this.b;
        int length = sb2.length();
        fgle fgleVar = fgkyVar.g;
        String str2 = fgkyVar.a;
        str2.getClass();
        stack.push(new cdzj(length, fgkyVar, fgleVar, str2));
        if (cdzp.a(fgkyVar)) {
            sb2.append("\u200b");
        }
        x(fgkyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgkj, defpackage.fglq
    public final void i(fgla fglaVar) {
        int length = this.b.length();
        fgle fgleVar = fglaVar.g;
        String str = fglaVar.a;
        str.getClass();
        this.c.push(new cdzk(length, fglaVar, fgleVar, str));
        x(fglaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgkj, defpackage.fglq
    public final void j(fgld fgldVar) {
        fgle fgleVar;
        fgle fgleVar2 = fgldVar.g;
        if (fgleVar2 != null && (fgleVar = fgleVar2.g) != null) {
            dijs dijsVar = fgldVar.b() instanceof fgli ? dijs.j : dijs.i;
            Stack stack = this.c;
            StringBuilder sb = this.b;
            stack.push(new cdzl(sb.length(), dijsVar, fgldVar, fgleVar));
            if (fgldVar.b() instanceof fgli) {
                sb.append(this.d + ".\t");
                this.d = this.d + 1;
            }
        }
        x(fgldVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgkj, defpackage.fglq
    public final void k(fgli fgliVar) {
        StringBuilder sb = this.b;
        if (sb.length() > 0) {
            sb.append("\n");
        }
        x(fgliVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    @Override // defpackage.fgkj, defpackage.fglq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(fglj fgljVar) {
        StringBuilder sb = this.b;
        if (sb.length() > 0 && !new fdgl("\\n\u200b*$").d(sb)) {
            Stack stack = this.c;
            if (stack.isEmpty()) {
                if (cdzp.d(this.a)) {
                    this.d = 1;
                    sb.append("\n");
                } else if (fgljVar.h instanceof fgkv) {
                    sb.append("\n");
                } else {
                    sb.append("\n\n");
                }
            } else if (!stack.isEmpty()) {
                cdzm cdzmVar = (cdzm) stack.peek();
                cdzmVar.getClass();
                if (!(cdzmVar instanceof cdzl) || !cdzp.c(((cdzl) cdzmVar).b)) {
                }
            }
        }
        x(fgljVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgkj, defpackage.fglq
    public final void m(fglk fglkVar) {
        if (fglkVar.i instanceof fgky) {
            this.b.append("\u200b");
        } else {
            this.b.append("\n");
        }
        x(fglkVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgkj, defpackage.fglq
    public final void n(fgln fglnVar) {
        this.c.push(new cdzl(this.b.length(), dijs.d, fglnVar, fglnVar.g));
        x(fglnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgkj, defpackage.fglq
    public final void o(fglo fgloVar) {
        if (!(fgloVar.e instanceof fgky)) {
            StringBuilder sb = this.b;
            sb.append(fgloVar.a);
            sb.append("\u200b");
        }
        y(fgloVar);
    }
}
