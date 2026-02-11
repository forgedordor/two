package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class dyfk {
    private final lvy a;
    final lvy b;
    final lvy c;
    final lvy d;
    final lvy e;
    public final lvy f;
    final int g;
    public dyqd h;
    public ejwi i;
    private View.OnClickListener j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    dyfk() {
        this(105607);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void b(lvj lvjVar, lvz lvzVar) {
        this.a.f(lvjVar, lvzVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void c(lvj lvjVar) {
        this.a.l(lvjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        dyqs dyqsVar = new dyqs(this.j);
        dyqsVar.d = new Runnable() { // from class: dyfg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.h.b().run();
            }
        };
        dyqsVar.e = new Runnable() { // from class: dyfh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.h.a().run();
            }
        };
        dyqsVar.b = this.i;
        dyqj.a(this.b, ejwi.j(new dyqq(dyqsVar)));
        dyqj.a(this.c, ejwi.j(this.j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(View.OnClickListener onClickListener) {
        this.j = onClickListener;
        g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(boolean z) {
        dyqj.a(this.a, Boolean.valueOf(z));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dyfk(int i) {
        this.a = new lvy(true);
        ejud ejudVar = ejud.a;
        this.b = new lvy(ejudVar);
        this.c = new lvy(ejudVar);
        this.d = new lvy(ejudVar);
        this.e = new lvy(false);
        this.f = new lvy(ejudVar);
        this.j = new View.OnClickListener() { // from class: dyfi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        };
        this.h = new dyfj();
        this.i = ejudVar;
        this.g = i;
    }

    protected void d() {
    }

    protected void a(lvj lvjVar) {
    }
}
