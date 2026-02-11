package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public class lvn extends lvc {
    public akn b = new akn();
    public lvb c;
    private final WeakReference d;
    private int e;
    private boolean f;
    private boolean g;
    private final ArrayList h;
    private final fduf i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lvn(lvj lvjVar) {
        lvb lvbVar = lvb.b;
        this.c = lvbVar;
        this.h = new ArrayList();
        this.d = new WeakReference(lvjVar);
        this.i = fdvf.a(lvbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void g(String str) {
        if (!akj.a().c()) {
            throw new IllegalStateException(a.a(str, "Method ", " must be called on the main thread"));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final lvb h(lvi lviVar) {
        akn aknVar = this.b;
        akq akqVar = aknVar.c(lviVar) ? ((akq) aknVar.a.get(lviVar)).d : null;
        lvb lvbVar = akqVar != null ? ((lvm) akqVar.b).a : null;
        ArrayList arrayList = this.h;
        return lvl.a(lvl.a(this.c, lvbVar), arrayList.isEmpty() ? null : (lvb) arrayList.get(arrayList.size() - 1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i(lvb lvbVar) {
        if (this.c == lvbVar) {
            return;
        }
        lvj lvjVar = (lvj) this.d.get();
        lvb lvbVar2 = this.c;
        lvbVar2.getClass();
        lvbVar.getClass();
        if (lvbVar2 == lvb.b && lvbVar == lvb.a) {
            throw new IllegalStateException("State must be at least '" + lvb.c + "' to be moved to '" + lvbVar + "' in component " + lvjVar);
        }
        lvb lvbVar3 = lvb.a;
        if (lvbVar2 == lvbVar3 && lvbVar2 != lvbVar) {
            throw new IllegalStateException(a.t(lvjVar, lvbVar, lvbVar3, "State is '", "' and cannot be moved to `", "` in component "));
        }
        this.c = lvbVar;
        if (this.f || this.e != 0) {
            this.g = true;
            return;
        }
        this.f = true;
        l();
        this.f = false;
        if (this.c == lvbVar3) {
            this.b = new akn();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void j() {
        this.h.remove(r0.size() - 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k(lvb lvbVar) {
        this.h.add(lvbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
    
        r6.g = false;
        r6.i.f(r6.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void l() {
        lvj lvjVar = (lvj) this.d.get();
        if (lvjVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            akn aknVar = this.b;
            if (aknVar.e != 0) {
                akq akqVar = aknVar.b;
                akqVar.getClass();
                lvb lvbVar = ((lvm) akqVar.b).a;
                akq akqVar2 = aknVar.c;
                akqVar2.getClass();
                lvb lvbVar2 = ((lvm) akqVar2.b).a;
                if (lvbVar == lvbVar2 && this.c == lvbVar2) {
                    break;
                }
                this.g = false;
                lvb lvbVar3 = this.c;
                akqVar.getClass();
                if (lvbVar3.compareTo(lvbVar) < 0) {
                    akn aknVar2 = this.b;
                    akp akpVar = new akp(aknVar2.c, aknVar2.b);
                    aknVar2.d.put(akpVar, false);
                    while (akpVar.hasNext() && !this.g) {
                        Map.Entry next = akpVar.next();
                        next.getClass();
                        akq akqVar3 = (akq) next;
                        Object obj = akqVar3.b;
                        lvi lviVar = (lvi) akqVar3.a;
                        lvm lvmVar = (lvm) obj;
                        while (lvmVar.a.compareTo(this.c) > 0 && !this.g && this.b.c(lviVar)) {
                            luz luzVar = lva.Companion;
                            lva lvaVarA = luz.a(lvmVar.a);
                            if (lvaVarA == null) {
                                lvb lvbVar4 = lvmVar.a;
                                Objects.toString(lvbVar4);
                                throw new IllegalStateException("no event down from ".concat(String.valueOf(lvbVar4)));
                            }
                            k(lvaVarA.a());
                            lvmVar.a(lvjVar, lvaVarA);
                            j();
                        }
                    }
                }
                akq akqVar4 = this.b.c;
                if (!this.g && akqVar4 != null && this.c.compareTo(((lvm) akqVar4.b).a) > 0) {
                    akr akrVarE = this.b.e();
                    while (akrVarE.hasNext() && !this.g) {
                        akq akqVar5 = (akq) akrVarE.next();
                        lvi lviVar2 = (lvi) akqVar5.a;
                        lvm lvmVar2 = (lvm) akqVar5.b;
                        while (lvmVar2.a.compareTo(this.c) < 0 && !this.g && this.b.c(lviVar2)) {
                            k(lvmVar2.a);
                            luz luzVar2 = lva.Companion;
                            lva lvaVarB = luz.b(lvmVar2.a);
                            if (lvaVarB == null) {
                                lvb lvbVar5 = lvmVar2.a;
                                Objects.toString(lvbVar5);
                                throw new IllegalStateException("no event up from ".concat(String.valueOf(lvbVar5)));
                            }
                            lvmVar2.a(lvjVar, lvaVarB);
                            j();
                        }
                    }
                }
            } else {
                break;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvc
    public final lvb a() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvc
    public final fdvc b() {
        return new fduh(this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvc
    public final void c(lvi lviVar) {
        Object obj;
        lvj lvjVar;
        lviVar.getClass();
        g("addObserver");
        lvb lvbVar = this.c;
        lvb lvbVar2 = lvb.a;
        if (lvbVar != lvbVar2) {
            lvbVar2 = lvb.b;
        }
        lvm lvmVar = new lvm(lviVar, lvbVar2);
        akn aknVar = this.b;
        akq akqVarA = aknVar.a(lviVar);
        if (akqVarA != null) {
            obj = akqVarA.b;
        } else {
            aknVar.a.put(lviVar, aknVar.d(lviVar, lvmVar));
            obj = null;
        }
        if (((lvm) obj) == null && (lvjVar = (lvj) this.d.get()) != null) {
            boolean z = this.e != 0 || this.f;
            lvb lvbVarH = h(lviVar);
            this.e++;
            while (lvmVar.a.compareTo(lvbVarH) < 0 && this.b.c(lviVar)) {
                k(lvmVar.a);
                luz luzVar = lva.Companion;
                lva lvaVarB = luz.b(lvmVar.a);
                if (lvaVarB == null) {
                    lvb lvbVar3 = lvmVar.a;
                    Objects.toString(lvbVar3);
                    throw new IllegalStateException("no event up from ".concat(String.valueOf(lvbVar3)));
                }
                lvmVar.a(lvjVar, lvaVarB);
                j();
                lvbVarH = h(lviVar);
            }
            if (!z) {
                l();
            }
            this.e--;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvc
    public final void d(lvi lviVar) {
        lviVar.getClass();
        g("removeObserver");
        this.b.b(lviVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void e(lva lvaVar) {
        lvaVar.getClass();
        g("handleLifecycleEvent");
        i(lvaVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(lvb lvbVar) {
        lvbVar.getClass();
        g("setCurrentState");
        i(lvbVar);
    }
}
